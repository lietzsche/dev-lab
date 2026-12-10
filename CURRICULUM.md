# AX Ontology & OntoBricks 커리큘럼

## 과정 목표

낯선 이론 용어를 외우는 대신, **이미 아는 JSON · SQL 테이블 · Java/TS 클래스**에서 출발해
온톨로지가 AX(AI Transformation) 프로그래밍에서 어떤 문제를 어떻게 푸는지 코드로 직접 확인한다.
기초 워밍업(`O0`)부터 표준 그래프·추론·검증·DB 매핑(`O1~O4`), 그리고 Databricks Labs의 오픈소스
**OntoBricks**(`databrickslabs/ontobricks`) 아키텍처와 MCP 에이전트(`O5~O6`)까지 한 계단씩 올라간다.

과정 완료 시 아래 질문에 자신의 코드와 실행 결과로 답할 수 있어야 한다.

- JSON·RDB 테이블과 지식 그래프(RDF)는 각각 어떤 상황에서 유리하고 불편한가?
- 설계도(TBox)와 실제 데이터(ABox), 추론(OWL, 열린 세계)과 검증(SHACL, 닫힌 세계)의 경계는 무엇인가?
- 왜 비즈니스 규칙을 프롬프트 대신 결정론적 추론·규칙 엔진으로 분리하는가?
- R2RML로 관계형 테이블(SQLite/Unity Catalog)을 지식 그래프로 바꾸고 증분 갱신하는 원리는 무엇인가?
- OntoBricks의 4단계(설계 → 매핑 → 추론·검증 → 서빙)와 Unity Catalog·SQL Warehouse·Lakebase·인간 승인 거버넌스는 어떻게 맞물리는가?
- 온톨로지를 FastMCP·API로 노출하고, AI 에이전트가 출처에 근거해 답하거나 기권하도록 어떻게 테스트하는가?

## 설계 기준

- **아는 것 → 모르는 것**: 모든 단원은 JSON/DB/Java·TS 비교에서 시작하고, 새 용어는 한 번에 1~2개만 도입한다.
- **백문이 불여일타 (Java-first → Python 전환)**: 핵심 온톨로지(`O0`~`O4`, 16소단원)는 가장 익숙한 **Java 17 (`java-lab/`, Maven + Apache Jena)**로 1단원부터 처음부터 직접 코딩하며 개념을 100% 체화한다. Java 구간이 끝난 뒤 `O5-1`(Python 전환 브릿지)부터 **Python**으로 이어 붙여 OntoBricks와 MCP 에이전트(`O5`~`O6`, 9소단원)를 완성한다.
- **실패와 복구 필수**: 모든 소단원은 대표 실패 1가지를 직접 재현해 눈으로 확인하고 안전하게 복구한다.
- **통일된 친숙 도메인 (`ShopOps`)**: 고객(`Customer`), 주문(`Order`), 상품(`Product`), 결제 서비스(`Service`), 주문 집계 파이프라인(`DataPipeline`), 담당 팀(`Team`).
- **전체 범위**: 7단계(`O0`~`O6`), 25소단원 (Java 온톨로지 핵심 16소단원 + Python 전환·OntoBricks·AX 에이전트 9소단원).

## 로드맵 체크포인트

- **O0~O1**: 기초 워밍업 & 표준 그래프(RDF · 전역 ID · SPARQL)
- **O2~O3**: 설계도·추론·품질 검사(OWL · OWA/CWA · OWL 2 RL · 규칙 · SHACL)
- **O4~O5**: DB 매핑(R2RML) & OntoBricks Context Factory 로컬 에뮬레이션·Databricks 배포 구조
- **O6**: AX 에이전트 · FastMCP · API 서빙 및 평가·보안 게이트

## 단계 지도

| 단계 | 주제 | 단원 수 | 핵심 결과물 |
| :--- | :--- | ---: | :--- |
| **O0** | 온톨로지 첫 만남 (Java 17) | 2 | JSON·SQLite와 3요소 트리플 비교, 설계도(TBox)-데이터(ABox) 분리 |
| **O1** | 표준 그래프로 한 걸음씩 (RDF · Turtle · SPARQL, Java/Jena) | 3 | Apache Jena 기반 전역 ID·값 타입 그래프, Turtle 직렬화, SPARQL 질의 |
| **O2** | 설계도와 추론의 규칙 (RDFS · OWL, Java/Jena) | 4 | `shopops_tbox.ttl` 설계 및 다중 분류·`domain`/`range`·OWA/CWA 관찰 |
| **O3** | 자동 추론과 품질 검사 (OWL 추론 · 규칙 · SHACL, Java/Jena) | 4 | OWL 추론 diff, 결정론적 비즈니스 규칙, Jena SHACL 품질 게이트 |
| **O4** | DB 테이블을 지식 그래프로 (R2RML 매핑, Java/JDBC) | 3 | SQLite 이커머스/운영 테이블 → R2RML 실체화·증분 갱신 파이프라인 |
| **O5** | Python 전환 & OntoBricks Context Factory (Python) | 5 | Java→Python(`rdflib`) 전환 브릿지, 로컬 미니 OntoBricks 4단계 엔진, 승인 거버넌스, DABs 구조 |
| **O6** | AX 프로그래밍 완성 (MCP · API · AI 에이전트, Python) | 4 | FastMCP + API 단일 코어 서빙, 근거 인용·기권 에이전트, Golden 평가 게이트 |

## 소단원 지도

