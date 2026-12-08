# AX Ontology & OntoBricks 커리큘럼

## 과정 목표

온톨로지를 추상적 이론으로 외우지 않고, **AX(AI Transformation) 프로그래밍에서 LLM의 맥락(Context)과
비즈니스 규칙을 결정론적으로 통제하는 실행 계층**으로 이해하고 구현한다. 표준 시맨틱 웹 기술(RDF, RDFS,
OWL, SWRL, SHACL, R2RML, SPARQL)을 Python 예제로 직접 관찰한 뒤, Databricks Labs의 오픈소스 프로젝트인
**OntoBricks**(`databrickslabs/ontobricks`) 아키텍처와 MCP 기반 AI Agent까지 연결한다.

과정 완료 시 아래 질문에 자신의 코드와 관찰 결과로 답할 수 있어야 한다.

- RDB/ORM/JSON 스키마만으로 해결하기 어려운 AX 컨텍스트 문제를 온톨로지가 어떻게 다르게 푸는가?
- TBox/ABox, OWA/CWA, OWL `domain`/`range` 추론과 SHACL 검증의 경계는 무엇인가?
- OWL 2 RL 추론과 SWRL 스타일 비즈니스 규칙이 LLM 프롬프트 규칙과 어떻게 역할 분담되는가?
- R2RML로 관계형 테이블(SQLite/Unity Catalog)을 RDF 그래프로 실체화할 때 식별자·NULL·증분 갱신을 어떻게 통제하는가?
- OntoBricks의 4단계(Design → Map → Reason/Validate → Serve)와 Unity Catalog·SQL Warehouse·Lakebase·GitOps 경계는 어떻게 동작하는가?
- 온톨로지를 FastMCP·GraphQL로 노출하고, Agent가 triple provenance에 근거해 답하거나 기권(abstention)하도록 어떻게 검증하는가?

## 설계 기준

- 단원 수(22소단원)는 개념의 선후 관계와 실습 경계에 따라 자연스럽게 구성했다.
- 모든 소단원은 **예제 기반 관찰 → 실패 재현 → 진단·복구**를 한 쌍으로 포함한다.
- 모든 기본 실습은 로컬 Python·SQLite·Turtle fixture·fake LLM으로 100% 오프라인 재현 가능하며, Databricks/외부 LLM 연동은 선택 단계로 격리한다.
- 도메인 예제는 사내 운영 지식 그래프 **`AX Ops Context Lab`**(Service, DataPipeline, Dataset, Incident, OwnerTeam, Runbook)으로 통일해 점진적으로 확장한다.

## 로드맵 체크포인트

- **O1~O3**: 온톨로지 핵심 모델·추론·검증 기반 (RDF/SPARQL → OWL/OWA → OWL 2 RL/SWRL/SHACL)
- **O4~O5**: R2RML 매핑 파이프라인 & OntoBricks Context Factory 로컬 에뮬레이션·Databricks 배포 구조
- **O6**: AX Agent·MCP·GraphQL 서빙 및 평가·보안 게이트 통합

## 단계 지도

| 단계 | 주제 | 단원 수 | 핵심 결과물 |
| :--- | :--- | ---: | :--- |
| **O1** | AX와 온톨로지 실행 모델 (RDF & SPARQL) | 3 | 표준 라이브러리·`rdflib` 기반 운영 트리플 그래프와 SPARQL 질의 |
| **O2** | TBox 설계와 RDFS/OWL 의미론 | 4 | `ops_tbox.ttl` 설계 및 OWA/CWA·공리 불변식 관찰 |
| **O3** | 결정론적 추론과 품질 검증 (OWL 2 RL · SWRL · SHACL) | 4 | 추론 diff 파이프라인과 `ops_shapes.ttl` SHACL 품질 게이트 |
| **O4** | 관계형 데이터에서 지식 그래프로 (R2RML & 매핑) | 3 | SQLite 테이블 → R2RML 매핑·증분 실체화·계보 추적 파이프라인 |
| **O5** | OntoBricks 아키텍처와 Context Factory 실전 | 4 | 로컬 미니 OntoBricks 4단계 엔진, LLM 제안-인간 승인 거버넌스, DABs 체크리스트 |
| **O6** | AX 프로그래밍 통합 (MCP · GraphQL · Agent Grounding) | 4 | FastMCP + API 시맨틱 서버, 근거 강제 Agent, Golden 평가·보안 게이트 |

## 소단원 지도

