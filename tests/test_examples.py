"""Public behavior tests for starter examples and ontology_lab scaffold."""

from __future__ import annotations

import io
import unittest
from contextlib import redirect_stdout

from examples import (
    o1_1_rdb_vs_triple,
    o2_3_owa_vs_cwa,
    o5_1_mini_ontobricks_pipeline,
)
from ontology_lab.__main__ import main as run_cli


class PackageEntrypointTest(unittest.TestCase):
    def test_cli_prints_current_track_status(self) -> None:
        buffer = io.StringIO()
        with redirect_stdout(buffer):
            run_cli()

        output = buffer.getvalue()
        self.assertIn("AX Ontology & OntoBricks Lab", output)
        self.assertIn("O5-1", output)


class RdbVsTripleExampleTest(unittest.TestCase):
    def test_sqlite_and_triple_graph_find_same_transitive_impact(self) -> None:
        conn = o1_1_rdb_vs_triple.build_sqlite_fixture()
        try:
            sql_result = o1_1_rdb_vs_triple.find_impacted_assets_sql(
                conn, "orders-pipeline"
            )
        finally:
            conn.close()

        triples = o1_1_rdb_vs_triple.build_triple_fixture()
        graph_result = o1_1_rdb_vs_triple.find_impacted_assets_graph(
            triples, "orders-pipeline"
        )
        typo_result = o1_1_rdb_vs_triple.find_impacted_assets_graph(
            triples, "orders-pipeline", predicate="ops:dependOn"
        )

        self.assertEqual(["billing-api", "checkout-worker"], sql_result)
        self.assertEqual(sql_result, graph_result)
        self.assertEqual([], typo_result)


class OwaVsCwaExampleTest(unittest.TestCase):
    def test_owa_cwa_and_domain_inference_behavior(self) -> None:
        triples = {
            ("billing-api", o2_3_owa_vs_cwa.RDF_TYPE, "ops:Service"),
            ("team-billing", o2_3_owa_vs_cwa.RDF_TYPE, "ops:OwnerTeam"),
            ("team-billing", o2_3_owa_vs_cwa.DEPENDS_ON, "orders-pipeline"),
        }

        self.assertIn(
            "VIOLATION", o2_3_owa_vs_cwa.check_runbook_cwa(triples, "billing-api")
        )
        self.assertIn(
            "UNKNOWN", o2_3_owa_vs_cwa.check_runbook_owa(triples, "billing-api")
        )

        inferred = o2_3_owa_vs_cwa.infer_domain_range(
            triples,
            [
                o2_3_owa_vs_cwa.DomainRangeAxiom(
                    predicate=o2_3_owa_vs_cwa.DEPENDS_ON,
                    domain_class="ops:Service",
                    range_class="ops:Asset",
                )
            ],
        )
        self.assertIn(
            ("team-billing", o2_3_owa_vs_cwa.RDF_TYPE, "ops:Service"), inferred
        )

        conflicts = o2_3_owa_vs_cwa.detect_disjoint_conflicts(
            triples | inferred,
            disjoint_pairs=[("ops:Service", "ops:OwnerTeam")],
        )
        self.assertEqual(1, len(conflicts))
        self.assertIn("team-billing", conflicts[0])


class MiniOntoBricksPipelineTest(unittest.TestCase):
    def test_shacl_gate_blocks_serving_when_runbook_is_missing(self) -> None:
        broken = o5_1_mini_ontobricks_pipeline.build_context_factory(
            include_billing_runbook=False
        )
        self.assertFalse(broken.shacl_report.conforms)
        self.assertEqual(1, len(broken.shacl_report.violations))
        with self.assertRaisesRegex(ValueError, "Fail-closed gate"):
            o5_1_mini_ontobricks_pipeline.serve_impact_tool(broken, "orders-pipeline")

    def test_healthy_build_infers_transitive_high_risk_and_serves_provenance(
        self,
    ) -> None:
        healthy = o5_1_mini_ontobricks_pipeline.build_context_factory(
            include_billing_runbook=True
        )
        self.assertTrue(healthy.shacl_report.conforms)

        payload = o5_1_mini_ontobricks_pipeline.serve_impact_tool(
            healthy, "orders-pipeline"
        )
        billing_iri = o5_1_mini_ontobricks_pipeline.entity_iri("asset", "billing-api")
        checkout_iri = o5_1_mini_ontobricks_pipeline.entity_iri(
            "asset", "checkout-worker"
        )

        self.assertEqual([billing_iri, checkout_iri], payload["impacted_services"])
        self.assertEqual([billing_iri, checkout_iri], payload["high_risk_services"])
        self.assertTrue(payload["shacl_conforms"])
        provenance = payload["provenance"]
        assert isinstance(provenance, list)  # mypy 타입 좁히기 겸 런타임 검사
        self.assertEqual(2, len(provenance))


if __name__ == "__main__":
    unittest.main()