| ID | 소단원 | 목표 | 선행 |
| :--- | :--- | :--- | :--- |
| **O0-1** | 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 (Java) | 익숙한 주문 JSON과 SQL 테이블을 Java `Triple` 3요소 문장(주어-관계-목적어)으로 바꿔 비교 | - |
| **O0-2** | 설계도(클래스/테이블) vs 실제 데이터(인스턴스/행) (Java) | Java 클래스·DB 스키마와 데이터 행의 분리를 온톨로지(TBox/ABox)로 연결 | O0-1 |
| **O1-1** | 왜 단순 문자열 대신 "전역 ID"와 "값 타입"이 필요할까? | 이름 충돌과 숫자/문자 혼동을 본 뒤 Apache Jena의 IRI(`Resource`)와 `Literal`로 해결 | O0-2 |
| **O1-2** | 같은 그래프를 파일로 저장하기: Turtle과 익명 노드 | JSON처럼 읽기 쉬운 Turtle 포맷 관찰과 Blank Node(익명 노드) 함정 체험 | O1-1 |
| **O1-3** | SQL JOIN과 비교하며 배우는 그래프 질의(SPARQL) | 1홉 패턴 조회 → 누락 방지 `OPTIONAL` → 다중 홉 경로 `+` 비교 | O1-2 |
| **O2-1** | Java/TS 상속과 다른 "다중 분류" 계층 | 한 개체가 동시에 `VIP고객`이자 `기업고객`이 되는 계층을 TBox 파일로 분리 | O1-3 |
| **O2-2** | 검증이 아니라 추론: `domain`과 `range`의 반전 | DB 제약조건처럼 보이지만 실제로는 타입을 자동 추론하는 `domain`/`range` 재현 | O2-1 |
| **O2-3** | 없으면 틀린 것(DB) vs 아직 모르는 것(온톨로지) | 닫힌 세계(CWA)와 열린 세계(OWA) 차이를 주문·담당자 예제로 비교 | O2-2 |
| **O2-4** | 코드 없이 관계를 넓히는 4가지 OWL 규칙 | 전이(`Transitive`), 역관계(`Inverse`), 배타(`Disjoint`), 단일값(`Functional`) | O2-3 |
| **O3-1** | 추론기 돌려보기: 내가 넣은 사실 vs 추론된 사실 | OWL 추론기로 자동 추론된 새 사실(diff)을 눈으로 확인하고 원본과 분리 저장 | O2-4 |
| **O3-2** | 프롬프트 대신 결정론적 비즈니스 규칙(SWRL 스타일) | VIP 주문 위험 판정·팀 알림 규칙을 프롬프트 대신 재현 가능한 규칙으로 분리 | O3-1 |
| **O3-3** | 진짜 데이터 검증기 SHACL | DB `NOT NULL`/체크 제약처럼 필수 속성·값 범위를 Shape로 검사하고 리포트 해석 | O3-2 |
| **O3-4** | 추론이 망가지는 3가지 사고와 안전장치 | 순환 의존·추론 폭발·모순 공리를 재현하고 예산·순환·모순 차단기 구현 | O3-3 |
| **O4-1** | SQL 테이블을 그래프로 바꾸는 설계서: R2RML 읽기 | `orders`/`services` 테이블 컬럼이 그래프 문장으로 바뀌는 R2RML 구조 해석 | O3-4 |
| **O4-2** | SQLite 테이블 → RDF 자동 변환 파이프라인 | 테이블 행을 결정론적 IRI로 변환하고 공백·특수문자·NULL 안전 처리 | O4-1 |
| **O4-3** | 데이터가 수정·삭제될 때: 낡은 사실 정리와 증분 갱신 | 단순 추가 시 남는 유령 데이터를 named graph 단위 교체로 멱등 복구 | O4-2 |
| **O5-1** | Java 온톨로지 개념을 Python으로 옮기기 (Python 전환 브릿지) | Java로 체화한 `record`·`Set`·Jena·SQLite 패턴을 Python(`dataclass`·`json`·`sqlite3`·`rdflib`)으로 옮기기 | O4-3 |
| **O5-2** | OntoBricks 전체 그림: 4단계 Context Factory | Design(OWL) → Map(R2RML) → Reason/Validate → Serve 4단계 한 번에 조립 | O5-1 |
| **O5-3** | Unity Catalog · SQL Warehouse · Lakebase 역할 나누기 | 메타데이터·연산·그래프/감사 저장소 경계를 로컬 SQLite 어댑터로 모델링 | O5-2 |
| **O5-4** | AI가 초안을 만들고 사람이 승인하는 거버넌스 & GitOps | 스키마 기반 LLM 초안 생성 → 자동 SHACL/diff 검증 → 승인 커밋 루프 구현 | O5-3 |
| **O5-5** | 로컬 에뮬레이션과 Databricks App/DABs 배포·드리프트 복구 | 번들 설정 검증, Git 정본 vs 라이브 저장소 드리프트 감지 및 재동기화 | O5-4 |
| **O6-1** | AI 에이전트가 그래프를 읽는 창구: OntoBricks 스타일 MCP 도구 | 도메인 탐색·영향도 순회·SHACL 점검(`check_entity_shacl_facets`) 도구화 | O5-5 |
| **O6-2** | REST/GraphQL과 MCP가 같은 온톨로지 코어를 공유하기 | FastAPI와 FastMCP 어댑터가 중복 없이 동일한 `SemanticService` 호출 | O6-1 |
| **O6-3** | 일반 문서 검색(Vector RAG) vs 온톨로지 근거 답변 | 다중 홉 질문 비교, 출처(provenance) 인용 강제와 근거 부족 시 기권(abstention) | O6-2 |
| **O6-4** | 프롬프트 인젝션 방어·권한 경계·Golden 평가 게이트 | 쓰기 권한 분리, 인젝션 차단, Golden 질의 회귀 테스트로 운영 게이트 완성 | O6-3 |

---

## O0. 온톨로지 첫 만남 (Java 17)

- **관찰 축**: 익숙한 Java DTO·JSON·SQL 테이블 ↔ 3요소 문장(Triple), 설계도(TBox) vs 실제 데이터(ABox)
- **실습 방식**: 외부 라이브러리 없이 표준 **Java 17**(`record`, `Set`, `Map`, `List`, Stream)으로 처음부터 직접 코딩하며 온톨로지 핵심 감각을 잡는다.
- **핵심 실패**: 관계 이름 오타로 인한 조용한 빈 결과, 설계도와 실제 데이터 혼재

### [O0-1] 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 (Java)