| ID | 소단원 | 목표 | 선행 |
| :--- | :--- | :--- | :--- |
| **O1-1** | AX에서 온톨로지가 필요한 이유: RDB/ORM vs Triple | 동일 운영 질문을 SQLite 테이블과 SPO triple로 비교 구현 | - |
| **O1-2** | IRI·Literal·Blank Node와 Turtle 직렬화 | 전역 식별자(IRI)와 값 타입, Turtle 표현을 `rdflib`로 관찰 | O1-1 |
| **O1-3** | 그래프 탐색과 SPARQL 패턴 매칭 | BGP·OPTIONAL·FILTER·프로퍼티 경로로 다중 홉 영향도 질의 | O1-2 |
| **O2-1** | TBox vs ABox와 다중 분류 계층 | 스키마와 인스턴스 분리, Java 단일 상속과 RDFS 다중 분류 비교 | O1-3 |
| **O2-2** | ObjectProperty·DataProperty와 `domain`/`range` 추론 | `domain`/`range`가 검증 제약이 아니라 타입 추론 규칙임을 재현 | O2-1 |
| **O2-3** | Open World Assumption(OWA) vs Closed World Assumption(CWA) | 부재(absence)와 거짓(false)의 차이를 Java/SQL과 비교 검증 | O2-2 |
| **O2-4** | OWL 공리와 속성 특성 | `TransitiveProperty`, `InverseOf`, `DisjointWith`, `FunctionalProperty` 모델링 | O2-3 |
| **O3-1** | OWL 2 RL 추론 엔진과 Materialization | `owlrl`로 명시적 사실과 추론된 사실의 diff를 정량 관찰 | O2-4 |
| **O3-2** | 비즈니스 규칙(SWRL 스타일)과 결정 테이블 | 위험 등급·에스컬레이션 규칙을 프롬프트 대신 결정론적 규칙으로 분리 | O3-1 |
| **O3-3** | SHACL(`pyshacl`)로 Closed-World 데이터 품질 검증 | 필수 속성·카디널리티·값 범위를 Shape로 검증하고 위반 리포트 해석 | O3-2 |
| **O3-4** | 추론 실패와 운영 한계 진단 | 순환 의존·추론 폭발·불일치 공리를 재현하고 안전한 규칙 경계로 복구 | O3-3 |
| **O4-1** | 테이블-온톨로지 간극과 R2RML 구조 | `TriplesMap`, `LogicalTable`, `SubjectMap`, `PredicateObjectMap` 해석 | O3-4 |
| **O4-2** | 관계형 테이블 → RDF 실체화 파이프라인 | SQLite 운영 테이블을 결정론적 IRI 템플릿으로 RDF 그래프에 매핑 | O4-1 |
| **O4-3** | 증분 갱신(Incremental Materialization)과 Provenance | 소스 변경 시 named graph 단위 교체로 stale triple 제거 및 멱등 빌드 | O4-2 |
| **O5-1** | OntoBricks 4단계 아키텍처 해부 | Design(OWL) → Map(R2RML) → Reason/Validate → Serve 흐름 전체 조립 | O4-3 |
| **O5-2** | Unity Catalog · SQL Warehouse · Lakebase 상태 경계 | 메타데이터 소스, 빌드 연산, 그래프/감사 저장소의 소유권 분리 모델링 | O5-1 |
| **O5-3** | LLM 제안 · 인간 승인 온톨로지 거버넌스와 GitOps | 스키마 기반 LLM TBox/R2RML 초안 → SHACL/diff 검증 → 승인 커밋 루프 | O5-2 |
| **O5-4** | OntoBricks 로컬 에뮬레이션과 Databricks App/DABs 배포 | 로컬 Postgres/SQLite 에뮬레이션과 Databricks 선택 연동·드리프트 복구 | O5-3 |
| **O6-1** | 온톨로지 기반 MCP Tool 계약 설계 | 도메인 탐색·그래프 순회·SHACL 점검(`check_entity_shacl_facets`) MCP 도구화 | O5-4 |
| **O6-2** | GraphQL/REST와 MCP가 공유하는 Semantic Service | 동일 온톨로지 코어를 HTTP/GraphQL과 FastMCP 어댑터로 중복 없이 노출 | O6-1 |
| **O6-3** | Ontology-Grounded AX Agent와 Abstention | Vector RAG와 Graph/Ontology Grounding 비교, 인용 강제와 기권 경계 구현 | O6-2 |
| **O6-4** | AX 온톨로지 평가·보안·운영 게이트 | 프롬프트 인젝션·권한 분리·Golden 질의 회귀 테스트로 릴리스 게이트 완성 | O6-3 |

---

## O1. AX와 온톨로지 실행 모델 (RDF & SPARQL)

- **관찰 축**: 테이블 스키마 vs `(subject, predicate, object)` triple, IRI identity, Turtle, SPARQL 바인딩
- **통합 예제**: `examples/o1_1_rdb_vs_triple.py`에서 시작해 `rdflib.Graph` 기반 운영 그래프 질의까지 확장
- **핵심 실패**: 문자열 라벨을 식별자로 써서 생기는 이름 충돌, Blank Node 재조인 실패, OPTIONAL 누락으로 인한 행 소실

### [O1-1] AX에서 온톨로지가 필요한 이유: RDB/ORM vs Triple

- 이해할 것: 스키마가 자주 확장되고 다중 홉 관계를 탐색하는 AX 컨텍스트에서 RDB 테이블·JSON 문서·RDF 그래프가 각각 어떤 비용과 유연성을 가지는지 구분한다.
- 직접 관찰: `examples/o1_1_rdb_vs_triple.py`를 실행해 SQLite 테이블 조인과 파이썬 SPO triple 저장소에서 새 관계(`mitigatedBy`) 추가 시 스키마 변경 범위와 질의 결과를 비교한다.
- 예제·실습: `src/ontology_lab/lessons/o1_1_rdb_vs_triple.py`에 새 관계 유형과 2홉 영향도 탐색 함수를 직접 구현한다.
- 실패 실험과 복구: RDB에서 누락된 외래 키/다형성 관계와 triple 저장소에서 오타 난 predicate 문자열이 조용히 빈 결과를 반환하는 문제를 재현하고, 상수/어휘(vocabulary) 경계로 복구한다.
- 완료 기준: RDB가 유리한 구간(트랜잭션·집계)과 온톨로지가 유리한 구간(의미 통합·추론·에이전트 컨텍스트)을 코드 증거로 설명한다.

