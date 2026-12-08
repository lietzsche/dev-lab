"""O5-1 프리뷰 예제: 표준 라이브러리만으로 돌려보는 미니 OntoBricks 4단계 Context Factory.

OntoBricks(databrickslabs/ontobricks)의 4단계 파이프라인을 로컬에서 한눈에 관찰한다.
  1. Design (TBox): 클래스 계층, 전이 속성(Transitive), 역관계(Inverse), 비즈니스 규칙 정의
  2. Map (R2RML 스타일): SQLite(Unity Catalog 대역) 테이블 -> 결정론적 IRI RDF Triple 변환
  3. Reason & Validate (OWL 2 RL + SWRL + SHACL 스타일): 추론 diff + 품질 검증 게이트
  4. Serve (MCP 스타일): 검증을 통과한 그래프만 AI Agent용 구조화 컨텍스트로 노출
"""

from __future__ import annotations

import json
import sqlite3
from dataclasses import dataclass
from urllib.parse import quote

Triple = tuple[str, str, str]

NS = "https://ops.example.org/ns#"
ENT = "https://ops.example.org/entity/"

RDF_TYPE = "rdf:type"
DEPENDS_ON = f"{NS}dependsOn"
OWNED_BY = f"{NS}ownedBy"
OWNS = f"{NS}owns"
HAS_RUNBOOK = f"{NS}hasRunbook"
HAS_TIER = f"{NS}hasTier"
HAS_INCIDENT_SEVERITY = f"{NS}hasIncidentSeverity"
IMPACT_STATUS = f"{NS}impactStatus"


@dataclass(frozen=True)
class TBoxConfig:
    """1단계(Design): 경량 TBox 공리 정의."""

    subclass_of: tuple[tuple[str, str], ...]
    transitive_properties: frozenset[str]
    inverse_properties: tuple[tuple[str, str], ...]


@dataclass(frozen=True)
class ShaclReport:
    """3단계(Validate): Closed-World 품질 검증 결과."""

    conforms: bool
    violations: tuple[str, ...]


@dataclass(frozen=True)
class FactoryBuildResult:
    """Context Factory 전체 빌드 스냅샷."""

    asserted_triples: frozenset[Triple]
    inferred_triples: frozenset[Triple]
    rule_provenance: tuple[str, ...]
    shacl_report: ShaclReport

    @property
    def materialized_triples(self) -> frozenset[Triple]:
        return self.asserted_triples | self.inferred_triples


def entity_iri(kind: str, raw_id: str) -> str:
    """R2RML template과 동일한 결정론적 percent-encoded IRI 생성."""
    return f"{ENT}{kind}/{quote(raw_id.strip(), safe='')}"


def create_unity_catalog_mock(*, include_billing_runbook: bool) -> sqlite3.Connection:
    """Unity Catalog 테이블을 대신하는 로컬 SQLite fixture."""
    conn = sqlite3.connect(":memory:")
    conn.executescript(
        """
        CREATE TABLE uc_assets (
            asset_id TEXT PRIMARY KEY,
            asset_type TEXT NOT NULL,
            tier INTEGER NOT NULL,
            owner_team TEXT NOT NULL,
            runbook_id TEXT
        );
        CREATE TABLE uc_dependencies (
            upstream_id TEXT NOT NULL,
            downstream_id TEXT NOT NULL
        );
        CREATE TABLE uc_incidents (
            incident_id TEXT PRIMARY KEY,
            target_asset_id TEXT NOT NULL,
            severity TEXT NOT NULL
        );
        """
    )
    billing_runbook = "rb-billing-failover" if include_billing_runbook else None
    conn.executemany(
        "INSERT INTO uc_assets VALUES (?, ?, ?, ?, ?)",
        [
            ("orders-pipeline", "DataPipeline", 1, "team-data", "rb-orders-backfill"),
            ("checkout-worker", "Service", 1, "team-commerce", "rb-checkout-retry"),
            ("billing-api", "Service", 1, "team-billing", billing_runbook),
        ],
    )
    conn.executemany(
        "INSERT INTO uc_dependencies VALUES (?, ?)",
        [
            ("checkout-worker", "orders-pipeline"),
            ("billing-api", "checkout-worker"),
        ],
    )
    conn.execute(
        "INSERT INTO uc_incidents VALUES (?, ?, ?)",
        ("INC-9001", "orders-pipeline", "SEV-1"),
    )
    return conn


