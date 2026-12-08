"""Public behavior tests for O1-1 RDB vs SPO Triple lesson."""

from __future__ import annotations

import unittest

from ontology_lab.lessons.o1_1_rdb_vs_triple import (
    DEPENDS_ON,
    MITIGATED_BY,
    RDF_TYPE,
    build_ops_triples,
    find_impacted_assets,
    find_objects,
)


class O11RdbVsTripleTest(unittest.TestCase):
    def test_build_ops_triples_is_a_deduplicated_abox_set(self) -> None:
        triples = build_ops_triples()
        self.assertEqual(6, len(triples))
        self.assertIn(("checkout-worker", RDF_TYPE, "ops:Service"), triples)
        self.assertIn(
            ("orders-pipeline", MITIGATED_BY, "runbook-orders-backfill"),
            triples,
        )

        # Adding an already-present triple leaves the set size unchanged.
        triples.add(("checkout-worker", DEPENDS_ON, "orders-pipeline"))
        self.assertEqual(6, len(triples))

    def test_find_objects_returns_sorted_list_without_mutating_input(self) -> None:
        triples = build_ops_triples()
        triples.add(("orders-pipeline", MITIGATED_BY, "runbook-alpha-check"))
        before = set(triples)

        mitigations = find_objects(triples, "orders-pipeline", MITIGATED_BY)

        self.assertEqual(
            ["runbook-alpha-check", "runbook-orders-backfill"],
            mitigations,
        )
        self.assertEqual(before, triples)

    def test_find_impacted_assets_follows_multi_hop_and_handles_cycles(self) -> None:
        triples = build_ops_triples()
        self.assertEqual(
            ["billing-api", "checkout-worker"],
            find_impacted_assets(triples, "orders-pipeline"),
        )

        # Adding a 3rd hop works without modifying traversal logic.
        triples.add(("web-portal", DEPENDS_ON, "billing-api"))
        self.assertEqual(
            ["billing-api", "checkout-worker", "web-portal"],
            find_impacted_assets(triples, "orders-pipeline"),
        )

        # Adding a cycle must terminate cleanly via visited tracking.
        triples.add(("orders-pipeline", DEPENDS_ON, "web-portal"))
        impacted = find_impacted_assets(triples, "orders-pipeline")
        self.assertIn("billing-api", impacted)
        self.assertIn("web-portal", impacted)

    def test_typo_predicate_silently_returns_empty_list(self) -> None:
        triples = build_ops_triples()
        self.assertEqual(
            [],
            find_impacted_assets(triples, "orders-pipeline", predicate="ops:dependOn"),
        )


if __name__ == "__main__":
    unittest.main()