### [O1-2] IRI·Literal·Blank Node와 Turtle 직렬화

- 이해할 것: RDF의 세 노드 종류(`URIRef/IRI`, `Literal` + datatype/lang, `BNode`)와 전역 식별자(namespace prefix)가 어떻게 서로 다른 시스템의 데이터를 충돌 없이 병합하는지 이해한다.
- 직접 관찰: `rdflib` 도입 후 동일 그래프를 Turtle(`.ttl`), N-Triples(`.nt`), JSON-LD로 직렬화하고 triple 개수와 노드 타입을 비교한다.
- 예제·실습: 운영 서비스·파이프라인·팀 개체를 `Namespace("https://ops.example.org/ns#")` 기반 IRI와 typed literal(`xsd:integer`, `xsd:dateTime`)로 구성한다.
- 실패 실험과 복구: (1) 두 소스가 같은 로컬 ID(`svc-1`)를 상대/비일관 IRI로 만들어 의도치 않게 병합되거나 분리되는 실패, (2) Blank Node가 재직렬화 후 ID가 바뀌어 외부 참조가 끊기는 실패를 재현하고 결정론적 IRI로 복구한다.
- 완료 기준: IRI 설계 규칙과 Literal 타입 명시가 그래프 병합과 질의 정확도에 미치는 영향을 출력으로 증명한다.

### [O1-3] 그래프 탐색과 SPARQL 패턴 매칭

- 이해할 것: SPARQL의 Basic Graph Pattern(BGP), `OPTIONAL`, `FILTER`, property path(`+`, `*`)가 SQL JOIN·재귀 CTE와 어떻게 대응되고 달라지는지 이해한다.
- 직접 관찰: 동일 그래프에 대해 파이썬 수동 루프 탐색과 SPARQL 질의 결과, 바인딩 변수, `ops:dependsOn+` 전이 경로 탐색 결과를 비교한다.
- 예제·실습: "특정 `DataPipeline` 장애 시 영향받는 모든 상위 `Service`와 담당 `OwnerTeam` 및 선택적 `Runbook`"을 반환하는 SPARQL 질의를 작성한다.
- 실패 실험과 복구: (1) `Runbook`이 없는 서비스가 필수 BGP 때문에 결과에서 통째로 누락되는 실패를 재현하고 `OPTIONAL`로 복구한다. (2) 문자열 타입 불일치로 `FILTER`가 매칭되지 않는 실패를 진단·수정한다.
- 완료 기준: 다중 홉 질의에서 누락 방지(`OPTIONAL`)와 경로 연산(`+`)의 동작을 테스트로 검증한다.

### O1 단계 결과물

- `rdflib` 기반 `AX Ops Context Lab` 초기 그래프와 SPARQL 영향도 질의 모듈 + 단위 테스트.

---

## O2. TBox 설계와 RDFS/OWL 의미론

- **관찰 축**: TBox(클래스/속성 공리) vs ABox(개체 사실), `rdf:type` 추론, OWA/CWA 차이, 공리 위반
- **통합 예제**: `examples/o2_3_owa_vs_cwa.py`로 OWA/CWA 차이를 먼저 관찰한 뒤 실제 `ops_tbox.ttl` 설계로 확장
- **핵심 실패**: `rdfs:domain`/`rdfs:range`를 입력 검증으로 오해해 엉뚱한 타입이 추론되는 문제, OWA에서 부재를 거짓으로 단정, `DisjointWith` 위반

### [O2-1] TBox vs ABox와 다중 분류 계층

- 이해할 것: 온톨로지의 스키마 계층(TBox)과 사실 계층(ABox)을 파일·네임스페이스 단위로 분리하는 이유와, 한 개체가 동시에 여러 클래스(`DataPipeline`이면서 `CriticalAsset`)에 속할 수 있는 다중 분류를 Java 단일 상속과 비교한다.
- 직접 관찰: `ops_tbox.ttl`과 `ops_abox.ttl`을 분리 로드해 합친 그래프와 각 그래프의 triple 수·클래스 계층을 출력한다.
- 예제·실습: `Asset` → `Service` / `DataPipeline` / `Dataset`, `Incident`, `OwnerTeam`, `Runbook` 계층을 Turtle TBox로 정의한다.
- 실패 실험과 복구: TBox와 ABox를 한 파일에 섞었을 때 스키마 변경과 데이터 교체가 꼬이는 문제를 확인하고, 그래프 분리 로드 구조로 복구한다.
- 완료 기준: TBox와 ABox의 변경 주기·소유권 차이를 코드 구조로 설명한다.

### [O2-2] ObjectProperty·DataProperty와 `domain`/`range` 추론

- 이해할 것: OWL에서 개체 간 관계(`ObjectProperty`)와 값 속성(`DataProperty`)을 구분하고, `rdfs:domain`/`rdfs:range`는 RDB의 `CHECK`/FK처럼 **입력을 거부하는 제약이 아니라 주어·목적어에 새 `rdf:type`을 추론하는 공리**임을 이해한다.
- 직접 관찰: `OwnerTeam` 개체에 실수로 `dependsOn` 관계를 붙였을 때 에러가 나지 않고 그 팀이 `Service`로 추론되는 현상을 직접 관찰한다.
- 예제·실습: `dependsOn`, `readsFrom`, `ownedBy`, `hasSeverity`, `hasRunbook` 속성의 `domain`/`range`를 정의하고 과도한 `domain` 선언의 부작용을 비교한다.
- 실패 실험과 복구: 넓은 범용 속성(`hasOwner`)에 좁은 `domain`(예: `Service`)을 선언해 `Dataset`이 `Service`로 오분류되는 실패를 재현하고, 상위 클래스(`Asset`) 또는 local restriction으로 복구한다.
- 완료 기준: "`domain`/`range`는 검증기가 아니라 추론기"라는 원리를 실패 재현과 수정 코드로 설명한다.

