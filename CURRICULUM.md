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

- **아는 것 → 모르는 것**: 모든 단원은 JSON/DB/Java·TS 비교에서 시작하고, 새 용어는 한 턴에 최대 1~2개만 도입한다.
- **미세 스텝 & 새 API·문법 1스텝 제한**: 새 라이브러리나 문법(Apache Jena, Turtle, SPARQL, OWL, SHACL, R2RML, `rdflib`, FastMCP 등)을 처음 도입할 때 한 턴에 새 클래스·메서드·문법 요소를 최대 2~3개만 다룬다. 모든 소단원은 `스텝 분해`(3~4개 미세 스텝)대로 1스텝씩 작성·실행하며 진행한다.
- **백문이 불여일타 (Java-first → Python 전환)**: 핵심 온톨로지(`O0`~`O4`, 25소단원)는 **Java 25 LTS (`java-lab/`, Maven + Apache Jena)**로 1단원부터 처음부터 직접 코딩하며 개념을 100% 체화한다. Java 구간이 끝난 뒤 `O5-1`(표준 Python 문법 브릿지)과 `O5-2`(Jena→Python 온톨로지 라이브러리 전환)를 거쳐 OntoBricks와 MCP 에이전트(`O5`~`O6`, 10소단원)를 완성한다.
- **실패와 복구 필수**: 모든 소단원은 대표 실패 1가지를 직접 재현해 눈으로 확인하고 안전하게 복구한다.
- **통일된 친숙 도메인 (`ShopOps`)**: 고객(`Customer`), 주문(`Order`), 상품(`Product`), 결제 서비스(`Service`), 주문 집계 파이프라인(`DataPipeline`), 담당 팀(`Team`).
- **전체 범위**: 7단계(`O0`~`O6`), **35소단원** (Java 온톨로지 핵심 25소단원 + Python 전환·OntoBricks·AX 에이전트 10소단원).
- **SPARQL 보강 (`O1-7`~`O1-10`)**: `O1-5`~`O1-6`에서 SPARQL을 기능 위주로 짧게 지나가 이후 단원(`O3-2` `CONSTRUCT`, `O3-5` `ASK`·경로, `O6` MCP 질의 도구) 이해에 구멍이 생겨, 문법을 체계적으로 다시 익히는 4소단원을 추가했다. 번호는 주제에 맞춰 `O1`에 두지만, **진행은 `O2-2` 다음·`O2-3` 앞**에서 한다(`선행` 열 기준).

## 로드맵 체크포인트

- **O0~O1**: 기초 워밍업 & 표준 그래프(RDF · 전역 ID · Literal · Turtle · Blank Node · SPARQL)
- **O2~O3**: 설계도·추론·품질 검사(OWL · OWA/CWA · OWL 2 RL · 규칙 · SHACL)
- **O4~O5**: DB 매핑(R2RML) & Python 전환 브릿지 · OntoBricks Context Factory 로컬 에뮬레이션·Databricks 배포 구조
- **O6**: AX 에이전트 · FastMCP · API 서빙 및 평가·보안 게이트

## 단계 지도

| 단계 | 주제 | 단원 수 | 핵심 결과물 |
| :--- | :--- | ---: | :--- |
| **O0** | 온톨로지 첫 만남 (Java 25 LTS) | 2 | JSON·SQLite와 3요소 트리플 비교, 설계도(TBox)-데이터(ABox) 분리 |
| **O1** | 표준 그래프로 한 걸음씩 (RDF · Turtle · SPARQL, Java/Jena) | 10 | Jena 첫 걸음(IRI), Literal·XSD 타입, Turtle 왕복, Blank Node 함정, SPARQL 기본·`OPTIONAL`·`+` 경로, SPARQL 체계 보강(패턴 매칭·FILTER·집계·부정·경로·ASK/CONSTRUCT) |
| **O2** | 설계도와 추론의 규칙 (RDFS · OWL, Java/Jena) | 5 | `shopops_tbox.ttl` 설계 및 다중 분류·`domain`/`range`·OWA/CWA·관계 확장/충돌 규칙 |
| **O3** | 자동 추론과 품질 검사 (OWL 추론 · 규칙 · SHACL, Java/Jena) | 5 | OWL 추론 diff, 결정론적 비즈니스 규칙, SHACL 기본·추론 결합 순서, 안전장치 |
| **O4** | DB 테이블을 지식 그래프로 (R2RML 매핑, Java/JDBC) | 3 | SQLite 이커머스/운영 테이블 → R2RML 실체화·증분 갱신 파이프라인 |
| **O5** | Python 전환 & OntoBricks Context Factory (Python) | 6 | 표준 Python 브릿지, Jena→`rdflib`·`owlrl`·`pyshacl` 매핑, 로컬 미니 OntoBricks 4단계, 승인 거버넌스, DABs 구조 |
| **O6** | AX 프로그래밍 완성 (MCP · API · AI 에이전트, Python) | 4 | FastMCP + API 단일 코어 서빙, 근거 인용·기권 에이전트, Golden 평가 게이트 |

## 소단원 지도