def map_tables_to_triples(conn: sqlite3.Connection) -> set[Triple]:
    """2단계(Map): R2RML 선언처럼 SQLite 행을 RDF triple로 변환한다(NULL 안전 생략)."""
    triples: set[Triple] = set()
    asset_iris: dict[str, str] = {}

    for asset_id, asset_type, tier, owner_team, runbook_id in conn.execute(
        "SELECT asset_id, asset_type, tier, owner_team, runbook_id FROM uc_assets"
    ):
        subj = entity_iri("asset", str(asset_id))
        asset_iris[str(asset_id)] = subj
        triples.add((subj, RDF_TYPE, f"{NS}{asset_type}"))
        triples.add((subj, HAS_TIER, str(tier)))
        team_iri = entity_iri("team", str(owner_team))
        triples.add((team_iri, RDF_TYPE, f"{NS}OwnerTeam"))
        triples.add((subj, OWNED_BY, team_iri))
        if runbook_id is not None and str(runbook_id).strip():
            rb_iri = entity_iri("runbook", str(runbook_id))
            triples.add((rb_iri, RDF_TYPE, f"{NS}Runbook"))
            triples.add((subj, HAS_RUNBOOK, rb_iri))

    for upstream_id, downstream_id in conn.execute(
        "SELECT upstream_id, downstream_id FROM uc_dependencies"
    ):
        triples.add(
            (asset_iris[str(upstream_id)], DEPENDS_ON, asset_iris[str(downstream_id)])
        )

    for _, target_asset_id, severity in conn.execute(
        "SELECT incident_id, target_asset_id, severity FROM uc_incidents"
    ):
        triples.add((asset_iris[str(target_asset_id)], HAS_INCIDENT_SEVERITY, str(severity)))

    return triples


def run_reasoning_and_rules(
    asserted: set[Triple],
    tbox: TBoxConfig,
) -> tuple[set[Triple], list[str]]:
    """3단계-A(Reason): OWL 2 RL 스타일 추론(계층·전이·역관계) + SWRL 스타일 위험 규칙."""
    working = set(asserted)
    changed = True

    while changed:
        new_triples: set[Triple] = set()
        # subClassOf 추론
        for subj, pred, obj in working:
            if pred == RDF_TYPE:
                for sub_cls, super_cls in tbox.subclass_of:
                    if obj == sub_cls:
                        new_triples.add((subj, RDF_TYPE, super_cls))
        # InverseOf 추론
        for subj, pred, obj in working:
            for left, right in tbox.inverse_properties:
                if pred == left:
                    new_triples.add((obj, right, subj))
                elif pred == right:
                    new_triples.add((obj, left, subj))
        # TransitiveProperty 추론
        for prop in tbox.transitive_properties:
            edges = [(s, o) for s, p, o in working if p == prop]
            for s1, o1 in edges:
                for s2, o2 in edges:
                    if o1 == s2:
                        new_triples.add((s1, prop, o2))

        added = new_triples - working
        working |= added
        changed = bool(added)

    # SWRL 스타일 결정론적 비즈니스 규칙:
    # Service(?s) ^ hasTier(?s, 1) ^ dependsOn(?s, ?p) ^ hasIncidentSeverity(?p, "SEV-1")
    #   -> impactStatus(?s, "HighRisk")
    provenance: list[str] = []
    sev1_targets = {
        s for s, p, o in working if p == HAS_INCIDENT_SEVERITY and o == "SEV-1"
    }
    tier1_services = {
        s
        for s, p, o in working
        if p == RDF_TYPE
        and o == f"{NS}Service"
        and (s, HAS_TIER, "1") in working
    }
    for svc in sorted(tier1_services):
        for target in sorted(sev1_targets):
            if (svc, DEPENDS_ON, target) in working:
                working.add((svc, IMPACT_STATUS, "HighRisk"))
                provenance.append(
                    f"RULE(HighRisk): {svc} dependsOn {target} AND {target} has SEV-1"
                )

    return working - asserted, provenance