### [O2-3] Open World Assumption(OWA) vs Closed World Assumption(CWA)

- 이해할 것: Java/RDB는 "데이터가 없으면 거짓/위반(CWA)"이지만, OWL은 "데이터가 없으면 아직 모를 뿐(OWA)"이라는 전제가 왜 다중 소스 통합에 필요하며 언제 함정이 되는지 이해한다.
- 직접 관찰: `examples/o2_3_owa_vs_cwa.py`를 실행해 "런북이 기록되지 않은 서비스"를 CWA 검증기와 OWA 추론기가 서로 다르게 판정하는 결과를 비교한다.
- 예제·실습: 필수 속성 부재와 배타 조건(`owl:differentFrom`, `owl:AllDifferent`)이 OWA에서 어떻게 해석되는지 테스트로 작성한다.
- 실패 실험과 복구: "담당 팀이 없는 장애"를 OWL 공리만으로 차단하려다 통과해 버리는 실패를 재현하고, 추론(OWA)과 데이터 품질 검증(CWA/SHACL) 경계를 분리한다.
- 완료 기준: 어떤 요구사항은 OWL(OWA)로, 어떤 요구사항은 SHACL(CWA)로 풀어야 하는지 판단 기준을 제시한다.

### [O2-4] OWL 공리와 속성 특성

- 이해할 것: `TransitiveProperty`(`dependsOn`), `InverseOf`(`ownedBy` ↔ `owns`), `DisjointWith`(`Service` ⊥ `OwnerTeam`), `FunctionalProperty`(단일 소유 팀)가 도메인 지식과 불변식을 어떻게 선언적으로 표현하는지 이해한다.
- 직접 관찰: 각 속성 특성을 `ops_tbox.ttl`에 선언하고, 역관계·전이 관계가 코드 반복 없이 모델로 표현되는 구조를 확인한다.
- 예제·실습: `AX Ops Context Lab`의 핵심 공리를 완성하고 정합성 점검용 ABox fixture(정상/위반 세트)를 만든다.
- 실패 실험과 복구: `DisjointWith` 관계인 두 클래스에 같은 개체를 지정하거나 `FunctionalProperty`에 두 개의 서로 다른 개체를 연결했을 때 생기는 논리 충돌을 확인하고 ABox 오류를 복구한다.
- 완료 기준: 4가지 OWL 속성 특성의 의미와 잘못 선언했을 때의 위험을 예제로 설명한다.

### O2 단계 결과물

- `ops_tbox.ttl` 도메인 온톨로지 파일과 정상·위반 ABox fixture, OWA/CWA 비교 테스트.

---

## O3. 결정론적 추론과 품질 검증 (OWL 2 RL · SWRL · SHACL)

- **관찰 축**: asserted graph vs inferred graph diff, 규칙 발화 로그, SHACL `conforms` 및 `ValidationReport`
- **통합 예제**: `ops_tbox.ttl` + `ops_abox.ttl`에 `owlrl` 추론과 `pyshacl` 검증을 순차 적용하는 파이프라인
- **핵심 실패**: 추론 전 검증으로 인한 false negative, 잘못된 규칙으로 인한 추론 폭발, SHACL 위반 무시 후 오염된 컨텍스트 서빙

### [O3-1] OWL 2 RL 추론 엔진과 Materialization

- 이해할 것: OntoBricks가 채택한 프로파일인 **OWL 2 RL**이 왜 대규모 데이터 실체화(materialization)에 실용적인지 이해하고, `owlrl`로 closure를 계산한다.
- 직접 관찰: 추론 전 triple 수(`asserted`)와 추론 후 triple 수(`materialized`), 그리고 새로 추가된 `inferred = materialized - asserted` 집합을 직접 출력한다.
- 예제·실습: `dependsOn`(전이)과 `ownedBy`/`owns`(역관계), `subClassOf` 추론이 실제 ABox에 어떤 새 triple을 생성하는지 확인하는 함수를 구현한다.
- 실패 실험과 복구: 원본 그래프를 in-place로 추론해 asserted와 inferred의 경계가 사라져 재빌드/디버깅이 불가능해지는 문제를 재현하고, 그래프 복제·분리 저장 패턴으로 복구한다.
- 완료 기준: asserted/inferred diff를 테스트로 검증하고 materialization 비용과 장단점을 설명한다.

### [O3-2] 비즈니스 규칙(SWRL 스타일)과 결정 테이블