| ID | 소단원 | 목표 | 선행 |
| :--- | :--- | :--- | :--- |
| **O0-1** | 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 (Java) | 익숙한 주문 JSON과 SQL 테이블을 Java `Triple` 3요소 문장(주어-관계-목적어)으로 바꿔 비교 | - |
| **O0-2** | 설계도(클래스/테이블) vs 실제 데이터(인스턴스/행) (Java) | Java 클래스·DB 스키마와 데이터 행의 분리를 온톨로지(TBox/ABox)로 연결 | O0-1 |
| **O1-1** | Apache Jena 첫 걸음과 전역 ID(IRI) | `O0`의 `Set<Triple>`을 Jena `Model`·`Resource`·`Property`로 옮기고 네임스페이스 오타 연결 끊김 복구 | O0-2 |
| **O1-2** | 개체(`Resource`)와 값(`Literal` · 데이터 타입) 구분하기 | XSD 정수·언어 태그 `Literal`을 붙이고, 숫자 `1` vs 문자 `"1"` 중복과 주어 불가 경계 확인 | O1-1 |
| **O1-3** | 그래프를 텍스트로 읽고 쓰기 (Turtle 직렬화 & 왕복 파싱) | Turtle 문법(`@prefix`, `;`, `.`)을 읽고 쓰며 `RDFDataMgr`·`RDFParser`·`isIsomorphicWith` 왕복 검증 | O1-2 |
| **O1-4** | 이름 없는 임시 노드(Blank Node)의 함정과 고정 ID | 익명 노드 저장·재로드 시 내부 ID 변경으로 참조가 끊기는 현상을 체험하고 결정론적 IRI로 복구 | O1-3 |
| **O1-5** | SQL `SELECT/JOIN`과 비교하는 첫 그래프 질의(SPARQL 기본) | Jena ARQ `QueryExecution`으로 `PREFIX`·`SELECT`·1~2홉 기본 패턴 조회와 변수 오타 실패 확인 | O1-4 |
| **O1-6** | 누락을 막는 `OPTIONAL`과 다중 홉 경로(`+`) | `LEFT JOIN`에 해당하는 `OPTIONAL`과 재귀 CTE를 대체하는 경로 연산자 `+`로 다중 홉 탐색 | O1-5 |
| **O1-7** | SPARQL은 어떻게 답을 찾나: 트리플 패턴 매칭과 결과 표 | `?변수` 빈칸이 있는 패턴에 값이 채워져 결과 행이 되는 원리, 변수 위치 자유, 축약 문법, `DISTINCT`·`ORDER BY`·`LIMIT` | O2-2 |
| **O1-8** | 조건 걸기: `FILTER`와 값의 타입, `BIND` | SQL `WHERE` 조건에 해당하는 `FILTER`(숫자·날짜·문자열·언어)와 계산 열 `BIND`, 타입 불일치로 조용히 빠지는 행 | O1-7 |
| **O1-9** | 묶고, 합치고, 없는 것 찾기: 집계 · `UNION` · 부정 | `GROUP BY`·`COUNT`·`HAVING`, `UNION`·`VALUES`, `FILTER NOT EXISTS`·`MINUS`로 "없는 것" 찾기 | O1-8 |
| **O1-10** | 경로 연산자 · `ASK`/`CONSTRUCT` · 추론 그래프 질의 | `/`·`^`·`*`·`\|` 경로, 참/거짓 `ASK`와 새 그래프 `CONSTRUCT`, 원본 vs 추론 모델 질의 차이, 안전한 쿼리 조립 | O1-9 |
| **O2-1** | Java/TS 상속과 다른 "다중 분류" 계층 | 한 개체가 동시에 `VIP고객`이자 `기업고객`이 되는 계층을 TBox/ABox `.ttl` 파일로 분리 | O1-6 |
| **O2-2** | 검증이 아니라 추론: `domain`과 `range`의 반전 | DB 제약조건처럼 보이지만 실제로는 타입을 자동 추론하는 `domain`/`range`를 `RDFSModel`로 재현 | O2-1 |
| **O2-3** | 없으면 틀린 것(DB/CWA) vs 아직 모르는 것(온톨로지/OWA) | 닫힌 세계(CWA)와 열린 세계(OWA) 차이를 담당 팀 미기재 서비스 예제로 비교 | O1-10 |
| **O2-4** | 관계를 자동으로 늘려주는 OWL 규칙 (`Transitive` · `Inverse`) | 전이(`TransitiveProperty`)와 역관계(`inverseOf`)로 코드 없이 다중 홉·역방향 관계 확장 | O2-3 |
| **O2-5** | 논리 충돌을 선언하는 OWL 규칙 (`Disjoint` · `Functional`) | 배타 클래스(`disjointWith`)와 단일값(`FunctionalProperty`)으로 논리 모순 재현·복구 | O2-4 |
| **O3-1** | 추론기 돌려보기: 내가 넣은 사실 vs 추론된 사실 | Jena OWL 추론기로 자동 추론된 새 사실(diff)을 눈으로 확인하고 원본과 분리 저장 | O2-5 |
| **O3-2** | 프롬프트 대신 결정론적 비즈니스 규칙 (`SPARQL CONSTRUCT` · 결정 테이블) | VIP 주문 위험 판정·팀 알림 규칙을 프롬프트 대신 재현 가능한 규칙과 발화 근거로 분리 | O3-1 |
| **O3-3** | SHACL 첫 걸음: 필수 값(`minCount`)과 타입 검사하기 | `sh:NodeShape`·`sh:minCount`·`sh:datatype`으로 닫힌 세계 품질 규칙을 작성하고 리포트 해석 | O3-2 |
| **O3-4** | 추론과 SHACL의 결합 순서 & 값 범위 제약 | `sh:class`·값 범위 제약 추가 및 "추론 전 검증 오탐"을 "추론 → 검증" 순서로 복구 | O3-3 |
| **O3-5** | 추론이 망가지는 3가지 사고와 안전장치 | 순환 의존·추론 폭발·배타 모순을 재현하고 예산·순환·모순 차단기 구현 | O3-4 |
| **O4-1** | SQL 테이블을 그래프로 바꾸는 설계서: R2RML 읽기 | `orders`/`services` 테이블 컬럼이 그래프 문장으로 바뀌는 R2RML 구조 해석 및 외래 키 IRI 연결 | O3-5 |
| **O4-2** | SQLite 테이블 → RDF 자동 변환 파이프라인 | JDBC SQLite 행을 결정론적 IRI로 변환하고 공백·특수문자·NULL 안전 처리 후 SHACL 통과 | O4-1 |
| **O4-3** | 데이터가 수정·삭제될 때: 낡은 사실 정리와 증분 갱신 | 단순 추가 시 남는 유령 데이터를 Jena `Dataset` named graph 단위 교체로 멱등 복구 | O4-2 |
| **O5-1** | Java 온톨로지 코어를 표준 Python으로 옮기기 (문법 브릿지) | Java로 체화한 `record`·`Set`·`Map`·JDBC 패턴을 표준 Python(`dataclass`·`set`·`json`·`sqlite3`)으로 전환 | O4-3 |
| **O5-2** | Apache Jena 개념을 Python `rdflib`·`owlrl`·`pyshacl`로 연결하기 | 이미 아는 Jena `Model`·`InfModel`·`ShaclValidator`를 Python 온톨로지 3종 라이브러리에 1:1 매핑 | O5-1 |
| **O5-3** | OntoBricks 전체 그림: 4단계 Context Factory | Design(OWL) → Map(R2RML) → Reason/Validate → Serve 4단계 한 번에 조립 및 fail-closed 차단 | O5-2 |
| **O5-4** | Unity Catalog · SQL Warehouse · Lakebase 역할 나누기 | 메타데이터·연산·그래프/감사 저장소 경계를 로컬 SQLite 어댑터와 빌드 롤백으로 모델링 | O5-3 |
| **O5-5** | AI가 초안을 만들고 사람이 승인하는 거버넌스 & GitOps | 스키마 기반 LLM 초안 생성 → 자동 SHACL/diff 검증 → 승인 커밋 루프 구현 | O5-4 |
| **O5-6** | 로컬 에뮬레이션과 Databricks App/DABs 배포·드리프트 복구 | 번들 설정 검증, Git 정본 vs 라이브 저장소 드리프트 감지 및 재동기화 | O5-5 |
| **O6-1** | AI 에이전트가 그래프를 읽는 창구: OntoBricks 스타일 MCP 도구 | 도메인 탐색·영향도 순회·SHACL 점검(`check_entity_shacl_facets`) 도구화 | O5-6 |
| **O6-2** | REST/GraphQL과 MCP가 같은 온톨로지 코어를 공유하기 | FastAPI와 FastMCP 어댑터가 중복 없이 동일한 `SemanticService` 호출 | O6-1 |
| **O6-3** | 일반 문서 검색(Vector RAG) vs 온톨로지 근거 답변 | 다중 홉 질문 비교, 출처(provenance) 인용 강제와 근거 부족 시 기권(abstention) | O6-2 |
| **O6-4** | 프롬프트 인젝션 방어·권한 경계·Golden 평가 게이트 | 쓰기 권한 분리, 인젝션 차단, Golden 질의 회귀 테스트로 운영 게이트 완성 | O6-3 |

---

## O0. 온톨로지 첫 만남 (Java 25 LTS)

- **관찰 축**: 익숙한 Java DTO·JSON·SQL 테이블 ↔ 3요소 문장(Triple), 설계도(TBox) vs 실제 데이터(ABox)
- **실습 방식**: 외부 라이브러리 없이 표준 **Java 25 LTS**(`record`, `Set`, `Map`, `List`, Stream)으로 처음부터 직접 코딩하며 온톨로지 핵심 감각을 잡는다.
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

- 표준 Java 25 LTS 기반 JSON/DB vs Triple 비교, 2홉 연결 탐색, TBox/ABox 분리 모듈 및 JUnit 5 테스트.

---

## O1. 표준 그래프로 한 걸음씩 (RDF · Turtle · SPARQL)

- **관찰 축**: 일반 문자열 vs 전역 ID(IRI) → 값 타입(Literal) → Turtle 파일 저장 → Blank Node 함정 → SPARQL 기본 질의 → `OPTIONAL`과 `+` 경로
- **실습 방식**: 여기서 처음 Apache Jena(`org.apache.jena:apache-jena-libs` 6.4.0, JDK 25 호환)를 도입한다. 새 API와 문법이 몰리지 않도록 **소단원당 개념 1개, 스텝당 새 API 2~3개 이내**로 쪼개 직접 코딩한다.
- **핵심 실패**: 네임스페이스 오타 연결 끊김, 숫자 `1` vs 문자 `"1"` 중복, Turtle 문법 오류, 익명 노드 ID 변경, SPARQL 변수 오타, `OPTIONAL` 누락

### [O1-1] Apache Jena 첫 걸음과 전역 ID(IRI)

- 이해할 것: 서로 다른 시스템의 `"service-1"`이 충돌하지 않도록 Java 패키지명처럼 웹 주소 모양의 **전역 ID(IRI)**를 쓰는 이유와, `O0`의 `Set<Triple>`이 Jena의 `Model`·`Resource`·`Property`로 1:1 대응됨을 이해한다. (**`Literal`과 데이터 타입은 `O1-2`로 미루고 여기서는 개체 간 연결만 다룬다.**)
- 스텝 분해:
  1. `ModelFactory.createDefaultModel()` + `createResource` + `createProperty` + `addProperty`로 개체 간 문장 2개만 넣고 `model.size()`·`listStatements()` 출력하기
  2. 같은 문장을 다시 넣어도 중복되지 않음(집합 성질)과, `model.listStatements(주어, 관계, null)`로 특정 개체의 1홉 관계 조회하기
  3. 실패·복구: 두 문장에서 네임스페이스 문자열에 오타를 내어 `order/101 → payment-api → payment-team` 연결이 끊기는 실패를 재현하고, 공통 네임스페이스 상수(`NS`) + `model.setNsPrefix`로 복구 + JUnit 테스트
