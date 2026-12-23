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

- **한 줄 = 빈칸 뚫린 문장 틀**
  - 그래프에 *적힌* 문장과 짝을 맞춰 행을 만든다
  - `?s ?p ?o` → 문장 1개 = 행 1개 (97행 = model.size())
  - 짝 0개 → 탈락, 짝 N개 → N행
- **변수는 어느 자리든**

```sparql
shop:order101 ?p ?o .        # 주어 고정: 8행
?s shop:ownedBy ?o .         # 관계 고정: 4행
?s ?p shop:teamPay .         # 목적어 고정(역방향): 2행
```

- **축약**: `;` 같은 주어, `,` 같은 주어·관계, `a` = rdf:type

```sparql
?order a shop:Order ;
    shop:usesService ?service ;
    shop:contains ?product .
```

- **`DISTINCT`** = SQL `SELECT DISTINCT`
  - 다중 분류 minsu: `?type`을 버리면 2번 나온다

```sparql
SELECT DISTINCT ?customer      # 3행 → 2행
WHERE {
  ?customer a ?type .
  ?type rdfs:subClassOf shop:Customer .
}
```

- **`ORDER BY`·`LIMIT`·`OFFSET`** = SQL과 같다

```sparql
SELECT ?order ?date
WHERE { ?order shop:orderDate ?date }
ORDER BY DESC(?date)
LIMIT 2
OFFSET 2                       # 2페이지: 101, 103
```

- **처리 순서** (적은 순서와 다름)
  - `WHERE → ORDER BY → SELECT → DISTINCT`
    `→ OFFSET → LIMIT`
- **함정**
  - `ORDER BY` 없는 행 순서는 보장 안 됨
    → `LIMIT`은 항상 정렬과 짝
  - `PREFIX` 누락 → `Unresolved prefixed name`
    (출력 표의 `shop:`은 표시용일 뿐)
  - 원본에 없는 "당연한 사실"은 짝이 안 된다
    (`Customer subClassOf Customer` 없음 → jisoo 탈락)
    → `rdfs:subClassOf*`(O1-10) 또는 추론 모델

## O1-8. `FILTER`와 값의 타입, `BIND`

- **`FILTER`** = SQL `WHERE` 조건
  - 패턴이 만든 행을 검사해 true만 남긴다
  - 필요한 값은 패턴이 먼저 꺼내 와야 한다

```sparql
?s shop:amount ?amount .
?s shop:orderDate ?date .
FILTER(?amount >= 100000
    && ?date >= "2026-12-01"^^xsd:date)   # 2행
```

- **문자열·언어·IRI**
  - `lang(?name) = "ko"` → 언어 태그 검사 (17 → 14행)
  - `CONTAINS(?name, "API")` → `LIKE '%API%'`
    (글자만 본다. 대소문자 구분)
  - `CONTAINS(STR(?x), "Api")` → IRI는 `STR()` 먼저

- **`BIND(식 AS ?변수)`** = 계산 열
  - `IF(조건, 참, 거짓)` = `CASE WHEN` / 삼항 연산자
  - 값을 채우는 패턴보다 뒤에 쓴다

```sparql
?order shop:amount ?amount .
BIND(IF(?amount >= 100000, "고액", "일반")
     AS ?grade)
```

- **타입 확인과 변환**

```sparql
BIND(datatype(?amount) AS ?type)      # 진단
FILTER(xsd:integer(?amount) < 100000) # CAST
```

- **함정: 계산 오류는 예외가 아니다**
  - `FILTER` → 행이 사라진다 (false와 구별 불가)
  - `BIND` → 행은 남고 칸만 빈다
  - 흔한 원인: 패턴에 없는 변수, 날짜 vs 숫자,
    IRI에 문자열 함수, 문자열 `"25000"` vs 숫자
  - 행이 모자라면 변수 이름 → `datatype()` 순서로 확인
- **함정: `FILTER(A) && FILTER(B)`는 문법 오류**
  → `FILTER(A && B)`
- **복구 기준**: 데이터의 타입을 고치는 것이 기본,
  변환은 직접 못 고치는 외부 데이터에만

## O1-9. 집계 · `UNION` · 부정

- **`GROUP BY` + 집계** = SQL과 거의 같다
  - 그룹 1개 = 결과 행 1개
  - `SELECT ?team (COUNT(?service) AS ?count)` → 괄호 필수
  - `SELECT ... AS`는 투영 단계 별명(`WHERE`에서 못 씀)
  - 집계 함수는 `BIND`에 못 넣는다(그룹 후에만 계산)

```sparql
SELECT ?team (COUNT(?service) AS ?count)
WHERE { ?service shop:ownedBy ?team . }
GROUP BY ?team
ORDER BY DESC(?count)     # 3행, teamPay 2
```

- **`SUM`·`HAVING`**
  - `HAVING` = 그룹이 만들어진 뒤 그룹 단위 조건
  - `WHERE`/`FILTER`는 그룹 전 개별 행 조건

```sparql
GROUP BY ?customer
HAVING (COUNT(?service) >= 2)
```

  - 함정: 문자열 금액 `"25000"`이 섞이면 `SUM` 오류
    → 행은 남고 칸만 빈다(minsu)

- **`UNION` = 패턴의 OR** (SQL `UNION` 자리)
  - 중복 제거는 `DISTINCT`의 몫

```sparql
{ ?asset a shop:Service . }
UNION
{ ?asset a shop:DataPipeline . }
```

- **`VALUES` = SQL `IN (...)`**

```sparql
VALUES ?customer { shop:minsu shop:jisoo }
```

  - 패턴이 여러 매칭(라벨 ko/en)을 만들면 행도 N×M

- **"없는 것 찾기" 세 방법**

```sparql
# 1. 행별 존재 시험
FILTER NOT EXISTS { ?service shop:hasRunbook ?r . }

# 2. 집합 차 (공유 변수 기준)
MINUS { ?service shop:hasRunbook ?r . }

# 3. OPTIONAL 빈 칸 검사
OPTIONAL { ?service shop:hasRunbook ?runbook . }
FILTER(!BOUND(?runbook))
```

  - `BOUND(expr)`은 값이 결합되었는지만 본다
    (값이 `false`여도 true). 빈 문자열도 bound

- **함정 두 가지**
  - 조용한 실패: `COUNT(*)`는 `OPTIONAL`이 실패한
    빈 칸 행도 1로 센다 → `COUNT(?runbook)`
  - 시끄러운 실패: 그룹 키에 없는 변수를 SELECT
    → `QueryParseException: Non-group key variable`
    → `GROUP BY ?service ?team`처럼 키를 추가

- **평가 순서**
  - `WHERE → FILTER → BIND → GROUP BY → HAVING`
    `→ SELECT(집계) → ORDER BY → DISTINCT → OFFSET/LIMIT`
- **축약 재확인**
  - `;` 같은 주어(AND), `,` 같은 주어·관계(목적어 OR)

## O1-10. 경로 · `ASK`/`CONSTRUCT` · 추론 모델

(O1-10 완료 후 작성)