- 이해할 것: OntoBricks의 SWRL/결정 테이블 레이어가 하는 역할 — *"Tier-1 서비스가 의존하는 파이프라인에 SEV-1 장애가 발생하면 해당 서비스는 `ImpactStatus = HighRisk`"* 같은 도메인 규칙을 LLM 프롬프트가 아니라 결정론적 규칙으로 실행하는 이유를 이해한다.
- 직접 관찰: 동일 입력에 대해 규칙 발화 결과와 발화 근거(매칭된 조건 triple 목록)를 로그로 확인한다.
- 예제·실습: SPARQL `CONSTRUCT` 또는 Python 규칙 평가기로 SWRL 스타일 규칙(`If ... Then infer ...`)과 결정 테이블(Severity × Tier → EscalationLevel)을 구현한다.
- 실패 실험과 복구: 규칙 적용 순서에 따라 결과가 달라지거나(비수렴), 동일 규칙을 프롬프트에 넣었을 때 LLM 표현 변형으로 판정이 흔들리는 실패를 비교 재현하고 결정론적 규칙 경계로 복구한다.
- 완료 기준: 고정 입력에 대해 100% 재현 가능한 규칙 추론과 발화 근거(provenance) 출력을 테스트로 검증한다.

### [O3-3] SHACL(`pyshacl`)로 Closed-World 데이터 품질 검증

- 이해할 것: SHACL(`sh:NodeShape`, `sh:property`, `sh:minCount`, `sh:maxCount`, `sh:datatype`, `sh:class`, `sh:in`)이 OWL의 OWA를 보완해 실제 운영 데이터 품질 게이트 역할을 하는 방식을 이해한다.
- 직접 관찰: `pyshacl.validate()`가 반환하는 `(conforms, results_graph, results_text)`에서 위반 노드(`sh:focusNode`), 경로(`sh:resultPath`), 메시지(`sh:resultMessage`)를 구조화해 파싱한다.
- 예제·실습: `ops_shapes.ttl`을 작성해 "모든 `CriticalService`는 반드시 1개 이상의 `OwnerTeam`과 `Runbook`을 가져야 하며 `tier`는 `1..3` 정수여야 한다"는 계약을 검증한다.
- 실패 실험과 복구: (1) 추론 전 ABox에만 SHACL을 돌려 상위 클래스/추론 타입 누락으로 오탐이 나는 경우, (2) 위반 데이터를 고쳐 `conforms=True`로 복구하는 과정을 검증한다.
- 완료 기준: SHACL 위반 시 구조화된 실패 리포트를 반환하고 배포 게이트를 중단시키는 테스트를 통과한다.

### [O3-4] 추론 실패와 운영 한계 진단

- 이해할 것: 실무 온톨로지 운영에서 발생하는 순환 의존(`A dependsOn B dependsOn A`), 과도한 추론 폭발(불필요한 대칭/전이 쌍 급증), `owl:Nothing` 불일치 공리의 진단과 안전장치를 이해한다.
- 직접 관찰: 순환 그래프와 disjoint 위반 그래프에 추론기·검증기를 실행해 생성 triple 수, 소요 시간, 불일치 탐지 결과를 관찰한다.
- 예제·실습: 최대 추론 triple 예산(budget)·순환 의존 탐지 SPARQL·disjoint 위반 SHACL 체크를 포함한 안전 추론 래퍼를 작성한다.
- 실패 실험과 복구: 의도적으로 `Service`와 `OwnerTeam`에 동시 할당된 개체와 순환 `dependsOn`을 주입해 탐지·격리하고 정상 상태로 복구한다.
- 완료 기준: 추론 안전장치(budget, cycle check, contradiction check)가 실패 케이스를 조기 차단함을 테스트로 증명한다.

### O3 단계 결과물

- `ops_tbox.ttl` + `ops_shapes.ttl` + 결정론적 추론·규칙·SHACL 검증 파이프라인 (O1~O3 체크포인트 완료).

---

## O4. 관계형 데이터에서 지식 그래프로 (R2RML & 매핑)

- **관찰 축**: SQL 테이블 행 → R2RML 선언 → 결정론적 IRI → RDF triple, named graph 계보, 멱등 재빌드
- **통합 예제**: 로컬 SQLite 운영 테이블(`services`, `pipelines`, `datasets`, `incidents`, `dependencies`)을 R2RML 스타일 매핑으로 RDF 그래프에 실체화
- **핵심 실패**: 공백/특수문자가 IRI를 깨뜨리는 문제, NULL 컬럼이 빈 리터럴로 들어가는 문제, 소스 행 삭제 후 stale triple 잔존

### [O4-1] 테이블-온톨로지 간극과 R2RML 구조

- 이해할 것: 왜 OntoBricks가 임의의 Python ETL 스크립트 대신 W3C 표준 **R2RML**(`rr:TriplesMap`, `rr:logicalTable`, `rr:subjectMap`, `rr:predicateObjectMap`, `rr:template`)로 테이블-온톨로지 매핑을 선언하는지 이해한다.
- 직접 관찰: SQL 테이블 스키마와 대응하는 R2RML 매핑 문서(Turtle/YAML 선언)를 나란히 두고 어떤 컬럼이 Subject IRI, Predicate, Object(IRI vs Literal)로 변환되는지 추적한다.
- 예제·실습: `services`와 `dependencies` 테이블을 `ops_tbox.ttl`에 연결하는 R2RML 선언 문서를 작성하고 파싱 결과를 확인한다.
- 실패 실험과 복구: 잘못된 컬럼명 참조나 `rr:termType` 혼동(외래 키를 IRI가 아닌 문자열 Literal로 매핑해 그래프 연결이 끊어지는 문제)을 재현하고 복구한다.
- 완료 기준: R2RML의 4대 구성요소와 외래 키의 IRI 참조 매핑 원리를 코드로 설명한다.

### [O4-2] 관계형 테이블 → RDF 실체화 파이프라인