- 완료 기준: 문자열 ID와 전역 ID(IRI)의 차이, `Model`/`Resource`/`Property`가 `O0`의 `Set<Triple>`과 어떻게 대응되는지 코드와 테스트로 설명한다.

### [O1-2] 개체(`Resource`)와 값(`Literal` · 데이터 타입) 구분하기

- 이해할 것: 개체 ID(`Resource`)와 숫자·문자 같은 순수 값(`Literal`)의 차이, 그리고 값에 표준 타입(**XSD**, XML Schema Datatypes)이나 언어 태그(`"ko"`)를 붙이는 이유를 이해한다.
- 스텝 분해:
  1. 기존 `O1-1` 그래프에 한국어 이름(`model.createLiteral("결제 API", "ko")`)과 정수 가격(`model.createTypedLiteral("50000", XSDDatatype.XSDinteger)`)을 붙이고 출력하기
  2. `stmt.getObject()`(`RDFNode`)에서 `isURIResource()` vs `isLiteral()`로 개체와 값을 코드로 구분하기
  3. 실패·복구: 정수 리터럴(`XSDDatatype.XSDinteger` `"1"`)과 문자열 리터럴(`"1"`)이 서로 다른 노드로 중복 저장되는 현상을 확인하고 타입 상수로 통일 + `Literal`은 `addProperty`의 주어가 될 수 없음을 JUnit 테스트로 검증
- 완료 기준: 개체(`Resource`)는 주어·목적어 모두 가능하고 값(`Literal`)은 목적어만 가능하다는 경계를 출력과 JUnit 테스트로 설명한다.

### [O1-3] 그래프를 텍스트로 읽고 쓰기 (Turtle 직렬화 & 왕복 파싱)

- 이해할 것: 메모리에 만든 Jena `Model`을 사람이 JSON처럼 읽기 쉬운 **Turtle(`.ttl`)**이나 N-Triples(`.nt`) 텍스트로 저장·복원하는 방법과, 포맷이 달라도 그래프 안의 사실 집합은 동일함을 이해한다.
- 스텝 분해:
  1. `RDFDataMgr.write(System.out, model, RDFFormat.TURTLE)`과 `RDFFormat.NTRIPLES`로 같은 그래프를 두 포맷으로 출력해 `@prefix`, `;`, `.` 표기를 눈으로 비교하기
  2. Turtle 문자열을 `RDFParser.fromString(ttl, Lang.TURTLE).parse(reloaded)`로 다시 읽고 `model.isIsomorphicWith(reloaded)`로 동등성 확인하기
  3. 실패·복구: Turtle에서 `@prefix` 누락이나 마침표(`.`) 빠뜨림으로 파싱 예외(`RiotException`)를 직접 재현하고 복구 + JUnit 테스트
- 완료 기준: Turtle 문법의 `@prefix`, `;`, `.`를 읽고 쓸 수 있으며, 직렬화→역직렬화 왕복 동등성을 테스트로 검증한다.

### [O1-4] 이름 없는 임시 노드(Blank Node)의 함정과 고정 ID

- 이해할 것: 전역 ID 없이 만드는 임시 노드인 **익명 노드(Blank Node)**의 성질과, 파일 저장·재로드 시 외부 참조가 깨지는 이유를 이해한다.
- 스텝 분해:
  1. `model.createResource()`(인자 없음)로 주소/런북 익명 노드를 만들고 `isAnon()`으로 익명 노드 여부 확인하기
  2. 실패 재현: 익명 노드가 포함된 그래프를 임시 파일(JUnit `@TempDir`)에 저장했다가 다시 읽어, 내부 ID(`getId()`)가 달라져 외부 참조가 끊기는 현상 관찰하기
  3. 복구: 결정론적 전역 ID(`model.createResource(NS + "runbook/payment-api")`)로 바꿔 저장·재로드 후에도 같은 ID로 조회됨을 JUnit 테스트로 검증하기
- 완료 기준: 익명 노드를 써도 괜찮은 경우와 반드시 결정론적 전역 ID(IRI)를 써야 하는 경우를 구분해 설명한다.

### [O1-5] SQL `SELECT/JOIN`과 비교하는 첫 그래프 질의(SPARQL 기본)

- 이해할 것: SQL의 `SELECT ... FROM ... JOIN`에 해당하는 그래프 질의 언어 **SPARQL**의 기본 구조(`PREFIX`, `SELECT`, `WHERE`, `?변수`)와 Jena ARQ(`QueryExecution`) 실행 방법을 이해한다.
- 스텝 분해:
  1. 1홉 조회: `QueryExecution.model(model).query(sparql).select()`로 모든 서비스와 담당 팀을 조회하는 가장 짧은 `SELECT ?service ?team WHERE { ... }` 실행하기
  2. 2홉 JOIN 조회: 주문 → 결제 서비스 → 담당 팀을 2줄 패턴으로 이어 SQL `JOIN`과 나란히 비교하기
  3. 실패·복구: `WHERE` 절에서 `?servce`처럼 변수명을 오타 내어 예외 없이 조용히 빈 결과가 나오는 실패를 재현하고, 상수/테스트 단언으로 복구하기
- 완료 기준: SQL 2-테이블 `JOIN`과 2홉 SPARQL 패턴의 대응 관계를 코드와 JUnit 테스트로 설명한다.

### [O1-6] 누락을 막는 `OPTIONAL`과 다중 홉 경로(`+`)

- 이해할 것: SQL `LEFT JOIN`에 해당하는 `OPTIONAL`과, 재귀 CTE(`WITH RECURSIVE`)를 한 글자로 줄여주는 경로 연산자 `+`를 이해한다.
- 스텝 분해:
  1. 실패 먼저 재현: 매뉴얼(`hasRunbook`)이 없는 서비스를 포함한 그래프에서 필수 패턴으로 조회해 해당 서비스가 통째로 누락되는 현상 확인하기
  2. `OPTIONAL { ?service shop:hasRunbook ?runbook }` 1줄을 붙여 누락 없이 조회(`soln.get("runbook")` null 안전 처리)하기
  3. 3홉 이상 의존 체인(`주문 → 결제API → 정산API → 주문파이프라인`)에 경로 연산자 `shop:dependsOn+`를 적용해 한 줄로 모든 간접 의존 대상을 조회하고 JUnit 테스트로 검증하기
- 완료 기준: `OPTIONAL`과 `+` 경로 연산자가 다중 홉 탐색에서 누락 없이 동작함을 테스트로 증명한다.

### SPARQL 보강 (`O1-7`~`O1-10`) 공통 사항

- **진행 위치**: `O2-2` 완료 후, `O2-3` 전에 진행한다. `O2-3`의 "없는 것 찾기"(CWA), `O3-2`의 `CONSTRUCT` 규칙, `O3-5`의 `ASK`·경로 순환 탐지, `O6`의 MCP 질의 도구가 모두 이 4소단원을 바탕으로 한다.
- **실습 데이터**: 문법이 학습 대상이므로, `O1-7` 시작 시 AI가 공용 fixture `java-lab/src/main/resources/ontology/shopops_sparql.ttl`을 준비한다. 고객(VIP·기업 다중 분류 포함), 주문(정수 금액·`xsd:date` 주문일·상태), 상품, 서비스(등급), 담당 팀, 런북(일부 서비스는 없음), `dependsOn` 3홉 체인, 한/영 이름(언어 태그)을 담는다. IRI는 `shop:order101`처럼 `#` 뒤 짧은 이름을 써서 접두어 표기가 그대로 되게 한다. 일부러 넣은 함정 데이터(문자열로 들어간 금액 1건 등)는 해당 스텝에서 밝힌다.
- **쿼리 작성은 학습자, 배관은 헬퍼**: `.ttl` 로드·SPARQL 실행·결과 표 출력은 O1-3·O1-5에서 이미 직접 써 본 API이므로, AI가 `O1-7` 준비 때 공용 헬퍼(`support/`)로 만들어 둔다. 학습자는 헬퍼를 호출하며 **SPARQL 쿼리 작성과 결과 해석**에 집중한다. 단, 처음 나오는 Jena API(`O1-10`의 `ASK`·`CONSTRUCT` 실행, `ParameterizedSparqlString`)는 학습자가 직접 쓴다.
- **누적 정리**: 각 소단원을 마치면 `SPARQL_CHEATSHEET.md`에 익힌 문법을 SQL 대응과 학습자의 실제 쿼리로 추가한다.