- 이해할 것: 평소 쓰는 주문 DTO/JSON이나 DB 테이블로 관계를 표현할 때, 새 관계가 계속 늘어날 때 생기는 불편함과 모든 관계를 `(주어, 관계, 목적어)` 한 가지 형태(`Triple`)로 통일하는 아이디어를 이해한다.
- 직접 코딩: `Triple` record와 `Set<Triple>`을 직접 작성해 `주문 → 상품 → 결제서비스 → 담당팀` 사실을 표현하고, 1홉 조회와 2홉 연결 조회 메서드를 구현한다.
- 실패 실험과 복구: 관계 이름에 오타를 넣었을 때 컴파일·런타임 예외 없이 빈 결과가 나오는 조용한 실패를 직접 확인하고, 관계 이름 상수(`enum` 또는 `static final`)로 복구한다.
- 완료 기준: "테이블/DTO가 편한 경우"와 "3요소 그래프(Triple)가 편한 경우"를 자신의 Java 코드와 실행 결과로 설명한다.

### [O0-2] 설계도(클래스/테이블) vs 실제 데이터(인스턴스/행) (Java)

- 이해할 것: Java의 `class Order` / DB `CREATE TABLE`(설계도)과 `new Order()` / `INSERT INTO`(실제 데이터)의 구분이 온톨로지에서는 어떻게 그대로 이어지는지 이해한다. (마지막에 용어 이름표로 **TBox = 설계도**, **ABox = 실제 데이터** 딱 2개만 연결한다.)
- 직접 코딩: 설계도 문장(예: `VIP고객`은 `고객`의 하위 개념)과 실제 데이터 문장(예: `김민수`는 `VIP고객`이다)을 분리된 `Set<Triple>`로 작성하고, 두 집합을 합쳐 상위 타입을 이끌어내는 미니 추론 함수를 구현한다.
- 실패 실험과 복구: 설계도 문장과 실제 데이터 문장을 한 통(`Set`)에 섞었을 때 "실제 고객 데이터만 초기화"하려다 설계도까지 같이 날아가는 문제를 직접 재현하고, 두 저장소 분리로 복구한다.
- 완료 기준: 임의의 문장을 보고 "이건 설계도(TBox)다 / 실제 데이터(ABox)다"를 헷갈리지 않고 구분한다.

### O0 단계 결과물

- 표준 Java 17 기반 JSON/DB vs Triple 비교, 2홉 연결 탐색, TBox/ABox 분리 모듈 및 JUnit 5 테스트.

---

## O1. 표준 그래프로 한 걸음씩 (RDF · Turtle · SPARQL)

- **관찰 축**: 일반 문자열 vs 전역 ID(IRI)와 값 타입(Literal), Turtle 포맷, SQL JOIN vs SPARQL
- **실습 방식**: 여기서 처음 Apache Jena(`org.apache.jena:apache-jena-libs` 5.x, JDK 17 호환)를 `java-lab/pom.xml`에 두고 사용하며, 먼저 실행해 눈으로 본 뒤 1~2줄씩 확장한다.
- **핵심 실패**: 같은 이름(`"order-1"`) 충돌, 숫자 `1`과 문자 `"1"` 혼동, 익명 노드 ID 변경, `OPTIONAL` 누락

### [O1-1] 왜 단순 문자열 대신 "전역 ID"와 "값 타입"이 필요할까?

- 이해할 것: 서로 다른 두 시스템의 `"service-1"`이 충돌하지 않도록 웹 주소 형태의 **전역 ID(IRI)**를 쓰는 이유와, 숫자 `1`과 문자열 `"1"`을 구분하기 위해 값에 **데이터 타입(Literal + XSD)**을 붙이는 이유를 이해한다.
- 직접 관찰: Jena `Model`(`ModelFactory.createDefaultModel()`)에 전역 ID(`Resource`, `model.createResource(iri)`)와 타입 있는 값(`Literal`)을 넣고 각 노드의 종류(`isURIResource()`/`isLiteral()`)와 그래프 크기(`model.size()`)를 눈으로 확인한다.
- 예제·실습: 돌아가는 `ShopOps` 그래프에 새 상품/서비스의 가격(`XSDDatatype.XSDinteger` 정수)과 한국어 이름(`model.createLiteral("결제 API", "ko")`)을 1~2줄 추가해 본다.
- 실패 실험과 복구: (1) 정수 리터럴(`model.createTypedLiteral("1", XSDDatatype.XSDinteger)`)과 문자열 리터럴(`model.createLiteral("1")`)이 서로 다른 노드로 중복 저장되는 현상, (2) 서로 다른 네임스페이스/오타 ID로 인해 연결이 끊기는 실패를 재현하고 공통 네임스페이스 상수(`ShopOps.NS` + `model.setNsPrefix`)로 복구한다.
- 완료 기준: 개체(`Resource`)는 주어·목적어 모두 가능하고 값(`Literal`)은 목적어만 가능하다는 경계(Jena API에서 `Literal`은 `addProperty`의 주어가 될 수 없음)를 출력과 JUnit 테스트로 설명한다.

### [O1-2] 같은 그래프를 파일로 저장하기: Turtle과 익명 노드

- 이해할 것: 메모리에 만든 Jena `Model`을 사람이 읽기 쉬운 **Turtle(`.ttl`)**이나 JSON-LD 파일로 저장·불러오기 하는 방법과, 이름 없는 임시 노드인 **익명 노드(Blank Node)**의 성질을 이해한다.
- 직접 관찰: 똑같은 그래프를 `RDFDataMgr.write(..., RDFFormat.TURTLE / NTRIPLES / JSONLD)`로 Turtle(`.ttl`), N-Triples(`.nt`), JSON-LD 세 형식으로 출력해 보고, 포맷이 달라도 그래프 안의 사실 개수는 똑같음을 확인한다.
- 예제·실습: Turtle 문자열을 `RDFParser.fromString(ttl, Lang.TURTLE).parse(model)`로 다시 읽어 원래 그래프와 내용이 같은지(`model.isIsomorphicWith(other)`) 비교한다.
- 실패 실험과 복구: 익명 노드(`model.createResource()`, 이름 없는 `Resource`)로 만든 주소/런북 노드를 파일로 저장했다 다시 읽으면 내부 ID가 바뀌어 외부 참조가 끊기는 현상을 재현하고, 결정론적 전역 ID(`model.createResource(NS + "runbook/payment-api")`)로 복구한다. 임시 파일은 JUnit `@TempDir`에서만 만든다.
- 완료 기준: Turtle 문법의 접두사(`@prefix`), `;`, `.` 표기를 읽을 수 있고 익명 노드 대신 고정 ID를 써야 할 때를 설명한다.