- 이해할 것: SQLite(Unity Catalog 테이블의 로컬 대역)에서 R2RML 선언을 실행해 RDF 그래프를 실체화하는 변환기 구현과 엣지 케이스(URL percent-encoding, NULL skip, 다대다 조인 테이블)를 이해한다.
- 직접 관찰: 입력 테이블 행 수, 변환된 triple 수, 생성된 IRI 목록, NULL 컬럼 생략 로그를 비교한다.
- 예제·실습: R2RML 선언을 읽어 SQLite 테이블을 `rdflib.Graph`로 변환하고 직후 SHACL 게이트(`O3-3`)를 통과시키는 파이프라인을 구현한다.
- 실패 실험과 복구: (1) 공백·슬래시가 든 서비스명(`billing/v2 api`)이 잘못된 IRI를 만드는 실패를 percent-encoding으로 복구, (2) NULL `runbook_url`이 빈 문자열 triple을 만드는 실패를 NULL skip으로 복구한다.
- 완료 기준: 관계형 fixture → RDF 실체화 → SHACL 검증까지 한 번에 통과하는 통합 테스트를 작성한다.

### [O4-3] 증분 갱신(Incremental Materialization)과 Provenance

- 이해할 것: 소스 테이블이 갱신·삭제될 때 전체 그래프를 매번 덮어쓰지 않고 **Named Graph(도메인/테이블 단위 그래프)와 출처 메타데이터(provenance)**로 증분 교체하는 방법을 이해한다.
- 직접 관찰: 특정 테이블에서 행 1건을 수정·삭제한 뒤 단순 append 방식과 named graph 교체 방식의 남은 triple을 diff로 비교한다.
- 예제·실습: `Dataset`(여러 named graph를 담는 컨테이너)을 사용해 `urn:source:services`, `urn:source:incidents`, `urn:inferred:ops` 그래프를 분리하고 멱등 재빌드를 구현한다.
- 실패 실험과 복구: 단순 `graph.parse()` append로 삭제된 장애가 유령(stale) triple로 남아 잘못된 경보를 내는 실패를 재현하고, named graph 단위 원자적 교체로 복구한다.
- 완료 기준: 삽입·수정·삭제 후 재실행해도 항상 동일한 최종 그래프를 얻는 멱등성 테스트를 통과한다.

### O4 단계 결과물

- SQLite → R2RML 선언 기반 증분 실체화 + SHACL 게이트 파이프라인.

---

## O5. OntoBricks 아키텍처와 Context Factory 실전

- **관찰 축**: OntoBricks 4단계(Design → Map → Reason/Validate → Serve), Unity Catalog/Lakebase/GitOps 책임 경계, LLM 초안 승인 diff
- **통합 예제**: `examples/o5_1_mini_ontobricks_pipeline.py`를 확장해 로컬 미니 OntoBricks Context Factory 완성
- **핵심 실패**: LLM이 생성한 잘못된 R2RML/TBox를 무검증 반영해 그래프가 오염되는 사고, Lakebase 라이브 상태와 Git 저장소 간 드리프트

### [O5-1] OntoBricks 4단계 아키텍처 해부

- 이해할 것: `databrickslabs/ontobricks`가 표방하는 **Context Factory**의 4단계(**Design TBox → Map R2RML → Reason/Validate OWL 2 RL·SWRL·SHACL → Serve GraphQL·MCP**)와 각 단계의 입출력 아티팩트를 구조적으로 이해한다.
- 직접 관찰: `examples/o5_1_mini_ontobricks_pipeline.py`를 실행하고, `O1~O4`에서 만든 컴포넌트가 OntoBricks의 어느 단계와 정확히 대응하는지 매핑표로 확인한다.
- 예제·실습: `DomainBundle`(TBox + R2RML + Rules + SHACL Shapes + Metadata)을 받아 4단계를 순서대로 실행하고 빌드 리포트(생성 triple, 추론 triple, SHACL 통과 여부)를 산출하는 `ContextFactory` 클래스를 구현한다.
- 실패 실험과 복구: 3단계(SHACL 검증) 실패 시 4단계(서빙)에 불완전한 그래프가 노출되는 파이프라인 버그를 재현하고, fail-closed 스테이징 승격(promotion) 게이트로 복구한다.
- 완료 기준: OntoBricks의 4단계 파이프라인을 로컬에서 end-to-end로 실행하고 단계별 아티팩트를 검증한다.

### [O5-2] Unity Catalog · SQL Warehouse · Lakebase 상태 경계

- 이해할 것: 실제 Databricks 환경에서 OntoBricks가 사용하는 세 인프라 계층의 역할 분리를 이해한다.
  - **Unity Catalog**: 거버넌스 대상 테이블/컬럼 메타데이터와 원천 데이터(Source of Truth)
  - **Databricks SQL Warehouse**: R2RML SQL 매핑 쿼리와 빌드 실행 엔진
  - **Databricks Lakebase(Postgres)**: 도메인 레지스트리, 인스턴스 클레임, 감사 로그(audit trail), 고속 트리플 저장소