### [O1-7] SPARQL은 어떻게 답을 찾나: 트리플 패턴 매칭과 결과 표

- 이해할 것: `WHERE { }` 안의 한 줄은 **빈칸(`?변수`)이 뚫린 문장 틀**이고, 엔진은 그래프에서 틀에 맞는 문장을 모두 찾아 빈칸에 값을 채운 **행(바인딩)**을 만든다. 줄이 여러 개면 **같은 이름의 변수가 같은 값인 행만** 남는다(O1-5에서 본 `JOIN`의 정체). SQL은 컬럼 이름이 고정이지만, SPARQL은 주어·관계·목적어 **어느 자리든** 변수가 될 수 있다. 접두어 이름(`shop:order101`)의 규칙과, O1-6에서 겪은 `/`가 든 IRI는 왜 `<...>`로 써야 했는지도 여기서 정리한다.
- 스텝 분해:
  1. 헬퍼로 fixture를 로드하고 `SELECT * WHERE { ?s ?p ?o } LIMIT 10` 결과를 표로 보며, 각 행이 그래프의 어떤 문장 하나에 대응하는지 확인하기 (SQL `SELECT * ... LIMIT 10`과 비교)
  2. 변수 자리 바꾸기: 주어 고정(`shop:order101 ?p ?o` = 한 개체를 JSON처럼 펼치기), 관계 고정, 목적어 고정(`?s ?p shop:paymentTeam` = 역방향 조회)으로 같은 데이터에 세 가지 질문 던지기
  3. 패턴을 한 줄씩 늘리며 행 수가 어떻게 줄어드는지 관찰하고, Turtle에서 익힌 `;`·`,`·`a` 축약을 쿼리에 적용하기
  4. 결과 다듬기와 실패·복구: `DISTINCT`·`ORDER BY`·`LIMIT`/`OFFSET` 적용. 다중 분류 고객 때문에 같은 고객이 여러 행으로 중복되는 현상을 재현하고 `DISTINCT`로 복구 + JUnit 테스트
- 완료 기준: 쿼리 하나를 보고 "어떤 문장들이 매칭되어 결과 몇 행이 나올지"를 데이터와 함께 설명한다.

### [O1-8] 조건 걸기: `FILTER`와 값의 타입, `BIND`

- 이해할 것: SQL `WHERE amount >= 50000`에 해당하는 **`FILTER`**는 패턴 매칭으로 만들어진 행을 **나중에 걸러내는** 단계다(패턴 = 모양 맞추기, FILTER = 값 검사). 값 비교는 O1-2에서 본 Literal 타입(`xsd:integer`, `xsd:date`, 언어 태그)에 따라 결과가 달라진다. **`BIND`**는 SQL `SELECT amount * 1.1 AS total`처럼 계산한 값을 새 변수로 만든다.
- 스텝 분해:
  1. 숫자·날짜 비교: `FILTER(?amount >= 50000)`, `FILTER(?date >= "2026-12-01"^^xsd:date)`와 `&&`·`||` 조합
  2. 문자열·언어: `lang(?name) = "ko"`로 한국어 이름만 고르기, `CONTAINS`, IRI를 문자열로 바꾸는 `STR()`
  3. `BIND`와 `IF`로 계산 열 만들기 (예: 금액 구간 `"고액"`/`"일반"` 라벨)
  4. 실패·복구: 금액이 문자열 `"50000"`으로 들어간 주문이 숫자 `FILTER`에서 오류 없이 조용히 빠지는 현상을 재현하고, 타입 확인(`datatype()`)과 변환(`xsd:integer(?x)`) 또는 데이터 타입 통일로 복구 + JUnit 테스트
- 완료 기준: 패턴과 `FILTER`의 역할 차이, 타입 때문에 행이 사라지는 이유를 실행 결과로 설명한다.

### [O1-9] 묶고, 합치고, 없는 것 찾기: 집계 · `UNION` · 부정

- 이해할 것: `GROUP BY`·`COUNT`·`SUM`·`HAVING`은 SQL과 거의 같지만, **그룹에 없는 변수를 `SELECT`하면 파싱 오류가 나는** 등 차이가 있다. `UNION`은 SQL `UNION`, `VALUES`는 `IN (...)`처럼 대상 목록을 직접 넣는다. "없는 것 찾기"는 SQL `NOT EXISTS`/`LEFT JOIN ... IS NULL`처럼 SPARQL에도 세 가지 방법(`FILTER NOT EXISTS`, `MINUS`, `OPTIONAL` + `!BOUND`)이 있으며, 이는 바로 다음 `O2-3`(닫힌 세계 vs 열린 세계)의 출발점이다.
- 스텝 분해:
  1. 팀별 서비스 수, 고객별 주문 합계를 `GROUP BY`·`COUNT`·`SUM`으로 구하고 `HAVING`으로 거르기
  2. `UNION`으로 "서비스 또는 파이프라인" 자산 목록 합치기, `VALUES`로 특정 고객만 조회하기
  3. 런북이 없는 서비스를 `FILTER NOT EXISTS`·`MINUS`·`OPTIONAL`+`!BOUND` 세 가지로 찾아 결과 비교하기
  4. 실패·복구: ① `OPTIONAL` 뒤 `COUNT(*)`가 값이 없는 행도 1로 세는 조용한 실패 → `COUNT(?runbook)`으로 복구, ② 집계와 그룹 밖 변수를 섞어 `QueryParseException`이 나는 시끄러운 실패를 비교 + JUnit 테스트
- 완료 기준: SQL 집계·`NOT EXISTS` 쿼리를 SPARQL로 옮기고, 조용한 실패와 시끄러운 실패를 구분해 설명한다.

### [O1-10] 경로 연산자 · `ASK`/`CONSTRUCT` · 추론 그래프 질의

- 이해할 것: O1-6의 `+` 외에 경로 연산자 `/`(관계 이어 붙이기), `^`(역방향), `*`(0홉 포함), `|`(둘 중 하나)를 익힌다. 결과 표(`SELECT`) 말고 **있다/없다만 묻는 `ASK`**와 **결과를 새 triple로 만드는 `CONSTRUCT`**(O3-2 결정론적 규칙의 바탕)를 실행한다. 같은 쿼리도 **원본 모델과 추론 모델(O2-2 `createRDFSModel`)에 던지면 답이 다르다**는 것을 확인한다.
- 스텝 분해:
  1. O1-6 쿼리를 `/`·`^`·`*`·`|`로 다시 써 보고, `*`가 자기 자신(0홉)을 포함하는 차이 관찰하기
  2. `ASK`(`boolean`)로 "결제 서비스에 런북이 있나?", `CONSTRUCT`(`Model`)로 "주문 → 담당 팀" 지름길 triple 만들기
  3. O2-2의 TBox+ABox에 `?x a shop:Asset`을 원본 모델과 RDFS 추론 모델에 각각 실행해 결과 수 비교하기
  4. 실패·복구: 사용자 입력을 문자열 이어 붙이기로 쿼리에 넣다가 따옴표·`}`가 섞인 입력에 쿼리가 깨지거나 조건이 바뀌는 문제를 재현하고, `ParameterizedSparqlString`으로 값 자리를 분리해 복구 + JUnit 테스트 (O6-1 안전한 MCP 도구의 예고)
- 완료 기준: 4가지 질의 형태(`SELECT`·`ASK`·`CONSTRUCT`, 원본 vs 추론 모델)를 언제 쓰는지 설명하고, 안전한 쿼리 조립을 테스트로 보장한다.

### O1 단계 결과물

- Apache Jena 기반 `ShopOps` 그래프(IRI · Literal · Turtle · Blank Node 복구) + SPARQL(ARQ) 다중 홉 영향도 질의 모듈과 JUnit 5 테스트 (`O0~O1` 체크포인트 완료).
- SPARQL 보강: 패턴 매칭 원리 · `FILTER`/`BIND` · 집계/`UNION`/부정 · 경로/`ASK`/`CONSTRUCT` · 추론 모델 질의 · 안전한 쿼리 조립 + `SPARQL_CHEATSHEET.md`.

---

## O2. 설계도와 추론의 규칙 (RDFS · OWL)

