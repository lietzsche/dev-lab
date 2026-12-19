# SPARQL 누적 정리 (SQL ↔ SPARQL)

SPARQL을 다룬 소단원을 마칠 때마다 이 문서에 이어서 적는다.
예시는 가능하면 **학습자가 실제로 쓴 쿼리**를 옮긴다.
VS Code 옆 패널에서 읽기 좋게 줄을 짧게 쓴다.

## 한 장 요약: 쿼리의 뼈대

```sparql
PREFIX shop: <https://shopops.example/ns#>
SELECT ?order ?team          # 보여줄 열
WHERE {                      # 찾을 모양
  ?order   shop:usesService ?service .
  ?service shop:ownedBy     ?team .
}
ORDER BY ?order              # 결과 다듬기
```

- `PREFIX` → 긴 IRI 줄임말 (Java `import`와 비슷)
- `SELECT` → SQL `SELECT`와 같다
- `WHERE { }` → SQL `FROM + JOIN + WHERE`를 한 번에
- `?변수` → 빈칸. 엔진이 값을 채워 행을 만든다

## O1-5. 첫 질의: 패턴과 JOIN

- **같은 변수 이름 = JOIN 키**
  - SQL: `JOIN services s ON o.service_id = s.id`
  - SPARQL: 두 줄에 같은 `?service`를 쓴다
- 실행 (Jena):

```java
try (QueryExecution qe = QueryExecution
        .model(model).query(sparql).build()) {
    ResultSet rs = qe.execSelect();
    while (rs.hasNext()) {
        QuerySolution row = rs.next();
        row.getResource("team");
    }
}
```

- **함정: 오타는 에러가 아니다**
  - 관계명 오타 `shop:usesSerice` → 0건
  - 변수 오타 `?servce` → 두 줄이 안 이어져
    CROSS JOIN (2×2 = 4건)
  - 대응: 쿼리는 상수로, 결과 건수는 테스트로 확인

## O1-6. `OPTIONAL`과 경로 `+`

- **`OPTIONAL { }` = `LEFT JOIN`**
  - 없으면 행이 사라지는 대신 변수가 비어(null) 온다
  - Java에서 `row.getResource("runbook") != null` 확인

```sparql
?service shop:ownedBy ?team .
OPTIONAL { ?service shop:hasRunbook ?runbook . }
```

- **`관계+` = 재귀 CTE (`WITH RECURSIVE`)**
  - 같은 관계를 1번 이상 끝까지 따라간다
  - 다른 관계는 타지 않는다

```sparql
SELECT DISTINCT ?target
WHERE { <시작IRI> shop:dependsOn+ ?target . }
```

- **IRI 표기**
  - `/`가 든 IRI(`.../ns#service/payment-api`)는
    `shop:service/payment-api`로 못 쓴다 → `<전체IRI>`
  - O1-7부터는 `shop:paymentApi`처럼 짧은 이름을 쓴다
- **참고**: O1-6에서 `.formatted(startUri)`로 IRI를
  쿼리 문자열에 끼워 넣었다. 입력값에 따라 쿼리가
  깨질 수 있는 방식이며, O1-10에서 안전하게 고친다.

## O1-7. 패턴 매칭과 결과 표

(O1-7 완료 후 작성)

## O1-8. `FILTER`와 값의 타입, `BIND`

(O1-8 완료 후 작성)

## O1-9. 집계 · `UNION` · 부정

(O1-9 완료 후 작성)

## O1-10. 경로 · `ASK`/`CONSTRUCT` · 추론 모델

(O1-10 완료 후 작성)
