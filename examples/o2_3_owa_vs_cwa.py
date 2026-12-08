"""O2-2 / O2-3 예제: CWA 검증 vs OWA 추론과 rdfs:domain 오해 재현."""

from __future__ import annotations

from dataclasses import dataclass

Triple = tuple[str, str, str]

RDF_TYPE = "rdf:type"
DEPENDS_ON = "ops:dependsOn"
HAS_RUNBOOK = "ops:hasRunbook"


@dataclass(frozen=True)
class DomainRangeAxiom:
    """OWL의 rdfs:domain / rdfs:range 공리(검증이 아니라 타입 추론 규칙)."""

    predicate: str
    domain_class: str
    range_class: str


def check_runbook_cwa(triples: set[Triple], service_id: str) -> str:
    """Closed World Assumption (Java/RDB/SHACL): 기록이 없으면 즉시 위반."""
    has_runbook = any(
        subj == service_id and pred == HAS_RUNBOOK for subj, pred, _ in triples
    )
    return "PASS" if has_runbook else "VIOLATION (missing required runbook)"


def check_runbook_owa(triples: set[Triple], service_id: str) -> str:
    """Open World Assumption (OWL): 기록이 없으면 거짓이 아니라 '아직 모름'."""
    has_runbook = any(
        subj == service_id and pred == HAS_RUNBOOK for subj, pred, _ in triples
    )
    return "KNOWN_PRESENT" if has_runbook else "UNKNOWN (may exist in another source)"


def infer_domain_range(
    triples: set[Triple],
    axioms: list[DomainRangeAxiom],
) -> set[Triple]:
    """rdfs:domain/range에 따라 새 rdf:type triple을 추론한다."""
    inferred: set[Triple] = set()
    for subj, pred, obj in triples:
        for axiom in axioms:
            if pred == axiom.predicate:
                inferred.add((subj, RDF_TYPE, axiom.domain_class))
                inferred.add((obj, RDF_TYPE, axiom.range_class))
    return inferred - triples


def detect_disjoint_conflicts(
    triples: set[Triple],
    disjoint_pairs: list[tuple[str, str]],
) -> list[str]:
    """owl:disjointWith 공리를 위반한 개체를 진단한다."""
    types_by_entity: dict[str, set[str]] = {}
    for subj, pred, obj in triples:
        if pred == RDF_TYPE:
            types_by_entity.setdefault(subj, set()).add(obj)

    conflicts: list[str] = []
    for entity, types in sorted(types_by_entity.items()):
        for left, right in disjoint_pairs:
            if left in types and right in types:
                conflicts.append(
                    f"{entity} has disjoint types: {left} and {right}"
                )
    return conflicts


def main() -> None:
    print("=== O2-2 / O2-3 예제: OWA vs CWA 및 rdfs:domain 추론 함정 ===")

    # 1) OWA vs CWA: 런북이 기록되지 않은 서비스
    triples: set[Triple] = {
        ("billing-api", RDF_TYPE, "ops:Service"),
        ("team-billing", RDF_TYPE, "ops:OwnerTeam"),
        # 실수로 OwnerTeam에 dependsOn을 붙인 잘못된 데이터
        ("team-billing", DEPENDS_ON, "orders-pipeline"),
    }

    print(f"[CWA/SHACL 관점] billing-api 런북 검사: {check_runbook_cwa(triples, 'billing-api')}")
    print(f"[OWA/OWL 관점]   billing-api 런북 검사: {check_runbook_owa(triples, 'billing-api')}")

    # 2) rdfs:domain/range는 입력 거부가 아니라 타입 추론을 수행한다!
    axioms = [
        DomainRangeAxiom(
            predicate=DEPENDS_ON,
            domain_class="ops:Service",
            range_class="ops:Asset",
        )
    ]
    inferred = infer_domain_range(triples, axioms)
    print(f"\n[domain/range 추론 결과] 새로 추가된 triple: {sorted(inferred)}")

    # 3) DisjointWith 공리가 있을 때 비로소 논리 모순이 드러난다.
    materialized = triples | inferred
    conflicts = detect_disjoint_conflicts(
        materialized,
        disjoint_pairs=[("ops:Service", "ops:OwnerTeam")],
    )
    print(f"[DisjointWith 진단] 논리 모순 탐지: {conflicts}")


if __name__ == "__main__":
    main()