### [O1-3] SQL JOIN과 비교하며 배우는 그래프 질의(SPARQL)

- 이해할 것: SQL의 `SELECT ... JOIN`에 해당하는 그래프 질의 언어 **SPARQL**의 기본 패턴, `LEFT JOIN`에 해당하는 `OPTIONAL`, 그리고 재귀 CTE를 한 글자로 줄여주는 경로 연산자(`+`)를 이해한다.
- 직접 관찰: 같은 질문("주문 파이프라인에 의존하는 모든 서비스와 담당 팀, 그리고 있으면 매뉴얼까지")을 SQL 관점과 SPARQL 결과로 나란히 비교한다.
- 예제·실습: Jena ARQ(`QueryExecution.model(model).query(sparql).select()`)로 1홉 SPARQL 쿼리를 실행한 뒤, `OPTIONAL` 1줄과 `+` 경로 연산자를 붙여 다중 홉 결과를 관찰한다.
- 실패 실험과 복구: 매뉴얼이 없는 서비스가 필수 패턴 때문에 결과에서 통째로 사라지는 실패를 재현하고 `OPTIONAL`로 복구한다.
- 완료 기준: `OPTIONAL`과 `+` 경로 연산자가 다중 홉 탐색에서 누락 없이 동작함을 테스트로 검증한다.

### O1 단계 결과물

- Apache Jena 기반 `ShopOps` 그래프 + Turtle 직렬화 + SPARQL(ARQ) 영향도 질의 모듈과 JUnit 5 테스트 (`O0~O1` 체크포인트 완료).

---

## O2. 설계도와 추론의 규칙 (RDFS · OWL)

- **관찰 축**: Java 단일 상속 vs OWL 다중 분류, `domain`/`range` 타입 추론, CWA vs OWA, 4가지 속성 규칙
- **실습 방식**: Java/SQL 개발자가 가장 자주 헷갈리는 지점을 짧은 비교 예제로 먼저 눈으로 본 뒤 `.ttl` 설계도 작성
- **핵심 실패**: `domain`/`range`를 입력 검증으로 오해, OWA에서 누락 데이터를 오류로 착각, 배타 클래스 충돌

### [O2-1] Java/TS 상속과 다른 "다중 분류" 계층

- 이해할 것: Java 클래스는 단일 상속이 기본이지만, 온톨로지에서는 한 개체가 동시에 여러 클래스(`VIP고객`이면서 `기업고객`, `결제서비스`이면서 `핵심자산`)에 속할 수 있으며 설계도 파일(`shopops_tbox.ttl`)과 데이터 파일(`shopops_abox.ttl`)을 분리 관리한다.
- 직접 관찰: 설계도 파일과 데이터 파일을 따로 읽어 합친 그래프에서 계층 구조와 다중 타입 개체를 확인한다.
- 예제·실습: `Asset → Service / DataPipeline`, `Customer → VipCustomer` 계층을 Turtle 설계도에 추가한다.
- 실패 실험과 복구: 설계도와 데이터를 한 파일에 섞어 데이터만 교체하려다 설계도까지 지워지는 문제를 확인하고 파일 분리 로드로 복구한다.
- 완료 기준: 다중 분류의 장점과 TBox/ABox 파일 분리 이유를 코드로 설명한다.

### [O2-2] 검증이 아니라 추론: `domain`과 `range`의 반전

- 이해할 것: OWL에서 개체 간 관계(`ObjectProperty`)와 값 속성(`DataProperty`)을 구분하고, `rdfs:domain`/`rdfs:range`는 RDB의 `CHECK`/FK처럼 **잘못된 데이터를 막는 문지기가 아니라, 자동으로 새 타입을 붙여주는 추론 규칙**임을 이해한다.
- 직접 관찰: `담당팀` 개체에 실수로 `dependsOn`을 연결했을 때 에러가 나지 않고 그 팀이 `서비스`로 자동 분류되는 결과를 눈으로 본다.
- 예제·실습: `ordered`, `dependsOn`, `ownedBy`, `hasTier` 속성의 `domain`/`range`를 정의하고 과도하게 좁은 `domain`의 부작용을 관찰한다.
- 실패 실험과 복구: 범용 속성(`ownedBy`)의 `domain`을 `Service`로 좁게 선언해 `DataPipeline`이 `Service`로 오분류되는 실패를 재현하고 상위 클래스(`Asset`)로 복구한다.
- 완료 기준: "`domain`/`range`는 검증기가 아니라 추론기"임을 실패 재현 결과로 설명한다.

### [O2-3] 없으면 틀린 것(DB) vs 아직 모르는 것(온톨로지)

- 이해할 것: RDB·Java는 **닫힌 세계 가정(CWA: 기록이 없으면 거짓/누락 오류)**이지만, OWL 온톨로지는 **열린 세계 가정(OWA: 기록이 없으면 아직 모를 뿐, 다른 시스템에 있을 수 있음)**을 따른다는 차이를 이해한다.
- 직접 관찰: "매뉴얼이 안 적힌 서비스"를 DB 관점(CWA, SQL `IS NULL` 스타일 검사)과 온톨로지 관점(OWA, Jena 그래프 조회)이 어떻게 다르게 판정하는지 Java로 나란히 구현해 비교한다. (`examples/o2_3_owa_vs_cwa.py`는 같은 개념의 Python 프리뷰로 참고만 한다.)
- 예제·실습: `ShopOps` 데이터에서 "담당 팀이 아직 안 적힌 서비스"에 대해 CWA 검사와 OWA 해석 결과를 출력해 본다.
- 실패 실험과 복구: "필수 값 누락 차단"을 OWL 설계도만으로 해결하려다 통과해 버리는 실패를 재현하고, 추론(OWL)과 검사(SHACL)의 역할 분리를 정리한다.
- 완료 기준: 어떤 요구사항은 OWL로, 어떤 요구사항은 SHACL로 풀어야 하는지 기준을 말할 수 있다.

