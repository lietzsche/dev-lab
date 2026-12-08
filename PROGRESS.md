# AX Ontology & OntoBricks 학습 진행 상황

## 현재

- 프로젝트: AX Ontology & OntoBricks Lab (`learn/ax-ontology`)
- 단계: O1-1. AX에서 온톨로지가 필요한 이유: RDB/ORM vs Triple
- 상태: 완료
- 다음 액션: 사용자가 `넘어가자`고 요청하면 `O1-2`를 시작한다.

## 준비된 기반

- 6단계 22소단원 커리큘럼 ([CURRICULUM.md](CURRICULUM.md))
- `src/` layout 패키지 골격 (`src/ontology_lab/`) 및 `pyproject.toml`
- 표준 라이브러리만으로 즉시 실행 가능한 핵심 비교·프리뷰 예제 3종
  - `examples/o1_1_rdb_vs_triple.py` (RDB 테이블 vs SPO Triple 비교)
  - `examples/o2_3_owa_vs_cwa.py` (OWA vs CWA 및 `domain`/`range` 추론 함정 관찰)
  - `examples/o5_1_mini_ontobricks_pipeline.py` (OntoBricks 4단계 Context Factory 미니 파이프라인)
- 공개 behavior 기반 회귀 테스트 (`tests/test_examples.py`)
- 통합 품질 검증 스크립트 (`scripts/check.sh`, `scripts/check.ps1`)

## 체크포인트 지도

- **O1~O3**: 온톨로지 핵심 모델·추론·검증 기반
- **O4~O5**: R2RML & OntoBricks Context Factory 실전
- **O6**: AX Agent · MCP · GraphQL 통합

## 소단원 진도표

| ID | 소단원 | 목표 | 선행 | 상태 | 완료 증거 |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **O1-1** | AX에서 온톨로지가 필요한 이유: RDB/ORM vs Triple | 동일 운영 질문을 SQLite 테이블과 SPO triple로 비교 구현 | - | 완료 | `o1_1_rdb_vs_triple.py` 구현·다중 홉/오타 실패 재현·테스트 통과 |
| **O1-2** | IRI·Literal·Blank Node와 Turtle 직렬화 | 전역 식별자(IRI)와 값 타입, Turtle 표현을 `rdflib`로 관찰 | O1-1 | 대기 | - |
| **O1-3** | 그래프 탐색과 SPARQL 패턴 매칭 | BGP·OPTIONAL·FILTER·프로퍼티 경로로 다중 홉 영향도 질의 | O1-2 | 대기 | - |
| **O2-1** | TBox vs ABox와 다중 분류 계층 | 스키마와 인스턴스 분리, Java 단일 상속과 RDFS 다중 분류 비교 | O1-3 | 대기 | - |
| **O2-2** | ObjectProperty·DataProperty와 `domain`/`range` 추론 | `domain`/`range`가 검증 제약이 아니라 타입 추론 규칙임을 재현 | O2-1 | 대기 | - |
| **O2-3** | Open World Assumption(OWA) vs Closed World Assumption(CWA) | 부재(absence)와 거짓(false)의 차이를 Java/SQL과 비교 검증 | O2-2 | 대기 | - |
| **O2-4** | OWL 공리와 속성 특성 | `TransitiveProperty`, `InverseOf`, `DisjointWith`, `FunctionalProperty` 모델링 | O2-3 | 대기 | - |
| **O3-1** | OWL 2 RL 추론 엔진과 Materialization | `owlrl`로 명시적 사실과 추론된 사실의 diff를 정량 관찰 | O2-4 | 대기 | - |
| **O3-2** | 비즈니스 규칙(SWRL 스타일)과 결정 테이블 | 위험 등급·에스컬레이션 규칙을 프롬프트 대신 결정론적 규칙으로 분리 | O3-1 | 대기 | - |
| **O3-3** | SHACL(`pyshacl`)로 Closed-World 데이터 품질 검증 | 필수 속성·카디널리티·값 범위를 Shape로 검증하고 위반 리포트 해석 | O3-2 | 대기 | - |
| **O3-4** | 추론 실패와 운영 한계 진단 | 순환 의존·추론 폭발·불일치 공리를 재현하고 안전한 규칙 경계로 복구 | O3-3 | 대기 | - |
| **O4-1** | 테이블-온톨로지 간극과 R2RML 구조 | `TriplesMap`, `LogicalTable`, `SubjectMap`, `PredicateObjectMap` 해석 | O3-4 | 대기 | - |
| **O4-2** | 관계형 테이블 → RDF 실체화 파이프라인 | SQLite 운영 테이블을 결정론적 IRI 템플릿으로 RDF 그래프에 매핑 | O4-1 | 대기 | - |
| **O4-3** | 증분 갱신(Incremental Materialization)과 Provenance | 소스 변경 시 named graph 단위 교체로 stale triple 제거 및 멱등 빌드 | O4-2 | 대기 | - |
| **O5-1** | OntoBricks 4단계 아키텍처 해부 | Design(OWL) → Map(R2RML) → Reason/Validate → Serve 흐름 전체 조립 | O4-3 | 대기 | - |
| **O5-2** | Unity Catalog · SQL Warehouse · Lakebase 상태 경계 | 메타데이터 소스, 빌드 연산, 그래프/감사 저장소의 소유권 분리 모델링 | O5-1 | 대기 | - |
| **O5-3** | LLM 제안 · 인간 승인 온톨로지 거버넌스와 GitOps | 스키마 기반 LLM TBox/R2RML 초안 → SHACL/diff 검증 → 승인 커밋 루프 | O5-2 | 대기 | - |
| **O5-4** | OntoBricks 로컬 에뮬레이션과 Databricks App/DABs 배포 | 로컬 Postgres/SQLite 에뮬레이션과 Databricks 선택 연동·드리프트 복구 | O5-3 | 대기 | - |
| **O6-1** | 온톨로지 기반 MCP Tool 계약 설계 | 도메인 탐색·그래프 순회·SHACL 점검(`check_entity_shacl_facets`) MCP 도구화 | O5-4 | 대기 | - |
| **O6-2** | GraphQL/REST와 MCP가 공유하는 Semantic Service | 동일 온톨로지 코어를 HTTP/GraphQL과 FastMCP 어댑터로 중복 없이 노출 | O6-1 | 대기 | - |
| **O6-3** | Ontology-Grounded AX Agent와 Abstention | Vector RAG와 Graph/Ontology Grounding 비교, 인용 강제와 기권 경계 구현 | O6-2 | 대기 | - |
| **O6-4** | AX 온톨로지 평가·보안·운영 게이트 | 프롬프트 인젝션·권한 분리·Golden 질의 회귀 테스트로 릴리스 게이트 완성 | O6-3 | 대기 | - |

