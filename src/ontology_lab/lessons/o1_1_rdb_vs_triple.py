"""O1-1: AX에서 온톨로지가 필요한 이유 — RDB/ORM vs SPO Triple 경계를 관찰한다."""

from __future__ import annotations
from collections import deque

RDF_TYPE = "rdf:type"
DEPENDS_ON = "ops:dependsOn"
MITIGATED_BY = "ops:mitigatedBy"


def run() -> None:
    """Run the current O1-1 lesson."""
    print()
    print("O1-1 AX에서 온톨로지가 필요한 이유: RDB/ORM vs Triple 시작")

    triples = build_ops_triples()
    print(f"Triples length: {len(triples)}")
    first_result = find_objects(triples, "checkout-worker", DEPENDS_ON)
    print(f"First result: {first_result}")
    second_result = find_objects(triples, "orders-pipeline", MITIGATED_BY)
    print(f"Second result: {second_result}")
    third_result = find_impacted_assets(triples, "orders-pipeline")
    print(f"Third result: {third_result}")
    typo_result = find_impacted_assets(triples, "orders-pipeline", predicate="ops:dependOn")
    print(f"Typo result: {typo_result}")


def build_ops_triples() -> set[tuple[str, str, str]]:
    return {
        ("orders-pipeline", RDF_TYPE, "ops:DataPipeline"),
        ("checkout-worker", DEPENDS_ON, "orders-pipeline"),
        ("checkout-worker", RDF_TYPE, "ops:Service"),
        ("billing-api", RDF_TYPE, "ops:Service"),
        ("billing-api", DEPENDS_ON, "checkout-worker"),
        ("orders-pipeline", MITIGATED_BY, "runbook-orders-backfill")
    }


def find_objects(triples: set[tuple[str, str, str]], subject: str, predicate: str) -> list[str]:
    return sorted([o for s, p, o in triples if s == subject and p == predicate])

def find_impacted_assets(
    triples: set[tuple[str, str, str]],
    failed_asset: str,
    predicate: str = DEPENDS_ON
) -> list[str]:
    visited: set[str] = set()
    queue: deque[str] = deque([failed_asset])

    while queue:
        current = queue.popleft()
        for s, p, o in triples:
            if p == predicate and o == current and s not in visited:
                visited.add(s)
                queue.append(s)

    return sorted(visited)


if __name__ == "__main__":
    run()