- **관찰 축**: Java 단일 상속 vs OWL 다중 분류, `domain`/`range` 타입 추론, CWA vs OWA, 관계 확장 규칙(`Transitive`/`Inverse`), 충돌 선언 규칙(`Disjoint`/`Functional`)
- **실습 방식**: Java/SQL 개발자가 가장 자주 헷갈리는 지점을 짧은 비교 예제로 먼저 눈으로 본 뒤 `.ttl` 설계도를 1~2줄씩 확장한다.
- **핵심 실패**: TBox/ABox 혼재 파일, `domain`/`range`를 입력 검증으로 오해, OWA에서 누락 데이터를 오류로 착각, 전이/역관계 누락, 배타 클래스 충돌

### [O2-1] Java/TS 상속과 다른 "다중 분류" 계층

- 이해할 것: Java 클래스는 단일 상속이 기본이지만, 온톨로지에서는 한 개체가 동시에 여러 클래스(`VIP고객`이면서 `기업고객`, `결제서비스`이면서 `핵심자산`)에 속할 수 있으며 설계도 파일(`shopops_tbox.ttl`)과 데이터 파일(`shopops_abox.ttl`)을 분리 관리한다.
- 스텝 분해:
  1. Turtle의 타입 단축어 `a`(`rdf:type`)와 `rdfs:subClassOf` 딱 2개만 사용해 `shopops_tbox.ttl`(`Asset → Service / DataPipeline`, `Customer → VipCustomer`) 작성하기
  2. `shopops_abox.ttl`에 한 개체가 2개 클래스에 동시에 속하는 다중 분류(`:minsu a :VipCustomer, :EnterpriseCustomer`)를 넣고 두 파일을 따로 로드해 합치기
  3. 실패·복구: 설계도와 데이터를 한 파일에 섞어 데이터만 교체하려다 설계도까지 지워지는 문제를 확인하고 분리 로드로 복구 + JUnit 테스트
- 완료 기준: 다중 분류의 장점과 TBox/ABox 파일 분리 이유를 코드로 설명한다.

### [O2-2] 검증이 아니라 추론: `domain`과 `range`의 반전

- 이해할 것: OWL에서 개체 간 관계(`owl:ObjectProperty`)와 값 속성(`owl:DatatypeProperty`)을 구분하고, `rdfs:domain`/`rdfs:range`는 RDB의 `CHECK`/FK처럼 **잘못된 데이터를 막는 문지기가 아니라, 자동으로 새 타입을 붙여주는 추론 규칙**임을 이해한다.
- 스텝 분해:
  1. `shopops_tbox.ttl`에 `dependsOn`, `ownedBy`, `hasTier` 속성의 `rdfs:domain`/`rdfs:range`를 선언하기
  2. Jena `ModelFactory.createRDFSModel(tbox, abox)` 한 줄로 추론 결과를 관찰해, `담당팀`에 실수로 `dependsOn`을 연결했을 때 에러 대신 `Service`로 자동 분류되는 반전을 눈으로 확인하기
  3. 실패·복구: 범용 속성 `ownedBy`의 `domain`을 `Service`로 좁게 선언해 `DataPipeline`이 `Service`로 오분류되는 실패를 재현하고 상위 클래스 `Asset`으로 복구 + JUnit 테스트
- 완료 기준: "`domain`/`range`는 검증기가 아니라 추론기"임을 실패 재현 결과로 설명한다.

### [O2-3] 없으면 틀린 것(DB/CWA) vs 아직 모르는 것(온톨로지/OWA)

- 이해할 것: RDB·Java는 **닫힌 세계 가정(CWA: 기록이 없으면 거짓/누락 오류)**이지만, OWL 온톨로지는 **열린 세계 가정(OWA: 기록이 없으면 아직 모를 뿐, 다른 시스템에 있을 수 있음)**을 따른다는 차이를 이해한다.
- 스텝 분해:
  1. "담당 팀이 아직 안 적힌 서비스"를 Java CWA 검사 함수(누락 시 오류 리스트 반환)로 구현해 결과 확인하기
  2. 같은 데이터를 Jena OWL 모델(OWA)에서 조회해 모순/오류가 발생하지 않는 이유를 관찰하기 (`examples/o2_3_owa_vs_cwa.py`는 같은 개념의 Python 프리뷰로 참고)
  3. 실패·복구: "필수 값 누락 차단"을 OWL 설계도만으로 해결하려다 통과해 버리는 실패를 재현하고, 추론(OWL)과 검증(SHACL)의 역할 경계를 표와 JUnit 테스트로 정리하기
- 완료 기준: 어떤 요구사항은 OWL로, 어떤 요구사항은 SHACL로 풀어야 하는지 기준을 말할 수 있다.

### [O2-4] 관계를 자동으로 늘려주는 OWL 규칙 (`Transitive` · `Inverse`)

- 이해할 것: 코드로 BFS나 역방향 맵을 짜지 않아도 그래프 관계를 자동으로 확장해 주는 **전이(`owl:TransitiveProperty`, A→B→C면 A→C)**와 **역관계(`owl:inverseOf`, A `ownedBy` B ↔ B `owns` A)**를 이해한다.
- 스텝 분해:
  1. `shopops_tbox.ttl`에 `:dependsOn a owl:TransitiveProperty` 1줄만 추가하고 `ReasonerRegistry.getOWLMicroReasoner()`로 2~3홉 간접 의존이 자동 생성됨을 확인하기
  2. `:owns owl:inverseOf :ownedBy` 1줄을 추가해 `service → team` 사실만 넣어도 `team → service` 역방향 질의가 동작함을 확인하기
  3. 실패·복구: 전이 선언이 빠졌을 때 1홉만 조회되는 결과와 선언 후 결과를 비교 검증하는 JUnit 테스트 작성하기
- 완료 기준: 전이·역관계 공리가 애플리케이션 코드 중복을 어떻게 줄여주는지 출력과 테스트로 설명한다.

### [O2-5] 논리 충돌을 선언하는 OWL 규칙 (`Disjoint` · `Functional`)

- 이해할 것: 논리적으로 함께 성립할 수 없는 조건을 선언하는 **배타 클래스(`owl:disjointWith`, Service이면서 동시에 OwnerTeam 불가)**와 **단일값(`owl:FunctionalProperty`, 주문의 고객은 최대 1명)**을 이해한다.
- 스텝 분해:
  1. `shopops_tbox.ttl`에 `:Service owl:disjointWith :OwnerTeam`과 `:orderedBy a owl:FunctionalProperty` 선언하기
  2. 실패 재현 ①: `Service`와 `OwnerTeam`에 동시에 속한 위반 데이터를 넣고 `infModel.validate().isValid()`가 `false`와 충돌 리포트를 반환함을 확인하기
  3. 실패 재현 ② 및 복구: 한 주문에 서로 다른 두 고객을 연결한 위반 데이터(`owl:differentFrom`)의 충돌을 확인한 뒤 정상 데이터로 복구 + JUnit 테스트
- 완료 기준: `DisjointWith`와 `FunctionalProperty`가 어떤 논리 모순을 탐지하는지 검증 리포트로 설명한다.

### O2 단계 결과물

- `shopops_tbox.ttl` 설계도 + 정상/위반 데이터 fixture + OWA/CWA 및 4종 OWL 규칙 비교 테스트.

---

## O3. 자동 추론과 품질 검사 (OWL 2 RL · 규칙 · SHACL)

- **관찰 축**: 내가 넣은 사실(asserted) vs 추론된 사실(inferred), 규칙 발화 근거, SHACL 기본 검증 리포트, 추론-검증 결합 순서, 추론 안전장치
- **실습 방식**: Jena 추론기(`ReasonerRegistry`, `InfModel`)와 Jena SHACL(`org.apache.jena.shacl`)을 한 기능씩 도입해 실행 결과를 diff와 표 형태로 직접 확인한다.
- **핵심 실패**: 원본 그래프를 덮어써 추론 내역을 잃어버리는 문제, 프롬프트 비결정성, SHACL 필수 속성 누락, 추론 전 검증 오탐, 순환·폭발 사고

### [O3-1] 추론기 돌려보기: 내가 넣은 사실 vs 추론된 사실