## 세부 기록

### O1-1. AX에서 온톨로지가 필요한 이유: RDB/ORM vs Triple

- 계획: Python 표준 라이브러리 `set[tuple[str, str, str]]`으로 운영 사실(ABox)을 표현하고, 단일 조회(`find_objects`), 다중 홉 역방향 영향도 탐색(`find_impacted_assets`), 오타 predicate 실패 재현과 어휘 상수 복구를 구현한다.
- 예측: 동일 triple을 `set`에 재추가해도 개수는 유지되고, `orders-pipeline` 장애 시 `ops:dependsOn`을 역방향으로 따라 올라가며, 새 홉을 추가해도 탐색 코드는 수정할 필요가 없다.
- 관찰 증거: `build_ops_triples()` 6건, `find_objects(..., DEPENDS_ON)` → `['orders-pipeline']`, `find_objects(..., MITIGATED_BY)` → `['runbook-orders-backfill']`, `find_impacted_assets(..., 'orders-pipeline')` → `['billing-api', 'checkout-worker']` 확인. `tests/test_o1_1_rdb_vs_triple.py` 4건 포함 전체 테스트 통과.
- 실패와 복구: (1) `"rdf:dependsOn"` 오타가 예외 없이 통과하는 현상과 `predicate="ops:dependOn"` 조회가 예외 없이 `[]`를 반환하는 조용한 실패(silent failure)를 재현했다. (2) `RDF_TYPE`, `DEPENDS_ON`, `MITIGATED_BY` 어휘 상수로 복구하고, `visited` 집합으로 순환 의존 무한 루프를 방지했다.
- 배운 점: TBox(용어·스키마·규칙)와 ABox(개체·사실)의 경계, RDF(W3C 표준 SPO 그래프)가 스키마 변경 없이 새 관계를 덧붙일 수 있는 이유, 그리고 어휘 계약과 전역 식별자(IRI)가 필요한 이유를 코드로 확인했다.

### O1-2. IRI·Literal·Blank Node와 Turtle 직렬화

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O1-3. 그래프 탐색과 SPARQL 패턴 매칭

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-1. TBox vs ABox와 다중 분류 계층

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-2. ObjectProperty·DataProperty와 `domain`/`range` 추론

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-3. Open World Assumption(OWA) vs Closed World Assumption(CWA)

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-4. OWL 공리와 속성 특성

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-1. OWL 2 RL 추론 엔진과 Materialization

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-2. 비즈니스 규칙(SWRL 스타일)과 결정 테이블

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-3. SHACL(`pyshacl`)로 Closed-World 데이터 품질 검증

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-4. 추론 실패와 운영 한계 진단

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O4-1. 테이블-온톨로지 간극과 R2RML 구조

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O4-2. 관계형 테이블 → RDF 실체화 파이프라인

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O4-3. 증분 갱신(Incremental Materialization)과 Provenance

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-1. OntoBricks 4단계 아키텍처 해부

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-2. Unity Catalog · SQL Warehouse · Lakebase 상태 경계

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-3. LLM 제안 · 인간 승인 온톨로지 거버넌스와 GitOps

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-4. OntoBricks 로컬 에뮬레이션과 Databricks App/DABs 배포

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-1. 온톨로지 기반 MCP Tool 계약 설계

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-2. GraphQL/REST와 MCP가 공유하는 Semantic Service

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-3. Ontology-Grounded AX Agent와 Abstention

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-4. AX 온톨로지 평가·보안·운영 게이트

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

## 진행 규칙

한 번에 한 소단원만 진행한다. 소단원을 완료하면 관찰 증거와 실패·복구 기록을 남기고 `./scripts/check.sh`(또는 `./scripts/check.ps1`)를 통과한 뒤 커밋한다. 사용자가 `넘어가자`고 요청하기 전에는 다음 단원을 시작하지 않는다.