def validate_shacl_style(materialized: set[Triple]) -> ShaclReport:
    """3단계-B(Validate): Tier-1 Service는 반드시 OwnerTeam과 Runbook을 가져야 한다."""
    violations: list[str] = []
    tier1_services = sorted(
        s
        for s, p, o in materialized
        if p == RDF_TYPE
        and o == f"{NS}Service"
        and (s, HAS_TIER, "1") in materialized
    )
    for svc in tier1_services:
        has_owner = any(s == svc and p == OWNED_BY for s, p, _ in materialized)
        has_runbook = any(s == svc and p == HAS_RUNBOOK for s, p, _ in materialized)
        if not has_owner:
            violations.append(f"SHACL Violation: {svc} missing required ops:ownedBy")
        if not has_runbook:
            violations.append(f"SHACL Violation: {svc} missing required ops:hasRunbook")
    return ShaclReport(conforms=not violations, violations=tuple(violations))


def build_context_factory(*, include_billing_runbook: bool) -> FactoryBuildResult:
    """OntoBricks 1~3단계를 실행해 빌드 결과를 반환한다."""
    tbox = TBoxConfig(
        subclass_of=(
            (f"{NS}Service", f"{NS}Asset"),
            (f"{NS}DataPipeline", f"{NS}Asset"),
        ),
        transitive_properties=frozenset({DEPENDS_ON}),
        inverse_properties=((OWNED_BY, OWNS),),
    )
    conn = create_unity_catalog_mock(include_billing_runbook=include_billing_runbook)
    try:
        asserted = map_tables_to_triples(conn)
    finally:
        conn.close()

    inferred, provenance = run_reasoning_and_rules(asserted, tbox)
    report = validate_shacl_style(asserted | inferred)
    return FactoryBuildResult(
        asserted_triples=frozenset(asserted),
        inferred_triples=frozenset(inferred),
        rule_provenance=tuple(provenance),
        shacl_report=report,
    )


def serve_impact_tool(build: FactoryBuildResult, failed_asset_id: str) -> dict[str, object]:
    """4단계(Serve): SHACL을 통과한 그래프만 MCP/Agent 도구 응답으로 노출한다."""
    if not build.shacl_report.conforms:
        raise ValueError(
            "Fail-closed gate: SHACL validation failed -> "
            + "; ".join(build.shacl_report.violations)
        )

    target_iri = entity_iri("asset", failed_asset_id)
    triples = build.materialized_triples
    impacted = sorted(
        s for s, p, o in triples if p == DEPENDS_ON and o == target_iri
    )
    high_risk = sorted(
        s for s in impacted if (s, IMPACT_STATUS, "HighRisk") in triples
    )
    return {
        "failed_asset": target_iri,
        "impacted_services": impacted,
        "high_risk_services": high_risk,
        "provenance": list(build.rule_provenance),
        "shacl_conforms": build.shacl_report.conforms,
    }


def main() -> None:
    print("=== O5-1 프리뷰: 미니 OntoBricks 4단계 Context Factory ===")

    # 시나리오 1: Runbook 누락 -> SHACL 품질 게이트가 서빙을 차단 (Fail-Closed)
    broken_build = build_context_factory(include_billing_runbook=False)
    print(
        f"\n[시나리오 1 - 결함 데이터] asserted={len(broken_build.asserted_triples)}, "
        f"inferred={len(broken_build.inferred_triples)}, "
        f"shacl_conforms={broken_build.shacl_report.conforms}"
    )
    try:
        serve_impact_tool(broken_build, "orders-pipeline")
    except ValueError as error:
        print(f"  서빙 차단 확인: {error}")

    # 시나리오 2: Runbook 보강 -> SHACL 통과 후 결정론적 근거 포함 MCP 응답 생성
    healthy_build = build_context_factory(include_billing_runbook=True)
    print(
        f"\n[시나리오 2 - 정상 데이터] asserted={len(healthy_build.asserted_triples)}, "
        f"inferred={len(healthy_build.inferred_triples)}, "
        f"shacl_conforms={healthy_build.shacl_report.conforms}"
    )
    mcp_payload = serve_impact_tool(healthy_build, "orders-pipeline")
    print("  MCP Tool Structured Output:")
    print(json.dumps(mcp_payload, indent=2, ensure_ascii=False))


if __name__ == "__main__":
    main()