- 이해할 것: OntoBricks가 채택한 실용 추론 프로파일 **OWL 2 RL**과 같은 계열인 Jena 규칙 기반 OWL 추론기(`ReasonerRegistry.getOWLMicroReasoner()`)를 실행해, 사람이 직접 넣은 사실(`asserted`)과 컴퓨터가 자동으로 이끌어낸 사실(`inferred`, `InfModel.getDeductionsModel()`)을 분리 관찰한다.
- 스텝 분해:
  1. `InfModel`을 만들어 추론 전(`asserted.size()`) vs 추론 후(`infModel.size()`) 개수와 새로 생긴 사실(`inferred - asserted`)만 출력하기
  2. `O0`에서 직접 BFS로 짰던 다단계 상위 클래스·다중 홉 의존이 코드 없이 `deductions`에 들어있음을 확인하기
  3. 실패·복구: 추론 결과를 원본 `Model`에 그대로 `add`해 원본과 추론 사실이 뒤섞이는 문제를 재현하고, 원본 보존 + `deductions` 분리 저장 패턴으로 복구 + JUnit 테스트
- 완료 기준: asserted/inferred diff를 테스트로 검증하고 실체화(materialization)의 장단점을 설명한다.

### [O3-2] 프롬프트 대신 결정론적 비즈니스 규칙 (`SPARQL CONSTRUCT` · 결정 테이블)

- 이해할 것: *"핵심(Tier-1) 결제 서비스가 의존하는 파이프라인에 SEV-1 장애가 나면 위험 등급을 HighRisk로 판정"* 같은 규칙을 LLM 프롬프트가 아니라 **항상 같은 답이 나오는 결정론적 규칙**으로 빼는 이유를 이해한다. (새 규칙 문법을 새로 외우는 대신, `O1`에서 익힌 `SPARQL`의 `CONSTRUCT` 절로 자연스럽게 확장한다.)
- 스텝 분해:
  1. `QueryExecution.model(model).query(constructSparql).construct()`로 조건을 만족하는 장애에 `:riskLevel :HighRisk` 문장을 생성하는 규칙 1개 작성하기
  2. 규칙 실행 결과와 함께 "어떤 조건 사실 때문에 이 결론이 났는지" 발화 근거(provenance)를 구조화해 출력하고, 결정 테이블(심각도 × 서비스 등급 → 에스컬레이션 단계) 연결하기
  3. 실패·복구: 프롬프트 문구 변화에 따라 판정이 흔들리는 비결정적 fake 비교와 대조해, 결정론적 규칙이 100% 재현됨을 JUnit 테스트로 확인하기
- 완료 기준: 고정 입력에 대해 동일한 결론과 발화 근거가 항상 반환됨을 검증한다.

### [O3-3] SHACL 첫 걸음: 필수 값(`minCount`)과 타입 검사하기

- 이해할 것: RDB의 `NOT NULL`·컬럼 타입 제약에 해당하는 W3C 검증 표준 **SHACL**(`sh:NodeShape`, `sh:targetClass`, `sh:property`, `sh:path`, `sh:minCount`, `sh:datatype`)으로 닫힌 세계 품질 게이트를 만든다.
- 스텝 분해:
  1. 가장 단순한 `shopops_shapes.ttl` 작성: `Service`는 담당 팀(`ownedBy`) 1개 이상(`sh:minCount 1`), 등급(`hasTier`)은 정수(`sh:datatype xsd:integer`) 규칙 2개만 선언하기
  2. `ShaclValidator.get().validate(shapesGraph, dataGraph)` 실행 후 `report.conforms()`와 `report.getEntries()`의 위반 노드·속성·메시지를 표 형태로 출력하기
  3. 실패·복구: 담당 팀이 빠지거나 등급이 문자열인 위반 데이터로 `conforms=false` 차단을 확인한 뒤, 데이터를 수정해 `conforms=true`로 복구 + JUnit 테스트
- 완료 기준: SHACL 위반 시 구조화된 오류 리포트로 배포/서빙을 차단함을 테스트로 증명한다.

### [O3-4] 추론과 SHACL의 결합 순서 & 값 범위 제약

- 이해할 것: `sh:class`(연결 대상 타입 제약)와 값 범위 제약(`sh:minInclusive`/`sh:maxInclusive`, 등급 1~3)을 추가하고, **왜 반드시 "추론 → SHACL 검증" 순서로 돌려야 하는지**를 이해한다.
- 스텝 분해:
  1. `shopops_shapes.ttl`에 등급 범위(1~3 정수)와 `ownedBy` 대상 클래스(`sh:class :OwnerTeam`) 제약 추가하기
  2. 실패 재현: `PaymentService`(하위 클래스)로만 선언된 데이터에 추론 없이 바로 SHACL을 돌려 `Service` 대상 Shape가 누락되거나 상위 타입 오탐이 나는 현상 확인하기
  3. 복구: `OWL 추론(InfModel) → SHACL 검증` 순서로 파이프라인을 고정하고, 두 순서의 차이를 JUnit 테스트로 검증하기
- 완료 기준: 추론 전/후 SHACL 결과 차이를 설명하고 "추론 → 검증" 게이트 순서를 테스트로 보장한다.

### [O3-5] 추론이 망가지는 3가지 사고와 안전장치

- 이해할 것: 실무 온톨로지에서 생기는 3대 사고 — ① 순환 의존(`A→B→A`), ② 불필요한 대칭/전이 조합으로 인한 추론 폭발, ③ 배타 클래스 논리 모순 — 을 미리 탐지하고 차단하는 안전장치를 만든다.
- 스텝 분해:
  1. 순환 탐지: SPARQL `ASK` 또는 경로 질의(`?x :dependsOn+ ?x`)로 순환 의존을 탐지하는 검사기 작성하기
  2. 예산·모순 차단: 최대 추론 triple 상한(`maxInferredTriples`) 초과 차단기와 `infModel.validate().isValid()` 모순 차단기 래퍼 작성하기
  3. 실패·복구: 의도적으로 순환·폭발·모순 fixture 3종을 주입해 안전장치가 조기 차단함을 확인하고 정상 데이터로 복구 + JUnit 테스트
- 완료 기준: 3가지 실패 시나리오 모두 안전장치가 감지·차단함을 테스트로 확인한다.

### O3 단계 결과물

- `shopops_tbox.ttl` + `shopops_shapes.ttl` + 결정론적 추론·규칙·SHACL 게이트·안전장치 (`O2~O3` 체크포인트 완료).

---

## O4. DB 테이블을 지식 그래프로 (R2RML 매핑)

- **관찰 축**: SQL 테이블 행 → R2RML 매핑 선언 → 결정론적 IRI → RDF 그래프, 증분 교체
- **실습 방식**: 로컬 SQLite 테이블(`org.xerial:sqlite-jdbc`)을 Databricks Unity Catalog 테이블의 대역으로 사용해 매핑 전체를 재현한다.
- **핵심 실패**: 외래 키를 문자열 Literal로 매핑, 특수문자·공백으로 깨진 IRI, NULL 컬럼이 빈 문자로 저장되는 문제, 행 삭제 후 남는 유령(stale) triple

### [O4-1] SQL 테이블을 그래프로 바꾸는 설계서: R2RML 읽기

- 이해할 것: OntoBricks가 테이블과 온톨로지를 연결할 때 임의의 ETL 코드 대신 W3C 표준 **R2RML**(`rr:TriplesMap`, `rr:logicalTable`, `rr:subjectMap`, `rr:predicateObjectMap`)을 쓰는 이유를 이해한다.
- 스텝 분해:
  1. SQLite `services`/`orders` 테이블 스키마와 대응하는 짧은 R2RML `.ttl`을 나란히 두고, 어떤 컬럼이 주어 IRI(`rr:template`)와 값(`rr:column`)이 되는지 Jena로 파싱해 출력하기
  2. R2RML 파일에 `tier`, `owner_team` 매핑 2줄을 직접 추가해 파싱 결과를 확인하기
  3. 실패·복구: 외래 키(`owner_team_id`)를 IRI 템플릿 대신 단순 문자열 Literal로 매핑해 두 노드가 연결되지 않는 실패를 재현하고 `rr:template` + `rr:IRI`로 복구 + JUnit 테스트
- 완료 기준: R2RML의 핵심 구성요소와 외래 키의 IRI 연결 원리를 설명한다.

### [O4-2] SQLite 테이블 → RDF 자동 변환 파이프라인