- 직접 관찰: 로컬에서 `CatalogMetadataAdapter`(Unity Catalog 대역), `SqlExecutionAdapter`(SQL Warehouse 대역), `GraphRegistryStore`(Lakebase 대역)의 Protocol 경계와 상태 변화(빌드 버전, 감사 로그)를 관찰한다.
- 예제·실습: 세 경계를 `typing.Protocol`로 추상화하고 로컬 SQLite 기반 구현체와 빌드 감사 로그(누가·언제·어떤 버전의 TBox/R2RML로 빌드했는지)를 구현한다.
- 실패 실험과 복구: 원천 테이블 스키마 변경(컬럼 rename)으로 SQL 매핑 빌드가 실패했을 때, 기존 Lakebase 서빙 버전이 손상되지 않고 이전 활성 버전으로 유지·롤백되는지 재현·검증한다.
- 완료 기준: 메타데이터·연산·상태 저장소의 책임을 분리하고 빌드 실패 시 서빙 무결성이 보존됨을 테스트로 증명한다.

### [O5-3] LLM 제안 · 인간 승인 온톨로지 거버넌스와 GitOps

- 이해할 것: OntoBricks의 핵심 철학인 **"LLM이 만들고 사람은 승인한다(AI-assisted, human-governed)"** 워크플로우 — Unity Catalog 메타데이터에서 LLM이 TBox/R2RML 초안을 제안하더라도, SHACL·문법 검증·diff 리뷰·GitOps(OWL/R2RML/SHACL 파일 미러링)를 거쳐야만 승격되는 거버넌스 구조를 이해한다.
- 직접 관찰: Fake LLM이 생성한 정상 초안과 결함 초안(존재하지 않는 컬럼 참조, disjoint 누락)을 자동 검증기가 걸러내는 diff와 승인 상태 전이(`DRAFT → VALIDATED → APPROVED → PUBLISHED`)를 관찰한다.
- 예제·실습: 테이블 스키마 JSON에서 TBox/R2RML 초안을 생성하는 `OntologyProposalService`(Fake LLM 주입)와 자동 검증 + 인간 승인 게이트 + 파일 내보내기(GitOps 스냅샷)를 구현한다.
- 실패 실험과 복구: LLM이 환각으로 존재하지 않는 테이블 컬럼(`owner_email`)을 R2RML에 넣거나 위험한 공리를 추가한 경우, 자동 dry-run 검증에서 `REJECTED`로 차단하고 수정 후 재승인하는 흐름을 검증한다.
- 완료 기준: 무검증 LLM 출력이 프로덕션 온톨로지로 직행할 수 없는 상태 머신과 회귀 테스트를 완성한다.

### [O5-4] OntoBricks 로컬 에뮬레이션과 Databricks App/DABs 배포

- 이해할 것: OntoBricks가 **Databricks Asset Bundles(DABs)**와 **Databricks App**으로 패키징되는 구성 요소(app manifest, 환경 변수/시크릿, Lakebase 연결, MCP 서버 동반 배포)와, 라이브 저장소(Lakebase)와 Git 저장소 간 드리프트(drift) 감지·복구 절차를 이해한다.
- 직접 관찰: 로컬 번들 설정 파일 검증, 도메인 스냅샷 해시 비교(Git vs Registry), 그리고 선택적 Databricks 환경 설정 체크리스트(dry-run)를 출력으로 확인한다.
- 예제·실습: 도메인 번들의 checksum을 비교해 GitOps 스냅샷과 라이브 레지스트리 사이의 드리프트를 탐지하고 재동기화(reconcile)하는 CLI 명령을 구현한다.
- 실패 실험과 복구: 라이브 레지스트리만 직접 수정돼 Git 정의와 어긋난 드리프트 상태를 재현하고, 드리프트 감지 → 안전 백업 → Git 정본 기준 재동기화로 복구한다.
- 완료 기준: 로컬 에뮬레이션에서 배포 설정 검증과 드리프트 복구 테스트를 통과한다(실제 Databricks 배포는 선택 사항).

### O5 단계 결과물

- 로컬 미니 OntoBricks Context Factory(4단계 엔진 + Protocol 어댑터 + 승인 거버넌스 + 드리프트 복구) (O4~O5 체크포인트 완료).

---

## O6. AX 프로그래밍 통합 (MCP · GraphQL · Agent Grounding)

- **관찰 축**: MCP tool schema/structured content, API/MCP 코어 공유, triple provenance 인용, 기권(abstention)과 보안 경계
- **통합 예제**: `AX Ops Context Lab` 코어 위에 FastMCP + HTTP/GraphQL 어댑터 + Ontology-Grounded Agent 연결
- **핵심 실패**: Vector 검색만으로 다중 홉 관계를 놓치는 실패, 근거 없는 환각 답변, 프롬프트 인젝션으로 온톨로지 쓰기 도구 호출 시도

### [O6-1] 온톨로지 기반 MCP Tool 계약 설계

- 이해할 것: OntoBricks의 네이티브 MCP 서버처럼 AI Agent가 지식 그래프를 안전하게 탐색하도록 만드는 도구 계약 — 도메인 목록 조회(`list_domains`), 개체/영향도 탐색(`trace_impact`), SHACL 적합성 점검(`check_entity_shacl_facets` 패턴)을 설계한다.
- 직접 관찰: `TypedDict`/Pydantic 기반 도구 입력·출력 스키마가 FastMCP JSON Schema와 `ToolResult.structured_content`로 노출되는 형태를 관찰한다.
- 예제·실습: `SemanticQueryService`의 평범한 Python 함수를 먼저 작성하고, FastMCP read-only 도구(`read_only_hint=True`)로 등록해 in-process MCP Client로 호출한다.
- 실패 실험과 복구: 임의의 원시 SPARQL 문자열을 에이전트에게 그대로 열어줬을 때 발생하는 과도한 쿼리/정보 노출 위험을 관찰하고, 파라미터화된 안전 도구 계약과 결과 limit/timeout으로 복구한다.
- 완료 기준: 도메인 탐색·영향도 순회·SHACL 점검 도구가 결정론적 structured content를 반환함을 MCP 통합 테스트로 검증한다.