### [O2-4] 코드 없이 관계를 넓히는 4가지 OWL 규칙

- 이해할 것: `TransitiveProperty`(A→B→C면 A→C), `InverseOf`(A가 B를 소유 ↔ B는 A 소속), `DisjointWith`(서비스이면서 동시에 팀일 수 없음), `FunctionalProperty`(주문의 고객은 최대 1명)의 의미를 이해한다.
- 직접 관찰: `shopops_tbox.ttl`에 4가지 규칙을 선언한 전후의 공리 목록을 비교한다.
- 예제·실습: 정상 데이터 fixture와 규칙 위반 데이터 fixture(배타 클래스 충돌, 단일값 중복)를 각각 구성한다.
- 실패 실험과 복구: `Service`와 `OwnerTeam`에 동시에 속한 개체로 `DisjointWith` 모순을 만들고 정상 데이터로 복구한다.
- 완료 기준: 4가지 속성 규칙이 코드 중복을 어떻게 줄이고 어떤 논리 충돌을 잡아내는지 설명한다.

### O2 단계 결과물

- `shopops_tbox.ttl` 설계도 + 정상/위반 데이터 fixture + OWA/CWA 비교 테스트.

---

## O3. 자동 추론과 품질 검사 (OWL 2 RL · 규칙 · SHACL)

- **관찰 축**: 내가 넣은 사실(asserted) vs 추론된 사실(inferred), 규칙 발화 근거, SHACL 위반 리포트
- **실습 방식**: Jena 추론기(`ReasonerRegistry`, `InfModel`)와 Jena SHACL(`org.apache.jena.shacl`)을 도입해 실행 결과를 diff와 표 형태로 직접 확인한다. (Python `owlrl`·`pyshacl`은 `O5`에서 같은 개념으로 다시 연결한다.)
- **핵심 실패**: 원본 그래프를 덮어써 추론 내역을 잃어버리는 문제, 추론 전 검증으로 인한 누락, 순환·폭발 사고

### [O3-1] 추론기 돌려보기: 내가 넣은 사실 vs 추론된 사실

- 이해할 것: OntoBricks가 채택한 실용 추론 프로파일 **OWL 2 RL**과 같은 계열인 Jena 규칙 기반 OWL 추론기(`ReasonerRegistry.getOWLMicroReasoner()`)를 실행해, 사람이 직접 넣은 사실(`asserted`)과 컴퓨터가 자동으로 이끌어낸 사실(`inferred`, `InfModel.getDeductionsModel()`)을 분리 관찰한다.
- 직접 관찰: 추론 전후 triple 개수와 `새로 추가된 사실(inferred - asserted)` 목록을 출력한다.
- 예제·실습: `O0`/`O1`에서 직접 큐로 짰던 2홉 `dependsOn` 탐색이 Jena 추론기에서는 코드 없이 자동으로 생겨나는 것을 확인한다.
- 실패 실험과 복구: 추론 결과를 원본 `Model`에 그대로 `add`해 원본과 추론 사실이 뒤섞이는 문제를 재현하고, 원본 보존 + 추론분(deductions) 분리 저장 패턴으로 복구한다.
- 완료 기준: asserted/inferred diff를 테스트로 검증하고 실체화(materialization)의 장단점을 설명한다.

### [O3-2] 프롬프트 대신 결정론적 비즈니스 규칙(SWRL 스타일)

- 이해할 것: *"핵심(Tier-1) 결제 서비스가 의존하는 파이프라인에 SEV-1 장애가 나면 위험 등급을 HighRisk로 판정"* 같은 규칙을 LLM 프롬프트가 아니라 **항상 같은 답이 나오는 결정론적 규칙(OntoBricks의 SWRL/결정 테이블 레이어)**으로 빼는 이유를 이해한다.
- 직접 관찰: 규칙 실행 결과와 함께 "어떤 조건 사실 때문에 이 결론이 났는지" 발화 근거(provenance)를 출력한다.
- 예제·실습: SPARQL `CONSTRUCT` 또는 Jena 규칙 엔진(`GenericRuleReasoner` + `Rule.parseRules`)으로 위험 판정 규칙과 결정 테이블(심각도 × 서비스 등급 → 에스컬레이션 단계)을 구현한다.
- 실패 실험과 복구: 프롬프트 문구 변화에 따라 판정이 흔들리는 비결정적 실패와 비교해, 결정론적 규칙이 100% 재현됨을 테스트로 확인한다.
- 완료 기준: 고정 입력에 대해 동일한 결론과 발화 근거가 항상 반환됨을 검증한다.

### [O3-3] 진짜 데이터 검증기 SHACL

- 이해할 것: RDB의 `NOT NULL`·`CHECK` 제약에 해당하는 W3C 검증 표준 **SHACL**(`sh:NodeShape`, `sh:minCount`, `sh:maxCount`, `sh:datatype`, `sh:class`)로 닫힌 세계 품질 게이트를 만든다.
- 직접 관찰: Jena SHACL(`ShaclValidator.get().validate(shapesGraph, dataGraph)`)이 반환하는 `ValidationReport.conforms()`(통과 여부)와 `getEntries()`의 위반 노드·속성·메시지 리포트를 구조화해 출력한다.
- 예제·실습: `shopops_shapes.ttl`을 작성해 "모든 핵심 서비스는 담당 팀 1개 이상, 등급은 1~3 정수여야 한다"는 품질 규칙을 검증한다.
- 실패 실험과 복구: (1) 추론을 돌리기 전에 SHACL을 검사해 상위 클래스 누락으로 오탐이 나는 경우를 재현하고 "추론 후 검증" 순서로 복구, (2) 위반 데이터를 고쳐 `conforms=True`를 확인한다.
- 완료 기준: SHACL 위반 시 구조화된 오류 리포트로 배포/서빙을 차단함을 테스트로 증명한다.

### [O3-4] 추론이 망가지는 3가지 사고와 안전장치