- 이해할 것: SQLite 테이블 행을 JDBC(`sqlite-jdbc`)로 읽어 R2RML 선언에 따라 Jena `Model`로 자동 실체화하고, 직후 SHACL 품질 게이트(`O3-3`~`O3-4`)를 통과시키는 파이프라인을 구성한다.
- 스텝 분해:
  1. `pom.xml`에 `sqlite-jdbc`를 추가하고, 인메모리/임시 SQLite에 `services`·`orders` 테이블을 생성해 행을 읽어 기본 triple로 변환하기
  2. 실패 재현: 공백·슬래시가 든 이름(`billing/v2 api`)이 깨진 IRI를 만드는 실패와 NULL 컬럼이 빈 문자열 triple을 만드는 실패를 직접 확인하기
  3. 복구: URL 인코딩과 NULL 건너뛰기를 적용한 뒤 SHACL 게이트까지 통과하는 통합 JUnit 테스트 완성하기
- 완료 기준: SQLite fixture → RDF 변환 → SHACL 검증까지 통합 테스트로 통과한다.

### [O4-3] 데이터가 수정·삭제될 때: 낡은 사실 정리와 증분 갱신

- 이해할 것: 소스 DB에서 행이 바뀌거나 삭제됐을 때, 그래프에 그냥 덧붙이기(append)만 하면 옛날 사실(유령 triple)이 남는 문제를 **Named Graph(출처별 그래프 분리)** 단위 교체로 해결한다.
- 스텝 분해:
  1. 실패 먼저 재현: 장애 행 1건을 SQLite에서 삭제한 뒤 단순 `model.add` 방식으로 재실행해 해결된 장애가 유령 triple로 남아 계속 위험 경보를 울리는 사고 확인하기
  2. Jena `Dataset`(`DatasetFactory.createTxnMem()`)에서 `urn:source:services`, `urn:source:orders`, `urn:inferred:shopops`로 그래프를 분리하기
  3. `dataset.replaceNamedModel(...)`로 출처별 원자적 교체를 구현하고, 삽입·수정·삭제 후 여러 번 재실행해도 동일한 결과가 나오는 멱등성 JUnit 테스트 통과하기
- 완료 기준: 삽입·수정·삭제 후 몇 번을 재실행해도 항상 동일한 그래프가 나오는 멱등성 테스트를 통과한다.

### O4 단계 결과물

- SQLite → R2RML 선언 기반 증분 실체화 + SHACL 게이트 파이프라인 (Java 핵심 구간 완료).

---

## O5. Python 전환 & OntoBricks Context Factory (Python)

- **관찰 축**: Java 개념 ↔ 표준 Python(`dataclass`·`set`·`sqlite3`) → Python 온톨로지 3종(`rdflib`·`owlrl`·`pyshacl`) → OntoBricks 4단계 → Unity Catalog·SQL Warehouse·Lakebase·GitOps 경계 → LLM 초안 승인 흐름
- **실습 방식**: Java로 체화한 온톨로지 개념을 먼저 **표준 Python 문법(`O5-1`)**으로, 그다음 **Python 온톨로지 라이브러리(`O5-2`)**로 두 단계에 나눠 부드럽게 옮긴 뒤 로컬 미니 OntoBricks를 완성한다. ([PYTHON_CHEATSHEET.md](PYTHON_CHEATSHEET.md) 참고)
- **핵심 실패**: `{}` vs `set()` 혼동, SHACL 실패 그래프가 서빙에 새는 사고, LLM 환각 초안의 무검증 반영, Git 정본과 라이브 저장소 드리프트

### [O5-1] Java 온톨로지 코어를 표준 Python으로 옮기기 (문법 브릿지)

- 이해할 것: `O0~O4`에서 Java로 체화한 `record`·`Set`·`Map`·`Stream`·JDBC SQLite 패턴이 **외부 라이브러리 없는 표준 Python**(`@dataclass(frozen=True)`·`set`·comprehension·`json`·`with`·`sqlite3`)으로 어떻게 1:1 대응되는지 익힌다.
- 스텝 분해:
  1. Java `record Triple` + `Set<Triple>` 1홉 조회를 Python `@dataclass(frozen=True)`와 list/set comprehension으로 1:1 옮겨 실행하기
  2. 추론 diff(`after - before`)와 메모리 `sqlite3` 행 조회 + `json.dumps`/`loads`를 구현하기
  3. 실패·복구: `{}`를 빈 `set`으로 써서 나는 `AttributeError`, `frozen=True` 수정 시 `FrozenInstanceError`, 깨진 JSON `JSONDecodeError`를 재현·복구하고 `unittest`로 검증하기
- 완료 기준: Java로 익힌 온톨로지 코어 패턴을 표준 Python으로 막힘 없이 옮겨 테스트로 검증한다.

### [O5-2] Apache Jena 개념을 Python `rdflib`·`owlrl`·`pyshacl`로 연결하기

- 이해할 것: `O1~O3`에서 손에 익은 Apache Jena의 3대 부품(`Model`/ARQ, `OWLMicroReasoner`, `ShaclValidator`)이 Python 생태계(`rdflib`, `owlrl`, `pyshacl`)와 정확히 1:1로 대응됨을 확인한다.
- 스텝 분해:
  1. Jena `Model` ↔ `rdflib.Graph`: `O2`의 `shopops_tbox.ttl`·`shopops_abox.ttl`을 `Graph().parse(...)`로 그대로 읽고 `g.query(sparql)` 실행하기
  2. Jena `InfModel` ↔ `owlrl.DeductiveClosure(owlrl.OWLRL_Semantics)`: 추론 전후 triple diff(`inferred - asserted`) 출력하기
  3. Jena `ShaclValidator` ↔ `pyshacl.validate(...)`: `shopops_shapes.ttl`을 그대로 통과·실패 검증하고, Java와 동일한 결과가 나옴을 `unittest`로 확인하기
- 완료 기준: Java에서 만든 `.ttl` 자산(TBox/ABox/Shapes)을 수정 없이 Python `rdflib`·`owlrl`·`pyshacl`에서 재사용할 수 있음을 증명한다.

### [O5-3] OntoBricks 전체 그림: 4단계 Context Factory

- 이해할 것: `databrickslabs/ontobricks`의 4단계(**1. Design OWL → 2. Map R2RML → 3. Reason/Validate → 4. Serve GraphQL·MCP**)가 앞에서 배운 `O1~O4` 부품과 1:1로 어떻게 맞물리는지 이해한다.
- 스텝 분해:
  1. `examples/o5_1_mini_ontobricks_pipeline.py` 프리뷰 실행 결과를 관찰해 4단계 입출력 경계를 확인하기
  2. `DomainBundle`(TBox + R2RML + Rules + SHACL)을 받아 `rdflib`/`owlrl`/`pyshacl`로 4단계를 실행하는 `ContextFactory` 조립하기
  3. 실패·복구: 3단계(SHACL) 실패 시 4단계(서빙)에 깨진 그래프가 노출되는 버그를 재현하고, fail-closed 승격 게이트로 차단 + `unittest` 검증하기
- 완료 기준: OntoBricks 4단계 파이프라인이 로컬에서 end-to-end로 동작하고 실패 시 서빙을 막음을 테스트로 검증한다.

### [O5-4] Unity Catalog · SQL Warehouse · Lakebase 역할 나누기

- 이해할 것: 실제 Databricks에서 OntoBricks가 사용하는 3대 인프라의 책임 경계를 이해한다.
  - **Unity Catalog**: 거버넌스 테이블 메타데이터와 원천 데이터
  - **SQL Warehouse**: R2RML SQL 매핑 쿼리 실행 엔진
  - **Lakebase (Postgres)**: 도메인 레지스트리, 빌드 버전, 감사 로그(audit trail), 고속 트리플 저장소
- 스텝 분해:
  1. 세 인프라 역할을 `Protocol` 인터페이스로 분리하고 로컬 SQLite 어댑터 구현하기
  2. 빌드 버전 증가, 활성 버전 포인터 전환, 감사 로그 기록을 출력해 관찰하기
  3. 실패·복구: 원천 테이블 컬럼명이 바뀌어 빌드가 실패했을 때 기존 활성 서빙 버전이 손상되지 않고 롤백·유지됨을 `unittest`로 증명하기
- 완료 기준: 메타데이터·연산·상태 저장소가 분리되고 빌드 실패 시 서빙 무결성이 보존됨을 테스트로 증명한다.

### [O5-5] AI가 초안을 만들고 사람이 승인하는 거버넌스 & GitOps

