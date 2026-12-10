"""O1-1 예제: RDB(SQLite) 테이블과 SPO Triple 그래프의 확장성·탐색 비교."""

from __future__ import annotations

import sqlite3
from collections import deque

Triple = tuple[str, str, str]

RDF_TYPE = "rdf:type"
DEPENDS_ON = "ops:dependsOn"
OWNED_BY = "ops:ownedBy"
MITIGATED_BY = "ops:mitigatedBy"


def build_sqlite_fixture() -> sqlite3.Connection:
    """운영 의존 관계를 정규화된 RDB 테이블로 구성한다."""
    conn = sqlite3.connect(":memory:")
    conn.executescript(
        """
        CREATE TABLE assets (
            id TEXT PRIMARY KEY,
            kind TEXT NOT NULL,
            owner_team TEXT NOT NULL
        );
        CREATE TABLE dependencies (
            upstream_id TEXT NOT NULL,
            downstream_id TEXT NOT NULL
        );
        INSERT INTO assets VALUES
            ('orders-pipeline', 'DataPipeline', 'team-data'),
            ('checkout-worker', 'Service', 'team-commerce'),
            ('billing-api', 'Service', 'team-billing');
        INSERT INTO dependencies VALUES
            ('checkout-worker', 'orders-pipeline'),
            ('billing-api', 'checkout-worker');
        """
    )
    return conn


def find_impacted_assets_sql(conn: sqlite3.Connection, failed_asset: str) -> list[str]:
    """재귀 CTE로 장애 자산에 직·간접 의존하는 상위 자산을 찾는다."""
    rows = conn.execute(
        """
        WITH RECURSIVE impacted(asset_id) AS (
            SELECT upstream_id
            FROM dependencies
            WHERE downstream_id = ?
            UNION
            SELECT d.upstream_id
            FROM dependencies d
            JOIN impacted i ON d.downstream_id = i.asset_id
        )
        SELECT asset_id FROM impacted ORDER BY asset_id
        """,
        (failed_asset,),
    ).fetchall()
    return [str(row[0]) for row in rows]


def build_triple_fixture() -> set[Triple]:
    """동일한 운영 사실과 추가 관계(mitigatedBy)를 SPO triple로 표현한다."""
    return {
        ("orders-pipeline", RDF_TYPE, "ops:DataPipeline"),
        ("orders-pipeline", OWNED_BY, "team-data"),
        ("checkout-worker", RDF_TYPE, "ops:Service"),
        ("checkout-worker", OWNED_BY, "team-commerce"),
        ("checkout-worker", DEPENDS_ON, "orders-pipeline"),
        ("billing-api", RDF_TYPE, "ops:Service"),
        ("billing-api", OWNED_BY, "team-billing"),
        ("billing-api", DEPENDS_ON, "checkout-worker"),
        # RDB라면 새 테이블/컬럼 마이그레이션이 필요하지만 그래프는 triple 추가만으로 확장된다.
        ("orders-pipeline", MITIGATED_BY, "runbook-orders-backfill"),
    }


def find_impacted_assets_graph(
    triples: set[Triple],
    failed_asset: str,
    predicate: str = DEPENDS_ON,
) -> list[str]:
    """주어진 predicate를 역방향으로 따라가 영향받는 모든 상위 노드를 찾는다."""
    visited: set[str] = set()
    queue: deque[str] = deque([failed_asset])

    while queue:
        current = queue.popleft()
        for subject, pred, obj in triples:
            if pred == predicate and obj == current and subject not in visited:
                visited.add(subject)
                queue.append(subject)

    return sorted(visited)


def main() -> None:
    print("=== O1-1 예제: RDB(SQLite) vs SPO Triple 그래프 ===")

    conn = build_sqlite_fixture()
    try:
        sql_impacted = find_impacted_assets_sql(conn, "orders-pipeline")
    finally:
        conn.close()

    triples = build_triple_fixture()
    graph_impacted = find_impacted_assets_graph(triples, "orders-pipeline")
    typo_impacted = find_impacted_assets_graph(
        triples,
        "orders-pipeline",
        predicate="ops:dependOn",  # 오타 난 predicate -> 예외 없이 빈 결과!
    )

    print(f"SQLite 재귀 CTE 영향 자산: {sql_impacted}")
    print(f"Triple 그래프 영향 자산:   {graph_impacted}")
    print(f"동일 결과 여부:            {sql_impacted == graph_impacted}")
    print(
        f"오타 predicate 탐색 결과:  {typo_impacted}  <-- 어휘(Vocabulary) 계약이 필요한 이유"
    )

    runbooks = sorted(
        obj
        for subj, pred, obj in triples
        if subj == "orders-pipeline" and pred == MITIGATED_BY
    )
    print(f"스키마 변경 없이 추가된 관계(mitigatedBy): {runbooks}")


if __name__ == "__main__":
    main()