### [O6-2] GraphQL/REST와 MCP가 공유하는 Semantic Service

- 이해할 것: OntoBricks가 GraphQL API, REST, MCP를 동시에 제공하면서도 비즈니스 의미론이 중복되지 않도록 **단일 Semantic Service 코어** 아래 어댑터를 분리하는 구조를 이해한다.
- 직접 관찰: 같은 영향도 질의를 HTTP/GraphQL 스타일 엔드포인트와 FastMCP 도구로 각각 호출해 동일한 도메인 결과와 출처(provenance)가 반환됨을 비교한다.
- 예제·실습: `SemanticService`를 공유하는 FastAPI 엔드포인트와 FastMCP 서버를 조립하고, 그래프 저장소 교체(in-memory vs SQLite/named graph) 시 양쪽 어댑터 코드가 바뀌지 않음을 확인한다.
- 실패 실험과 복구: HTTP 어댑터와 MCP 어댑터에 서로 다른 필터 로직이 복제돼 같은 질문에 다른 답이 나오는 드리프트를 재현하고, 코어 서비스 단일화로 복구한다.
- 완료 기준: 동일 입력에 대해 HTTP와 MCP 응답 계약이 일치함을 통합 테스트로 검증한다.

### [O6-3] Ontology-Grounded AX Agent와 Abstention

- 이해할 것: 텍스트 청크 유사도 기반 **Vector RAG**와 구조적 관계·추론 기반 **Ontology Grounding**이 각각 언제 강하고 약한지 비교하고, LLM이 반드시 검색된 triple provenance를 인용하며 근거가 없으면 기권(abstention)하도록 설계한다.
- 직접 관찰: 다중 홉 운영 질문("파이프라인 P1 장애 시 영향받는 Tier-1 서비스와 런북")에 대해 단순 키워드/텍스트 검색과 온톨로지 추론 검색의 컨텍스트 품질 차이를 비교한다.
- 예제·실습: MCP 도구를 호출해 추론 근거(evidence triples)를 수집하고, Fake Model Client로 `GroundedAnswer(answer, evidence_iris, abstained)` 구조화 응답을 검증하는 Agent 루프를 구현한다.
- 실패 실험과 복구: (1) 그래프에 없는 서비스에 대해 모델이 그럴듯한 런북을 지어내는 환각(fabrication)을 인용 검증기(`evidence_iris ⊆ retrieved_iris`)로 차단하고, (2) 근거 부족 시 `abstained=True`로 안전하게 기권하도록 복구한다.
- 완료 기준: 근거 없는 주장 차단, 정확한 다중 홉 인용, 기권 경로를 오프라인 테스트로 검증한다.

### [O6-4] AX 온톨로지 평가·보안·운영 게이트

- 이해할 것: AX 프로덕션 배포 전 반드시 갖춰야 할 3대 게이트 — (1) Golden 질의셋 회귀 평가(추론 정확도·인용 일치율·기권 정확도), (2) 프롬프트 인젝션 및 쓰기 권한 분리(`ContextVar` role + 인간 승인), (3) 스키마 변경 시 SHACL + 평가 회귀 CI 게이트를 완성한다.
- 직접 관찰: Golden 질의셋(정상 다중 홉, 경계 케이스, 미등록 개체 기권, 인젝션 시도)에 대한 평가 리포트(pass rate, failure taxonomy)를 출력한다.
- 예제·실습: Golden evaluation runner와 read/write 권한 분리 + 인젝션 방어 테스트를 통합해 `AX Ops Context Lab` 최종 검증 스위트를 완성한다.
- 실패 실험과 복구: (1) TBox 공리 하나를 실수로 제거했을 때 Golden 회귀 평가가 즉시 실패를 잡아내는 시나리오, (2) 장애 설명 문자열에 숨겨진 프롬프트 인젝션이 온톨로지 수정 도구를 호출하려 할 때 권한 경계가 차단하는 시나리오를 검증한다.
- 완료 기준: Golden eval + SHACL + 보안 경계 + `./scripts/check.sh`(또는 `check.ps1`) 전체 통과.

### O6 단계 결과물

- `AX Ops Context Lab` 최종 통합(SQLite → R2RML → OWL 2 RL/규칙 → SHACL → FastMCP/API → Ontology-Grounded Agent + Golden Eval 게이트).

---

## 전체 완료 조건

- RDB/ORM과 RDF/OWL/SHACL의 실행 모델·가정(CWA vs OWA) 차이를 코드와 출력으로 설명한다.
- `ops_tbox.ttl`, R2RML 매핑, OWL 2 RL/SWRL 추론, `ops_shapes.ttl` SHACL 품질 게이트를 직접 작성하고 실패를 복구할 수 있다.
- OntoBricks의 4단계 Context Factory와 Unity Catalog·SQL Warehouse·Lakebase·GitOps·인간 승인 거버넌스 경계를 로컬 에뮬레이션으로 설명·검증한다.
- 동일한 시맨틱 코어를 FastMCP와 HTTP/GraphQL로 노출하고, 외부 유료 LLM 없이도 Agent grounding·인용·기권·보안 경계를 결정론적으로 테스트한다.