- 이해할 것: 실무 온톨로지에서 생기는 3대 사고 — ① 순환 의존(`A→B→A`), ② 불필요한 대칭/전이 조합으로 인한 추론 폭발, ③ 배타 클래스 논리 모순 — 을 미리 탐지하고 차단하는 안전장치를 만든다.
- 직접 관찰: 순환 그래프와 모순 그래프에 추론기·검증기를 돌려 triple 증가량과 충돌 탐지 결과를 본다.
- 예제·실습: 최대 추론 triple 상한(budget), 순환 탐지 쿼리, 모순 검사 래퍼를 작성한다.
- 실패 실험과 복구: 의도적으로 순환 의존과 배타 클래스 충돌 데이터를 넣고 안전장치가 조기 차단한 뒤 정상 데이터로 복구한다.
- 완료 기준: 3가지 실패 시나리오 모두 안전장치가 감지·차단함을 테스트로 확인한다.

### O3 단계 결과물

- `shopops_tbox.ttl` + `shopops_shapes.ttl` + 결정론적 추론·규칙·SHACL 게이트 (`O2~O3` 체크포인트 완료).

---

## O4. DB 테이블을 지식 그래프로 (R2RML 매핑)

- **관찰 축**: SQL 테이블 행 → R2RML 매핑 선언 → 결정론적 IRI → RDF 그래프, 증분 교체
- **실습 방식**: 로컬 SQLite 테이블을 Databricks Unity Catalog 테이블의 대역으로 사용해 매핑 전체를 재현한다.
- **핵심 실패**: 특수문자·공백으로 깨진 IRI, NULL 컬럼이 빈 문자로 저장되는 문제, 행 삭제 후 남는 유령(stale) triple

### [O4-1] SQL 테이블을 그래프로 바꾸는 설계서: R2RML 읽기

- 이해할 것: OntoBricks가 테이블과 온톨로지를 연결할 때 임의의 ETL 코드 대신 W3C 표준 **R2RML**(`TriplesMap`, `LogicalTable`, `SubjectMap`, `PredicateObjectMap`)을 쓰는 이유를 이해한다.
- 직접 관찰: SQLite `services`/`orders` 테이블 스키마와 대응하는 R2RML 선언을 나란히 두고 어떤 컬럼이 ID(IRI)와 값(Literal)으로 바뀌는지 추적한다.
- 예제·실습: R2RML 선언(Turtle)을 Jena로 읽어 `TriplesMap` 구조를 출력하고, 새 컬럼(`tier`, `owner_team`) 매핑을 1~2개 추가해 파싱 결과를 확인한다.
- 실패 실험과 복구: 외래 키 컬럼을 IRI가 아닌 단순 문자열 Literal로 매핑해 두 노드가 연결되지 않는 실패를 재현하고 IRI 템플릿 매핑으로 복구한다.
- 완료 기준: R2RML의 핵심 구성요소와 외래 키의 IRI 연결 원리를 설명한다.

### [O4-2] SQLite 테이블 → RDF 자동 변환 파이프라인

- 이해할 것: SQLite 테이블 행을 JDBC(`org.xerial:sqlite-jdbc`)로 읽어 R2RML 선언에 따라 Jena `Model`로 자동 실체화하고, 직후 SHACL 품질 게이트(`O3-3`)를 통과시키는 파이프라인을 구성한다.
- 직접 관찰: 테이블 행 수, 생성된 triple 수, 변환된 IRI 목록, NULL 컬럼 생략 로그를 확인한다.
- 예제·실습: 변환 파이프라인에서 URL 인코딩과 NULL 건너뛰기를 적용해 `ShopOps` 테이블을 그래프로 변환한다.
- 실패 실험과 복구: 공백/슬래시가 든 이름(`billing/v2 api`)이 잘못된 IRI를 만드는 실패와 NULL 값이 빈 문자열 triple을 만드는 실패를 재현·복구한다.
- 완료 기준: SQLite fixture → RDF 변환 → SHACL 검증까지 통합 테스트로 통과한다.

### [O4-3] 데이터가 수정·삭제될 때: 낡은 사실 정리와 증분 갱신

- 이해할 것: 소스 DB에서 행이 바뀌거나 삭제됐을 때, 그래프에 그냥 덧붙이기(append)만 하면 옛날 사실(유령 triple)이 남는 문제를 **Named Graph(출처별 그래프 분리)** 단위 교체로 해결한다.
- 직접 관찰: 장애 행 1건을 삭제한 뒤 단순 append 방식과 named graph 교체 방식의 diff를 비교한다.
- 예제·실습: Jena `Dataset`(`DatasetFactory.createTxnMem()`)에서 `urn:source:services`, `urn:source:orders`, `urn:inferred:shopops`로 그래프를 분리하고 `replaceNamedModel`로 멱등 재빌드를 구현한다.
- 실패 실험과 복구: 해결된 장애가 유령 triple로 남아 계속 위험 경보를 울리는 사고를 재현하고, named graph 원자적 교체로 복구한다.
- 완료 기준: 삽입·수정·삭제 후 몇 번을 재실행해도 항상 동일한 그래프가 나오는 멱등성 테스트를 통과한다.

### O4 단계 결과물

- SQLite → R2RML 선언 기반 증분 실체화 + SHACL 게이트 파이프라인.

---

## O5. Python 전환 & OntoBricks Context Factory (Python)

- **관찰 축**: Java 개념 ↔ Python(`rdflib`·`owlrl`·`pyshacl`·`sqlite3`) 매핑, OntoBricks 4단계(설계 → 매핑 → 추론·검증 → 서빙), Unity Catalog·SQL Warehouse·Lakebase·GitOps 경계, LLM 초안 승인 흐름
- **실습 방식**: Java로 체화한 온톨로지 개념을 Python으로 옮기는 브릿지(`O5-1`)로 시작한 뒤, `examples/o5_1_mini_ontobricks_pipeline.py` 프리뷰를 실제 `rdflib`·`owlrl`·`pyshacl`·SQLite 기반 로컬 미니 OntoBricks로 발전시킨다. ([PYTHON_CHEATSHEET.md](PYTHON_CHEATSHEET.md) 참고)
- **핵심 실패**: `{}` vs `set()` 혼동, SHACL 실패 그래프가 서빙에 새는 사고, LLM 환각 초안의 무검증 반영, Git 정본과 라이브 저장소 드리프트