- 이해할 것: OntoBricks의 핵심 철학인 **"LLM이 초안을 제안하고, 자동 검증기와 사람이 승인한다(AI-assisted, human-governed)"** 워크플로우와 Git 미러링(OWL/R2RML/SHACL 파일 버전 관리)을 이해한다.
- 스텝 분해:
  1. 상태 머신(`DRAFT → VALIDATED → APPROVED → PUBLISHED`)과 Fake LLM 스키마 기반 초안 생성기 구현하기
  2. `OntologyProposalService`에 자동 dry-run 검증(SHACL/컬럼 존재 여부), 인간 승인 게이트, GitOps 파일 스냅샷 내보내기 구현하기
  3. 실패·복구: LLM이 없는 컬럼(`customer_ssn`)을 R2RML에 끼워 넣은 환각 초안을 자동 검증에서 `REJECTED`로 차단하고, 수정 후 승인되는 흐름을 `unittest`로 검증하기
- 완료 기준: 무검증 LLM 초안이 운영 그래프로 직행할 수 없음을 상태 머신 테스트로 증명한다.

### [O5-6] 로컬 에뮬레이션과 Databricks App/DABs 배포·드리프트 복구

- 이해할 것: OntoBricks가 **Databricks Asset Bundles(DABs)**와 **Databricks App**으로 배포될 때 필요한 구성(앱 매니페스트, 환경 변수/시크릿, Lakebase 연결, MCP 서버 동반 실행)과 라이브 저장소-Git 간 드리프트(어긋남) 복구를 이해한다.
- 스텝 분해:
  1. 로컬 번들 매니페스트 검증기(필수 환경변수·시크릿 키 누락 탐지, 실제 시크릿 값 금지) 작성하기
  2. 도메인 번들 체크섬 비교로 Git 파일과 라이브 레지스트리의 일치/드리프트를 출력하기
  3. 실패·복구: 라이브 저장소만 수동 변경돼 Git 정본과 달라진 드리프트를 재현하고, 백업 후 정본 기준 재동기화(`reconcile`)로 복구 + `unittest` 검증하기
- 완료 기준: 배포 설정 검증과 드리프트 복구 테스트를 오프라인으로 통과한다(실제 Databricks 연동은 선택).

### O5 단계 결과물

- 로컬 미니 OntoBricks Context Factory(표준 Python·`rdflib` 브릿지 + 4단계 엔진 + 3계층 어댑터 + 승인 거버넌스 + 드리프트 복구) (`O4~O5` 체크포인트 완료).

---

## O6. AX 프로그래밍 완성 (MCP · API · AI 에이전트)

- **관찰 축**: MCP 도구 스키마, REST/MCP 단일 코어 공유, 출처 인용과 기권, 보안·Golden 평가 게이트
- **실습 방식**: 외부 유료 LLM 없이 Fake Model + in-process FastMCP Client로 100% 결정론적 검증을 수행한다.
- **핵심 실패**: 원시 SPARQL 노출 위험, API/MCP 로직 드리프트, 단순 텍스트 검색의 다중 홉 누락, 근거 없는 환각 답변, 프롬프트 인젝션으로 쓰기 도구 호출 시도

### [O6-1] AI 에이전트가 그래프를 읽는 창구: OntoBricks 스타일 MCP 도구

- 이해할 것: OntoBricks 네이티브 MCP 서버처럼 AI 에이전트가 안전하게 지식 그래프를 탐색하는 도구 계약 — 도메인 조회(`list_domains`), 영향도 추적(`trace_impact`), SHACL 점검(`check_entity_shacl_facets` 패턴)을 설계한다.
- 스텝 분해:
  1. 평범한 Python 함수 1개(`list_domains`)를 FastMCP 읽기 전용 도구(`read_only_hint=True`)로 등록하고 생성된 JSON Schema와 in-process Client 호출 결과 확인하기
  2. `trace_impact`와 `check_entity_shacl_facets` 2개 도구를 추가해 `structured_content` 반환 구조 확인하기
  3. 실패·복구: 원시 SPARQL 문자열을 에이전트에게 그대로 열어줄 때의 위험을 확인하고, 파라미터화된 안전 도구 + limit/timeout으로 복구 + 통합 테스트
- 완료 기준: 3종 MCP 도구가 결정론적 구조화 응답을 반환함을 통합 테스트로 검증한다.

### [O6-2] REST/GraphQL과 MCP가 같은 온톨로지 코어를 공유하기

- 이해할 것: OntoBricks가 API와 MCP를 동시에 제공하면서도 로직이 어긋나지 않도록 **단일 `SemanticService` 코어** 위에 어댑터만 얇게 올리는 구조를 이해한다.
- 스텝 분해:
  1. 핵심 질의·영향도 로직을 `SemanticService` 단일 코어 클래스로 추출하기
  2. FastAPI HTTP 엔드포인트와 FastMCP 도구가 동일한 `SemanticService`를 주입받도록 연결해 동일 응답 확인하기
  3. 실패·복구: 두 어댑터에 필터 로직을 따로 작성해 답이 달라지는 드리프트를 재현하고 코어 단일화로 복구 + 통합 테스트
- 완료 기준: HTTP와 MCP가 동일한 결과를 반환함을 통합 테스트로 검증한다.

### [O6-3] 일반 문서 검색(Vector RAG) vs 온톨로지 근거 답변

- 이해할 것: 문서 조각 유사도 기반 **Vector RAG**가 다중 홉 관계나 최신 상태 집계에서 약한 이유를 비교하고, AI 에이전트가 검색된 **triple 출처(provenance)를 반드시 인용**하며 근거가 없으면 **기권(abstention)**하도록 만든다.
- 스텝 분해:
  1. 다중 홉 질문에 대한 단순 키워드/문서 검색 결과와 온톨로지 추론 근거 결과를 나란히 비교 출력하기
  2. MCP 도구로 근거를 모은 뒤 Fake Model로 `GroundedAnswer(answer, evidence_iris, abstained)`를 반환하는 에이전트 루프 구현하기
  3. 실패·복구: 그래프에 없는 서비스에 대해 모델이 답변을 지어내는 환각을 인용 검증기(`evidence_iris ⊆ retrieved_iris`)로 차단하고 `abstained=True`로 안전하게 기권하도록 복구 + 테스트
- 완료 기준: 근거 인용 검증, 환각 차단, 기권 경로를 오프라인 테스트로 통과한다.

### [O6-4] 프롬프트 인젝션 방어·권한 경계·Golden 평가 게이트

- 이해할 것: AX 프로덕션 배포 전 필수 3대 게이트 — ① Golden 질의셋 회귀 평가(정확도·인용 일치·기권 정확도), ② 프롬프트 인젝션 및 쓰기 권한 분리(`ContextVar` role + 인간 승인), ③ 스키마 변경 시 자동 회귀 테스트 — 를 완성한다.
- 스텝 분해:
  1. 정상 다중 홉·미등록 개체 기권·인젝션 시도를 담은 Golden 질의셋과 평가 리포트 runner 구현하기
  2. `ContextVar` 기반 읽기/쓰기 권한 경계와 인젝션 방어 가드 추가하기
  3. 실패·복구: (1) TBox 공리 1개를 실수로 지웠을 때 Golden 평가가 즉시 실패를 잡아내는 시나리오, (2) 장애 설명 문구에 숨겨진 프롬프트 인젝션이 쓰기 도구를 호출하려 할 때 차단되는 시나리오를 테스트로 검증하기
- 완료 기준: Golden 평가 + SHACL + 보안 경계 + `./scripts/check.sh`(또는 `check.ps1`) 전체 통과.

### O6 단계 결과물

- `ShopOps Context Lab` 최종 통합(SQLite → R2RML → OWL 2 RL/규칙 → SHACL → FastMCP/API → 근거 인용 에이전트 + Golden 평가 게이트).

---

## 전체 완료 조건

- JSON·RDB 테이블·Java/TS 클래스와 RDF/OWL/SHACL의 차이를 코드와 출력으로 설명한다.
- `shopops_tbox.ttl`, R2RML 매핑, OWL 2 RL/규칙 추론, `shopops_shapes.ttl` SHACL 검증을 작성하고 대표 실패를 복구할 수 있다.
- OntoBricks의 4단계 Context Factory와 Unity Catalog·SQL Warehouse·Lakebase·GitOps·인간 승인 거버넌스를 로컬 에뮬레이션으로 설명·검증한다.
- 동일 시맨틱 코어를 FastMCP와 API로 노출하고, 외부 유료 LLM 없이도 근거 인용·기권·보안·Golden 평가를 결정론적으로 테스트한다.