### [O5-1] Java 온톨로지 개념을 Python으로 옮기기 (Python 전환 브릿지)

- 이해할 것: `O0~O4`에서 Java로 체화한 `record`·`Set`·`Map`·`Stream`·JDBC SQLite·Apache Jena 패턴이 Python의 `@dataclass(frozen=True)`·`set`·comprehension·`json`·`with`·`sqlite3`·`rdflib`으로 어떻게 1:1 대응되는지 익힌다.
- 직접 코딩: Java로 만들었던 `ShopOps` 트리플 조회·추론 diff(`after - before`)·메모리 `sqlite3` 조회와 `rdflib.Graph` 로딩을 Python으로 직접 옮겨 구현한다.
- 실패 실험과 복구: (1) `{}`를 빈 `set`으로 써서 나는 `AttributeError`, (2) `frozen=True` dataclass 속성 수정 시 `FrozenInstanceError`, (3) 깨진 JSON 파싱 시 `json.JSONDecodeError`를 재현하고 복구한다.
- 완료 기준: Java로 익힌 온톨로지 코어 로직을 Python 문법과 `rdflib`로 막힘 없이 옮겨 테스트로 검증한다.

### [O5-2] OntoBricks 전체 그림: 4단계 Context Factory

- 이해할 것: `databrickslabs/ontobricks`의 4단계(**1. Design OWL → 2. Map R2RML → 3. Reason/Validate → 4. Serve GraphQL·MCP**)가 앞에서 배운 `O1~O4` 부품과 1:1로 어떻게 맞물리는지 이해한다.
- 직접 관찰: `examples/o5_1_mini_ontobricks_pipeline.py`와 실제 `rdflib`/`pyshacl` 기반 `ContextFactory` 실행 리포트(원본/추론 triple 수, SHACL 통과 여부)를 관찰한다.
- 예제·실습: `DomainBundle`(TBox + R2RML + Rules + SHACL)을 받아 4단계를 실행하는 `ContextFactory`를 조립한다.
- 실패 실험과 복구: 3단계(SHACL) 실패 시 4단계(서빙)에 깨진 그래프가 노출되는 버그를 재현하고, fail-closed 승격 게이트로 차단한다.
- 완료 기준: OntoBricks 4단계 파이프라인이 로컬에서 end-to-end로 동작하고 실패 시 서빙을 막음을 테스트로 검증한다.

### [O5-3] Unity Catalog · SQL Warehouse · Lakebase 역할 나누기

- 이해할 것: 실제 Databricks에서 OntoBricks가 사용하는 3대 인프라의 책임 경계를 이해한다.
  - **Unity Catalog**: 거버넌스 테이블 메타데이터와 원천 데이터
  - **SQL Warehouse**: R2RML SQL 매핑 쿼리 실행 엔진
  - **Lakebase (Postgres)**: 도메인 레지스트리, 빌드 버전, 감사 로그(audit trail), 고속 트리플 저장소
- 직접 관찰: 세 역할을 `Protocol`로 추상화한 로컬 어댑터에서 빌드 버전 증가와 감사 로그 기록을 확인한다.
- 예제·실습: 로컬 SQLite 기반 어댑터와 빌드 이력/롤백 경계를 구현한다.
- 실패 실험과 복구: 원천 테이블 컬럼명이 바뀌어 빌드가 실패했을 때 기존 활성 서빙 버전이 손상되지 않고 그대로 유지됨을 재현·검증한다.
- 완료 기준: 메타데이터·연산·상태 저장소가 분리되고 빌드 실패 시 서빙 무결성이 보존됨을 테스트로 증명한다.

### [O5-4] AI가 초안을 만들고 사람이 승인하는 거버넌스 & GitOps

- 이해할 것: OntoBricks의 핵심 철학인 **"LLM이 초안을 제안하고, 자동 검증기와 사람이 승인한다(AI-assisted, human-governed)"** 워크플로우와 Git 미러링(OWL/R2RML/SHACL 파일 버전 관리)을 이해한다.
- 직접 관찰: Fake LLM이 테이블 메타데이터에서 만든 정상 초안 vs 환각 초안의 자동 검증 diff와 상태 전이(`DRAFT → VALIDATED → APPROVED → PUBLISHED`)를 관찰한다.
- 예제·실습: `OntologyProposalService`에 자동 dry-run 검증, 인간 승인 게이트, GitOps 파일 스냅샷 내보내기를 구현한다.
- 실패 실험과 복구: LLM이 없는 컬럼(`customer_ssn`)을 R2RML에 끼워 넣은 환각 초안을 자동 검증에서 `REJECTED`로 차단하고, 수정 후 승인되는 흐름을 확인한다.
- 완료 기준: 무검증 LLM 초안이 운영 그래프로 직행할 수 없음을 상태 머신 테스트로 증명한다.

### [O5-5] 로컬 에뮬레이션과 Databricks App/DABs 배포·드리프트 복구

- 이해할 것: OntoBricks가 **Databricks Asset Bundles(DABs)**와 **Databricks App**으로 배포될 때 필요한 구성(앱 매니페스트, 환경 변수/시크릿, Lakebase 연결, MCP 서버 동반 실행)과 라이브 저장소-Git 간 드리프트(어긋남) 복구를 이해한다.
- 직접 관찰: 도메인 번들 체크섬 비교로 Git 파일과 라이브 레지스트리의 일치/불일치를 출력한다.
- 예제·실습: 드리프트 감지 및 Git 정본 기준 재동기화(reconcile) CLI 함수를 구현한다.
- 실패 실험과 복구: 라이브 저장소만 수동 변경돼 Git 정본과 달라진 드리프트를 재현하고, 백업 후 정본 기준으로 복구한다.
- 완료 기준: 배포 설정 검증과 드리프트 복구 테스트를 오프라인으로 통과한다(실제 Databricks 연동은 선택).

### O5 단계 결과물

- 로컬 미니 OntoBricks Context Factory(4단계 엔진 + 3계층 어댑터 + 승인 거버넌스 + 드리프트 복구) (`O4~O5` 체크포인트 완료).

---

## O6. AX 프로그래밍 완성 (MCP · API · AI 에이전트)

- **관찰 축**: MCP 도구 스키마, REST/MCP 단일 코어 공유, 출처 인용과 기권, 보안·Golden 평가 게이트
- **실습 방식**: 외부 유료 LLM 없이 Fake Model + in-process FastMCP Client로 100% 결정론적 검증을 수행한다.
- **핵심 실패**: 단순 텍스트 검색으로 다중 홉 관계 누락, 근거 없는 환각 답변, 프롬프트 인젝션으로 쓰기 도구 호출 시도

### [O6-1] AI 에이전트가 그래프를 읽는 창구: OntoBricks 스타일 MCP 도구

- 이해할 것: OntoBricks 네이티브 MCP 서버처럼 AI 에이전트가 안전하게 지식 그래프를 탐색하는 도구 계약 — 도메인 조회(`list_domains`), 영향도 추적(`trace_impact`), SHACL 점검(`check_entity_shacl_facets` 패턴)을 설계한다.
- 직접 관찰: 평범한 Python 함수를 FastMCP 도구로 등록했을 때 생성되는 JSON Schema와 `structured_content` 응답을 관찰한다.
- 예제·실습: 읽기 전용(`read_only_hint=True`) MCP 도구를 만들고 in-process Client로 호출한다.
- 실패 실험과 복구: 원시 SPARQL 문자열을 에이전트에게 그대로 열어줄 때의 위험을 확인하고, 파라미터화된 안전 도구 + limit/timeout으로 복구한다.
- 완료 기준: 3종 MCP 도구가 결정론적 구조화 응답을 반환함을 통합 테스트로 검증한다.

### [O6-2] REST/GraphQL과 MCP가 같은 온톨로지 코어를 공유하기

- 이해할 것: OntoBricks가 API와 MCP를 동시에 제공하면서도 로직이 어긋나지 않도록 **단일 `SemanticService` 코어** 위에 어댑터만 얇게 올리는 구조를 이해한다.
- 직접 관찰: 같은 영향도 질의를 HTTP API와 FastMCP 도구로 호출해 두 응답이 정확히 같은 데이터와 출처를 반환함을 비교한다.
- 예제·실습: FastAPI 어댑터와 FastMCP 어댑터가 동일한 `SemanticService`를 주입받도록 연결한다.
- 실패 실험과 복구: 두 어댑터에 필터 로직을 따로 작성해 답이 달라지는 드리프트를 재현하고 코어 단일화로 복구한다.
- 완료 기준: HTTP와 MCP가 동일한 결과를 반환함을 통합 테스트로 검증한다.

### [O6-3] 일반 문서 검색(Vector RAG) vs 온톨로지 근거 답변

- 이해할 것: 문서 조각 유사도 기반 **Vector RAG**가 다중 홉 관계나 최신 상태 집계에서 약한 이유를 비교하고, AI 에이전트가 검색된 **triple 출처(provenance)를 반드시 인용**하며 근거가 없으면 **기권(abstention)**하도록 만든다.
- 직접 관찰: 다중 홉 질문에 대한 키워드/텍스트 검색 결과와 온톨로지 추론 근거 결과를 나란히 비교한다.
- 예제·실습: MCP 도구로 근거를 모은 뒤 Fake Model로 `GroundedAnswer(answer, evidence_iris, abstained)`를 검증하는 에이전트 루프를 구현한다.
- 실패 실험과 복구: 그래프에 없는 서비스에 대해 모델이 답변을 지어내는 환각을 인용 검증기(`evidence_iris ⊆ retrieved_iris`)로 차단하고 `abstained=True`로 안전하게 기권하도록 복구한다.
- 완료 기준: 근거 인용 검증, 환각 차단, 기권 경로를 오프라인 테스트로 통과한다.

### [O6-4] 프롬프트 인젝션 방어·권한 경계·Golden 평가 게이트

- 이해할 것: AX 프로덕션 배포 전 필수 3대 게이트 — ① Golden 질의셋 회귀 평가(정확도·인용 일치·기권 정확도), ② 프롬프트 인젝션 및 쓰기 권한 분리(`ContextVar` role + 인간 승인), ③ 스키마 변경 시 자동 회귀 테스트 — 를 완성한다.
- 직접 관찰: 정상 다중 홉, 미등록 개체 기권, 인젝션 시도가 포함된 Golden 평가 리포트를 출력한다.
- 예제·실습: Golden evaluation runner와 권한/인젝션 방어 테스트를 통합한다.
- 실패 실험과 복구: (1) TBox 공리 1개를 실수로 지웠을 때 Golden 평가가 즉시 실패를 잡아내는 시나리오, (2) 장애 설명 문구에 숨겨진 프롬프트 인젝션이 쓰기 도구를 호출하려 할 때 차단되는 시나리오를 검증한다.
- 완료 기준: Golden 평가 + SHACL + 보안 경계 + `./scripts/check.sh`(또는 `check.ps1`) 전체 통과.

### O6 단계 결과물

- `ShopOps Context Lab` 최종 통합(SQLite → R2RML → OWL 2 RL/규칙 → SHACL → FastMCP/API → 근거 인용 에이전트 + Golden 평가 게이트).

---

## 전체 완료 조건

- JSON·RDB 테이블·Java/TS 클래스와 RDF/OWL/SHACL의 차이를 코드와 출력으로 설명한다.
- `shopops_tbox.ttl`, R2RML 매핑, OWL 2 RL/규칙 추론, `shopops_shapes.ttl` SHACL 검증을 작성하고 대표 실패를 복구할 수 있다.
- OntoBricks의 4단계 Context Factory와 Unity Catalog·SQL Warehouse·Lakebase·GitOps·인간 승인 거버넌스를 로컬 에뮬레이션으로 설명·검증한다.
- 동일 시맨틱 코어를 FastMCP와 API로 노출하고, 외부 유료 LLM 없이도 근거 인용·기권·보안·Golden 평가를 결정론적으로 테스트한다.
