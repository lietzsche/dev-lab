# AX Ontology & OntoBricks 학습 진행 상황

## 현재

- 프로젝트: AX Ontology & OntoBricks Lab (`learn/ax-ontology`)
- 단계: O1-10. 경로 연산자 · `ASK`/`CONSTRUCT` · 추론 그래프 질의
- 상태: 진행 중
- 현재 스텝: 스텝 1 / 4 완료 (`/` 주문→팀 4행, `^` 팀→서비스 4행, `dependsOn*` 3행 vs `+` 2행(0홉 자기 자신 차이), `hasRunbook|hasTier` 4행). 학습자 요청으로 여기서 중단, 다음은 스텝 2(`ASK`·`CONSTRUCT`)
- 직전 완료: O1-9. 묶고, 합치고, 없는 것 찾기: 집계 · `UNION` · 부정
- 다음 액션: 스텝 2(`ASK`(boolean)·`CONSTRUCT`(Model))를 안내한다. O1-10까지 마치면 SPARQL 보강이 끝나고 `O2-3`(닫힌 세계 vs 열린 세계)으로 돌아간다.

## 커리큘럼 조정 기록

- 2026-12-23 (Java 25 LTS 런타임 업그레이드): Java 컴파일 타깃을 25로 올리고 Apache Jena를 `6.4.0`으로 갱신했다. Windows에서는 JDK 25를 설치하고 `JAVA_HOME`을 JDK 25로 지정하며, Maven Wrapper와 통합 검증 스크립트가 25 미만 JDK를 차단하도록 맞췄다. Fuseki 컨테이너도 Jena 6.4.0 · Eclipse Temurin 25 JRE로 갱신했다.
- 2026-12-08 (1차): 초기 `O1-1` 프로토타입 이후, **"아는 것 → 모르는 것"** 원칙과 `ShopOps` 도메인, `O0` 워밍업을 도입했다.
- 2026-12-08 (2차): Python 최소 문법 복습 3소단원(`O0-1`~`O0-3`)을 앞단에 배치해 컬렉션·comprehension 기초를 먼저 점검했다.
- 2026-12-10 (3차): 가장 익숙한 **Java 17 (`java-lab/`, Maven + Apache Jena)**로 온톨로지 핵심 개념(`O0-1`~`O4-3`, 16소단원)을 **1단원부터 처음부터 직접 코딩**하며 언어 장벽 없이 체화하고, Java 구간이 끝난 뒤 **`O5-1`(Python 전환 브릿지)부터 Python으로 이어 붙여** OntoBricks·FastMCP(`O5`~`O6`, 9소단원)까지 완성하는 **총 7단계 25소단원** 구조로 깔끔하게 재정비했다. (기존 Python 워밍업 파일은 정리하고 1단원부터 새 출발)
- 2026-12-10 (환경 정비): `O1-1` 착수 전에 `CURRICULUM.md` O1~O4 세부 설명에 남아 있던 Python(`rdflib`·`owlrl`·`pyshacl`) 표기를 Apache Jena 기준(`Model`·`Resource`·`Literal`·`XSDDatatype`·ARQ·`InfModel`·Jena SHACL·`Dataset`)으로 맞췄다. 전역 Maven 없이 Ubuntu·Windows 양쪽에서 돌도록 Maven Wrapper(`mvnw`/`mvnw.cmd`, Maven 3.9.16)와 `scripts/setup.ps1`, `.gitattributes`(줄바꿈 규칙)를 추가하고, `pom.xml`에 Apache Jena `5.6.0`(JDK 17 호환)을 등록했다. 통합 검증 스크립트는 Java 테스트를 건너뛰지 않고 반드시 실행한다.
- 2026-12-10 (4차 — 전수검사 및 미세 스텝 분할): `O1-1` 시작 시 새 라이브러리(Apache Jena) API와 개념(IRI·Literal·XSD·언어 태그)이 한 단원에 과밀하게 몰리는 문제를 발견해 커리큘럼 전체(`O1`~`O6`)를 전수검사했다. 새 문법·API가 몰린 6개 단원을 각각 2개로 분리해 **총 7단계 31소단원**(Java 핵심 21 + Python/OntoBricks/AX 10)으로 조정했다(`O1` 3→6, `O2` 4→5, `O3` 4→5, `O5` 5→6). 또한 `AGENTS.md`에 **한 턴당 새 API·문법 2~3개 제한**과 **1:1 대응표 우선** 규칙을 추가하고, `CURRICULUM.md`의 모든 미완료 소단원(`O1-1`~`O6-4`)에 **`스텝 분해`(3~4개 미세 스텝)**를 명시해 어느 머신·세션에서 이어받아도 차근차근 진행할 수 있게 했다. (`O0-1`~`O0-2` 완료 기록은 그대로 유지)

- 2026-12-19 (5차 — Claude 전환 & SPARQL 보강): 학습 도구를 Claude(Opus)로 옮기면서 "진행이 너무 빠르다", "왜 그런지 설명이 부족하다", "지난 내용이 기억나지 않는다"는 어려움을 반영해 `AGENTS.md`를 고쳤다. 새 용어·API 개수 제한은 유지하되 설명 깊이는 줄이지 않도록 명시하고, 통과 후 자동으로 다음 스텝에 들어가지 않기, 매 스텝 "왜·동작 원리" 블록, 직전 스텝 복습, 자기 말로 설명해 보기, 응답 형식 템플릿, VS Code 패널 폭에 맞춘 좁은 코드·표 규칙을 추가했다. 또 `O1-5`~`O1-6`에서 SPARQL을 짧게 지나가 이후 이해에 구멍이 생겨, SPARQL 문법을 체계적으로 다시 익히는 `O1-7`~`O1-10` 4소단원을 추가해 **총 7단계 35소단원**(Java 핵심 25 + Python/OntoBricks/AX 10)으로 조정했다. 번호는 `O1`이지만 진행은 `O2-2` 다음·`O2-3` 앞이며, 누적 정리용 `SPARQL_CHEATSHEET.md`를 만들었다. 이어서 커밋 규칙도 "스텝 통과마다 역할별 분리 커밋"에서 "준비·스텝 종료·완료마다 1커밋(학습자가 `다음`이라고 한 뒤)"으로 단순화하고, 한 스텝이 여러 턴에 걸치거나 `2-a`·`2-b`로 쪼개질 수 있게 했다.

## 체크포인트 지도

- **O0~O1 (Java)**: 온톨로지 첫 만남 & 표준 그래프(RDF · 전역 ID · Literal · Turtle · Blank Node · SPARQL)
- **O2~O3 (Java)**: 설계도·추론·품질 검사(OWL · OWA/CWA · OWL 2 RL · 규칙 · SHACL)
- **O4~O5 (Java → Python)**: R2RML (Java) → 표준 Python·`rdflib` 전환 브릿지 & OntoBricks Context Factory (Python)
- **O6 (Python)**: AX 에이전트 · MCP · API 통합

## 소단원 진도표

| ID | 소단원 | 목표 | 선행 | 상태 | 완료 증거 |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **O0-1** | 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 (Java) | 익숙한 주문 JSON과 SQL 테이블을 Java `Triple` 3요소 문장(주어-관계-목적어)으로 바꿔 비교 | - | 완료 | `O01JsonVsTriple.java` · `O01JsonVsTripleTest.java` · `check.ps1` 통과 |
| **O0-2** | 설계도(클래스/테이블) vs 실제 데이터(인스턴스/행) (Java) | Java 클래스·DB 스키마와 데이터 행의 분리를 온톨로지(TBox/ABox)로 연결 | O0-1 | 완료 | `O02SchemaVsData.java` · `O02SchemaVsDataTest.java` · `check.ps1` 통과 |
| **O1-1** | Apache Jena 첫 걸음과 전역 ID(IRI) | `O0`의 `Set<Triple>`을 Jena `Model`·`Resource`·`Property`로 옮기고 네임스페이스 오타 연결 끊김 복구 | O0-2 | 완료 | `O11JenaAndGlobalId.java` · `O11JenaAndGlobalIdTest.java` · `check.ps1` 통과 |
| **O1-2** | 개체(`Resource`)와 값(`Literal` · 데이터 타입) 구분하기 | XSD 정수·언어 태그 `Literal`을 붙이고, 숫자 `1` vs 문자 `"1"` 중복과 주어 불가 경계 확인 | O1-1 | 완료 | `O12ResourceVsLiteral.java` · `O12ResourceVsLiteralTest.java` · `check.ps1` 통과 |
| **O1-3** | 그래프를 텍스트로 읽고 쓰기 (Turtle 직렬화 & 왕복 파싱) | Turtle 문법(`@prefix`, `;`, `.`)을 읽고 쓰며 `RDFDataMgr`·`RDFParser`·`isIsomorphicWith` 왕복 검증 | O1-2 | 완료 | `O13TurtleSerialization.java` · `O13TurtleSerializationTest.java` · `check.ps1` 통과 |
| **O1-4** | 이름 없는 임시 노드(Blank Node)의 함정과 고정 ID | 익명 노드 저장·재로드 시 내부 ID 변경으로 참조가 끊기는 현상을 체험하고 결정론적 IRI로 복구 | O1-3 | 완료 | `O14BlankNodeAndFixedId.java` · `O14BlankNodeAndFixedIdTest.java` · `check.ps1` 통과 |
| **O1-5** | SQL `SELECT/JOIN`과 비교하는 첫 그래프 질의(SPARQL 기본) | Jena ARQ `QueryExecution`으로 `PREFIX`·`SELECT`·1~2홉 기본 패턴 조회와 변수 오타 실패 확인 | O1-4 | 완료 | `O15SparqlBasics.java` · `O15SparqlBasicsTest.java` · `check.ps1` 통과 |
| **O1-6** | 누락을 막는 `OPTIONAL`과 다중 홉 경로(`+`) | `LEFT JOIN`에 해당하는 `OPTIONAL`과 재귀 CTE를 대체하는 경로 연산자 `+`로 다중 홉 탐색 | O1-5 | 완료 | `O16OptionalAndPropertyPath.java` · `O16OptionalAndPropertyPathTest.java` · `check.ps1` 통과 |
| **O1-7** | SPARQL은 어떻게 답을 찾나: 트리플 패턴 매칭과 결과 표 | `?변수` 빈칸이 있는 패턴에 값이 채워져 결과 행이 되는 원리, 변수 위치 자유, 축약 문법, `DISTINCT`·`ORDER BY`·`LIMIT` | O2-2 | 완료 | `O17SparqlPatternMatching.java` · `O17SparqlPatternMatchingTest.java` · `check.sh` 통과 |
| **O1-8** | 조건 걸기: `FILTER`와 값의 타입, `BIND` | SQL `WHERE` 조건에 해당하는 `FILTER`(숫자·날짜·문자열·언어)와 계산 열 `BIND`, 타입 불일치로 조용히 빠지는 행 | O1-7 | 완료 | `O18FilterAndBind.java` · `O18FilterAndBindTest.java` · `check.ps1` 통과 |
| **O1-9** | 묶고, 합치고, 없는 것 찾기: 집계 · `UNION` · 부정 | `GROUP BY`·`COUNT`·`HAVING`, `UNION`·`VALUES`, `FILTER NOT EXISTS`·`MINUS`로 "없는 것" 찾기 | O1-8 | 완료 | `O19AggregateUnionNegation.java` · `O19AggregateUnionNegationTest.java` · `check.ps1` 통과 |
| **O1-10** | 경로 연산자 · `ASK`/`CONSTRUCT` · 추론 그래프 질의 | `/`·`^`·`*`·`\|` 경로, 참/거짓 `ASK`와 새 그래프 `CONSTRUCT`, 원본 vs 추론 모델 질의 차이, 안전한 쿼리 조립 | O1-9 | 대기 | - |
| **O2-1** | Java/TS 상속과 다른 "다중 분류" 계층 | 한 개체가 동시에 `VIP고객`이자 `기업고객`이 되는 계층을 TBox/ABox `.ttl` 파일로 분리 | O1-6 | 완료 | `shopops_tbox.ttl` · `shopops_abox.ttl` · `O21MultiClassification.java` · `O21MultiClassificationTest.java` · `check.ps1` 통과 |
| **O2-2** | 검증이 아니라 추론: `domain`과 `range`의 반전 | DB 제약조건처럼 보이지만 실제로는 타입을 자동 추론하는 `domain`/`range`를 `RDFSModel`로 재현 | O2-1 | 완료 | `shopops_tbox.ttl` · `O22DomainRangeInference.java` · `O22DomainRangeInferenceTest.java` · `check.ps1` 통과 |
| **O2-3** | 없으면 틀린 것(DB/CWA) vs 아직 모르는 것(온톨로지/OWA) | 닫힌 세계(CWA)와 열린 세계(OWA) 차이를 담당 팀 미기재 서비스 예제로 비교 | O1-10 | 대기 | - |
| **O2-4** | 관계를 자동으로 늘려주는 OWL 규칙 (`Transitive` · `Inverse`) | 전이(`TransitiveProperty`)와 역관계(`inverseOf`)로 코드 없이 다중 홉·역방향 관계 확장 | O2-3 | 대기 | - |
| **O2-5** | 논리 충돌을 선언하는 OWL 규칙 (`Disjoint` · `Functional`) | 배타 클래스(`disjointWith`)와 단일값(`FunctionalProperty`)으로 논리 모순 재현·복구 | O2-4 | 대기 | - |
| **O3-1** | 추론기 돌려보기: 내가 넣은 사실 vs 추론된 사실 | Jena OWL 추론기로 자동 추론된 새 사실(diff)을 눈으로 확인하고 원본과 분리 저장 | O2-5 | 대기 | - |
| **O3-2** | 프롬프트 대신 결정론적 비즈니스 규칙 (`SPARQL CONSTRUCT` · 결정 테이블) | VIP 주문 위험 판정·팀 알림 규칙을 프롬프트 대신 재현 가능한 규칙과 발화 근거로 분리 | O3-1 | 대기 | - |
| **O3-3** | SHACL 첫 걸음: 필수 값(`minCount`)과 타입 검사하기 | `sh:NodeShape`·`sh:minCount`·`sh:datatype`으로 닫힌 세계 품질 규칙을 작성하고 리포트 해석 | O3-2 | 대기 | - |
| **O3-4** | 추론과 SHACL의 결합 순서 & 값 범위 제약 | `sh:class`·값 범위 제약 추가 및 "추론 전 검증 오탐"을 "추론 → 검증" 순서로 복구 | O3-3 | 대기 | - |
| **O3-5** | 추론이 망가지는 3가지 사고와 안전장치 | 순환 의존·추론 폭발·배타 모순을 재현하고 예산·순환·모순 차단기 구현 | O3-4 | 대기 | - |
| **O4-1** | SQL 테이블을 그래프로 바꾸는 설계서: R2RML 읽기 | `orders`/`services` 테이블 컬럼이 그래프 문장으로 바뀌는 R2RML 구조 해석 및 외래 키 IRI 연결 | O3-5 | 대기 | - |
| **O4-2** | SQLite 테이블 → RDF 자동 변환 파이프라인 | JDBC SQLite 행을 결정론적 IRI로 변환하고 공백·특수문자·NULL 안전 처리 후 SHACL 통과 | O4-1 | 대기 | - |
| **O4-3** | 데이터가 수정·삭제될 때: 낡은 사실 정리와 증분 갱신 | 단순 추가 시 남는 유령 데이터를 Jena `Dataset` named graph 단위 교체로 멱등 복구 | O4-2 | 대기 | - |
| **O5-1** | Java 온톨로지 코어를 표준 Python으로 옮기기 (문법 브릿지) | Java로 체화한 `record`·`Set`·`Map`·JDBC 패턴을 표준 Python(`dataclass`·`set`·`json`·`sqlite3`)으로 전환 | O4-3 | 대기 | - |
| **O5-2** | Apache Jena 개념을 Python `rdflib`·`owlrl`·`pyshacl`로 연결하기 | 이미 아는 Jena `Model`·`InfModel`·`ShaclValidator`를 Python 온톨로지 3종 라이브러리에 1:1 매핑 | O5-1 | 대기 | - |
| **O5-3** | OntoBricks 전체 그림: 4단계 Context Factory | Design(OWL) → Map(R2RML) → Reason/Validate → Serve 4단계 한 번에 조립 및 fail-closed 차단 | O5-2 | 대기 | - |
| **O5-4** | Unity Catalog · SQL Warehouse · Lakebase 역할 나누기 | 메타데이터·연산·그래프/감사 저장소 경계를 로컬 SQLite 어댑터와 빌드 롤백으로 모델링 | O5-3 | 대기 | - |
| **O5-5** | AI가 초안을 만들고 사람이 승인하는 거버넌스 & GitOps | 스키마 기반 LLM 초안 생성 → 자동 SHACL/diff 검증 → 승인 커밋 루프 구현 | O5-4 | 대기 | - |
| **O5-6** | 로컬 에뮬레이션과 Databricks App/DABs 배포·드리프트 복구 | 번들 설정 검증, Git 정본 vs 라이브 저장소 드리프트 감지 및 재동기화 | O5-5 | 대기 | - |
| **O6-1** | AI 에이전트가 그래프를 읽는 창구: OntoBricks 스타일 MCP 도구 | 도메인 탐색·영향도 순회·SHACL 점검(`check_entity_shacl_facets`) 도구화 | O5-6 | 대기 | - |
| **O6-2** | REST/GraphQL과 MCP가 같은 온톨로지 코어를 공유하기 | FastAPI와 FastMCP 어댑터가 중복 없이 동일한 `SemanticService` 호출 | O6-1 | 대기 | - |
| **O6-3** | 일반 문서 검색(Vector RAG) vs 온톨로지 근거 답변 | 다중 홉 질문 비교, 출처(provenance) 인용 강제와 근거 부족 시 기권(abstention) | O6-2 | 대기 | - |
| **O6-4** | 프롬프트 인젝션 방어·권한 경계·Golden 평가 게이트 | 쓰기 권한 분리, 인젝션 차단, Golden 질의 회귀 테스트로 운영 게이트 완성 | O6-3 | 대기 | - |

## 세부 기록

### O0-1. 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 (Java)

- 계획: DTO/테이블 대신 Java `record Triple`로 ShopOps 사실을 표현하고 1홉(`findTargets`)·2홉(`findTwoHopTargets`) 탐색을 직접 구현한 뒤, 문자열 관계 이름 오타의 조용한 실패를 `enum Relation`으로 복구한다.
- 관찰 증거: `com.shopops.ontology.Main` 실행으로 1홉(`주문-101 → 결제API`, `결제API → 결제팀`)과 2홉(`주문-101 → 결제팀`, `결제API → 데이터팀`) 탐색 결과를 확인하고 `O01JsonVsTripleTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: 관계를 단순 `String`으로 두면 `"결제서비스"` vs `"결제 서비스"` 오타 시 예외 없이 빈 리스트 `[]`가 반환되는 조용한 실패가 발생함 → `enum Relation`으로 관계 타입을 잠가 컴파일 시점에 오타를 차단하도록 복구.
- 배운 점: 고정된 스키마의 대량 정형 데이터는 DTO/RDB 테이블이 편하지만, 관계 종류가 계속 늘어나고 다중 홉으로 연결되는 영역은 `(주어, 관계, 목적어)` Triple 구조가 클래스 수정 없이 유연하게 확장된다. 단, 관계 어휘(Predicate)를 정해진 타입/표준으로 통제해야 오타로 인한 누락을 막을 수 있다.

### O0-2. 설계도(클래스/테이블) vs 실제 데이터(인스턴스/행) (Java)

- 계획: 설계도(TBox)와 실제 데이터(ABox)를 별도 `Set<Triple>`로 분리하고, 다단계 `SUBCLASS_OF` 계층 추론(`findAllTypes`)을 직접 구현한 뒤, 혼재 저장소 초기화 사고를 `OntologyStore`로 복구한다.
- 관찰 증거: `Main` 실행으로 `박지성 → [VIP고객, VVIP고객, 고객, 사용자]`, 혼재 초기화 시 `이영희 → [VVIP고객]`, 분리 저장소(`OntologyStore.replaceData`) 복구 후 `이영희 → [VIP고객, VVIP고객, 고객, 사용자]`를 확인하고 `O02SchemaVsDataTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: (1) 1단계 스트림 조회에서 부모 타입만 남고 직접 타입이 빠진 문제 → `Deque` 기반 BFS(`findAllTypes`)로 직접 타입과 모든 상위 타입을 함께 추론하도록 개선, (2) `tbox`와 `abox`를 한 `HashSet`에 섞고 `.clear()` 호출 시 설계도까지 삭제되어 추론이 깨진 문제 → `OntologyStore`에서 `Set.copyOf(tbox)`(불변)와 `new HashSet<>(abox)`(가변)로 분리 복구.
- 배운 점: TBox(Terminological Box, 개념·관계 설계도)와 ABox(Assertional Box, 실제 데이터)는 둘 다 Triple로 표현되지만 수명 주기가 다르다. TBox는 불변 설계도로 보호하고 ABox만 교체 가능하게 분리해야 데이터 재적재 시 추론 규칙이 손상되지 않는다.

### O1-1. Apache Jena 첫 걸음과 전역 ID(IRI)

- 계획: `O0`의 `Set<Triple>`을 Apache Jena `Model`·`Resource`·`Property`로 1:1 옮겨 개체 간 연결(스텝 1) → 집합 중복 방지·1홉 조회(스텝 2) → 네임스페이스 오타 연결 끊김 재현 및 상수/`setNsPrefix` 복구 + JUnit 테스트(스텝 3) 순서로 진행한다.
- 관찰 증거: `Main` 실행으로 `model.size() == 2`(중복 `addProperty` 재호출 후에도 유지), `listStatements(subject, property, (RDFNode) null)` 1홉 조회, `brokenCase: []` vs `goodCase: [shop:team/payment-team]`을 확인하고 `O11JenaAndGlobalIdTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: 네임스페이스에서 `#` 대신 `/` 오타(`...ns/service/payment-api`)를 넣었을 때 Jena는 예외를 내지 않고 별도 노드로 저장해 2홉 연결이 끊김(`[]`) → 공통 상수 `NS`로 IRI를 통일하고 `model.setNsPrefix("shop", NS)` + `model.shortForm(...)`으로 가독성 있는 `[shop:team/payment-team]` 출력으로 복구.
- 배운 점: Jena `Model`은 `O0`의 `Set<Triple>`과 동일한 집합 성질을 가지며, `Resource`·`Property`는 Java 패키지명처럼 네임스페이스(NS)를 붙인 전역 ID(IRI)로 충돌을 막는다. `setNsPrefix`는 저장 데이터를 바꾸는 것이 아니라 `shortForm`·Turtle 직렬화 등 사람이 읽을 때 쓰는 출력용 치환 별명이며, 연결 무결성을 지키려면 공통 `NS` 상수로 주소를 통일해야 한다.

### O1-2. 개체(`Resource`)와 값(`Literal` · 데이터 타입) 구분하기

- 계획: `O1-1` 개체 그래프에 한국어 이름(`createLiteral("결제 API", "ko")`)과 정수 가격(`createTypedLiteral("50000", XSDDatatype.XSDinteger)`)을 붙이고(스텝 1) → `RDFNode`의 `isURIResource()` vs `isLiteral()`로 개체와 값을 코드로 구분한 뒤(스텝 2) → 정수 `"1"` vs 문자열 `"1"` 중복 실패 재현·타입 상수 통일 복구와 `Literal` 주어 불가 경계를 JUnit 5로 검증한다(스텝 3).
- 관찰 증거: `Main` 실행으로 `"50000"^^xsd:integer`(`lang=`, `XMLSchema#integer`), `"결제 API"@ko`(`lang=ko`, `rdf:langString`), `[개체] shop:service/payment-api`, `[개체] shop:team/payment-team`, `fail tier size: 2`, `success tier size: 1`을 확인하고 `O12ResourceVsLiteralTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: (1) 같은 `hasTier`에 정수 `"1"`(`XSDDatatype.XSDinteger`)과 문자열 `"1"`(`createLiteral("1")`)을 섞어 넣으면 서로 다른 노드로 취급돼 중복 저장(`fail tier size: 2`) → `TIER_DATATYPE` 상수와 `addTier` 헬퍼로 타입을 통일해 1개로 유지(`success tier size: 1`), (2) `cleanModel`용 리소스를 실수로 기존 `model.createResource(...)`로 만들어 `cleanModel.size()`가 `0`이 된 현상을 겪으며 `Resource`가 자신을 만든 `Model`에 소속됨을 확인하고 `cleanModel.createResource(...)`로 복구.
- 배운 점: 개체(`Resource`, 전역 ID)는 문장의 주어와 목적어 모두 가능하지만 값(`Literal`, 언어 태그 또는 XSD 타입 포함)은 목적어만 가능하며 `asResource()` 변환 시 `ResourceRequiredException`으로 차단된다. 표기 문자열(lexical form)이 같더라도 데이터 타입이 다르면 다른 리터럴이므로 타입 상수로 일관성을 지켜야 중복을 막을 수 있다.

### O1-3. 그래프를 텍스트로 읽고 쓰기 (Turtle 직렬화 & 왕복 파싱)

- 계획: 같은 `Model`을 `RDFDataMgr.write`로 `RDFFormat.TURTLE`과 `RDFFormat.NTRIPLES` 두 포맷으로 출력해 비교(스텝 1) → `RDFParser.fromString(...).parse(...)`와 `isIsomorphicWith`로 두 포맷 왕복 동등성 확인(스텝 2) → `@prefix` 누락·`.strict(true)` 마침표 누락 `RiotException` 재현·복구 및 JUnit 5 테스트로 마무리(스텝 3).
- 관찰 증거: `Main` 실행으로 Turtle(`PREFIX`, `;`, `.`, 정수 축약) vs N-Triples(1줄 1트리플, `^^<...#integer>` 전체 표기) 출력, `Turtle 왕복 동등성: true`, `N-Triples 왕복 동등성: true`, `Undefined prefix: shop` 및 `.strict(true)`의 `Triples not terminated by DOT` 예외 후 `복구 후 문장 수: 1`을 확인하고 `O13TurtleSerializationTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: (1) `ByteArrayOutputStream` 버퍼를 재사용해 Turtle 뒤에 N-Triples가 이어 붙어 `Lang.NTRIPLES` 파서에서 `Got: [KEYWORD:PREFIX]` 예외 발생 → 포맷별 새 `ByteArrayOutputStream`과 독립된 빈 `Model`(`nTriplesReloaded`)로 분리해 거짓 합격(False Positive)까지 차단, (2) `@prefix` 누락 시 `Undefined prefix: shop`, `.strict(true)`에서 문장 끝 `.` 누락 시 `Triples not terminated by DOT` `RiotException` 재현 → `@prefix` 선언과 마침표 `.` 복구 후 정상 파싱(`size=1`).
- 배운 점: Turtle과 N-Triples는 텍스트 직렬화 포장지일 뿐이며 파싱 후 `Model` 안에는 포맷과 무관한 동일한 트리플 집합만 남는다. `@prefix` / `PREFIX` 선언은 `import`처럼 트리플 수에 포함되지 않고, Turtle에서 `;`는 같은 주어의 속성 이어쓰기·`.`은 문장 끝 마침표 역할을 한다(Jena 기본 파서는 EOF의 마침표 누락에 관대하므로 표준 검증 시 `.strict(true)`가 유용하다).

### O1-4. 이름 없는 임시 노드(Blank Node)의 함정과 고정 ID

- 계획: `model.createResource()`로 익명 런북 노드를 만들고 `isAnon()` 확인(스텝 1) → 임시 파일 저장·재로드 시 내부 ID(`getId()`)가 달라져 외부 참조가 끊기는 실패 재현(스텝 2) → 결정론적 전역 ID(`NS + "runbook/payment-api"`)로 복구 및 JUnit 테스트 검증(스텝 3) 순서로 진행한다.
- 관찰 증거: `Main` 실행으로 익명 노드의 `isAnon() == true`·`getURI() == null`·Turtle `[ ... ]` 직렬화, 임시 파일 왕복 후 `beforeId.equals(afterId) == false`·`foundByOldId == 0`, 고정 ID(`RUNBOOK_URI`) 복구 후 `isAnon() == false`·`statements size == 2`·제목 조회 성공을 확인하고 `@TempDir` 기반 `O14BlankNodeAndFixedIdTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: 익명 노드는 저장·재로드 시 임시 내부 ID(`AnonId`)가 새로 발급되어 저장 전 ID로 직접 조회하면 `0`건으로 참조가 끊김 → `model.createResource(NS + "runbook/payment-api")` 결정론적 전역 ID로 복구해 파일 왕복 후에도 동일 IRI로 바로 조회되도록 해결.
- 배운 점: 익명 노드(Blank Node)는 외부에서 다시 가리킬 필요 없는 1회성 구조(예: OWL 제약식 내부)에만 쓰고, 런북·서비스·주문처럼 DB·API·AI 에이전트가 출처로 재참조해야 하는 개체에는 반드시 결정론적 전역 ID(IRI)를 부여해야 한다.

### O1-5. SQL `SELECT/JOIN`과 비교하는 첫 그래프 질의(SPARQL 기본)

- 계획: Jena ARQ `QueryExecution`으로 1홉 SPARQL 조회(스텝 1) → 2홉 JOIN 패턴으로 주문→결제서비스→담당팀 조회(스텝 2) → `?servce` 변수 오타로 인한 조용한 실패 재현·복구 + JUnit 테스트(스텝 3) 순서로 진행한다.
- 관찰 증거: `Main` 실행으로 1홉(`order/101 -> payment-api`, `order/102 -> shipping-api`), 2홉 JOIN(`order/101 -> payment-team`, `order/102 -> logistics-team`, 2건), `?servce` 변수 오타 시 4건(데카르트 곱)을 확인하고 `O15SparqlBasicsTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: (1) 스텝 1에서 관계명 오타(`shop:usesSerice`) 시 예외 없이 0건 반환 → `shop:usesService`로 복구, (2) 스텝 2에서 `SELECT ?order ?team` 결과에 `row.getResource("service")` 호출 시 `NullPointerException` → 꺼낼 변수명을 파라미터(`firstVar`, `secondVar`)로 분리해 해결, (3) 스텝 3에서 `WHERE` 절 JOIN 변수 오타(`?servce`) 시 예외 없이 `CROSS JOIN`(2×2=4건, `order/101 -> logistics-team` 오매칭) 발생 → 검증된 상수 `ORDER_TEAM_SPARQL`과 JUnit 단언으로 복구.
- 배운 점: SPARQL은 `JOIN` 키워드 없이 `WHERE` 절의 같은 `?변수` 이름으로 패턴을 연결한다. 관계명이나 변수명에 오타가 나도 SQL처럼 문법 에러가 나지 않고 0건 또는 `CROSS JOIN`으로 조용히 망가지므로, 쿼리를 상수로 관리하고 회귀 테스트로 기대 건수·결과를 반드시 검증해야 한다.

### O1-6. 누락을 막는 `OPTIONAL`과 다중 홉 경로(`+`)

- 계획: 런북(`hasRunbook`) 없는 서비스가 필수 패턴(`INNER JOIN`)에서 누락되는 실패를 먼저 재현(스텝 1) → `OPTIONAL { ... }`과 `null` 안전 처리로 복구(스텝 2) → 3홉 의존 체인에 경로 연산자 `shop:dependsOn+`를 적용해 모든 간접 의존 대상을 조회하고 JUnit 테스트 검증(스텝 3) 순서로 진행한다.
- 관찰 증거: `Main` 실행으로 `requiredResult` 1건(`shipping-api` 누락), `optionalResult` 2건(`shipping-api -> NONE` 복구), `order/101` `dependsOn+` 3건(`payment-api`, `billing-api`, `order-pipeline`), `payment-api` `dependsOn+` 2건(`billing-api`, `order-pipeline`)을 확인하고 `O16OptionalAndPropertyPathTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: 런북이 없는 `shipping-api`가 필수 패턴(`INNER JOIN`)에서 결과 자체가 통째로 사라진 실패를 `OPTIONAL { ?service shop:hasRunbook ?runbook . }`과 `row.getResource("runbook") != null` 분기 처리로 복구.
- 배운 점: SPARQL의 `OPTIONAL`은 SQL `LEFT JOIN`에 대응해 누락을 막고, 경로 연산자 `+`(`shop:dependsOn+`)는 지정한 관계(`dependsOn`)만 1홉 이상 끝까지 따라가며 중간 노드와 끝 노드를 모두 수집한다(`ownedBy`·`hasRunbook` 같은 다른 관계는 타지 않음). 슬래시(`/`)가 든 리소스 주소는 SPARQL 쿼리에서 `<전체URI>` 꺾쇠 표기를 사용한다.

### O1-7. SPARQL은 어떻게 답을 찾나: 트리플 패턴 매칭과 결과 표

- 계획: 헬퍼(`Lab.loadShopOps`·`Lab.show`)로 전체 그래프를 읽어 `?s ?p ?o` 결과 표와 그래프 문장의 대응 확인(스텝 1) → 주어·관계·목적어 자리별 변수로 세 가지 질문(스텝 2) → 패턴을 한 줄씩 늘리며 행 수 변화 관찰과 `;`·`,`·`a` 축약(스텝 3) → `DISTINCT`·`ORDER BY`·`LIMIT`/`OFFSET`과 다중 분류 중복 행 실패·복구 + JUnit(스텝 4). 준비: fixture `shopops_sparql.ttl`, 공용 헬퍼 `support/Lab.java`, 빈 골격 `O17SparqlPatternMatching.java`.
- 관찰 증거: `Main` 실행으로 `?s ?p ?o` 97행 = `model.size()` 97, 주어·관계·목적어 고정 8·4·2행, 패턴을 한 줄씩 늘릴 때 4→4→3→4행(`;` 축약 후에도 4행), 다중 분류 고객 `SEGMENT_DUP` 3행(minsu 2번) → `SEGMENT_DISTINCT` 2행, 주문일 정렬 없음(104·103·102·101) vs `ORDER BY DESC` 최신순(104·102·101·103) → `LIMIT 2`(104·102) → `OFFSET 2`(101·103)를 확인하고 `O17SparqlPatternMatchingTest`(5건) 및 `scripts/check.sh` 통과.
- 실패와 복구: 다중 분류(`VipCustomer`·`EnterpriseCustomer`) 고객 `minsu`가 투영에서 `?type`이 버려지며 2행으로 중복된 실패를 `SELECT DISTINCT ?customer`로 복구. 쿼리에 `PREFIX shop:`을 빼먹어 `Unresolved prefixed name` 파싱 에러를 겪고 선언 추가로 복구(출력 표의 `shop:`은 `Lab.show` 표시용일 뿐 쿼리 해석에는 쓰이지 않음).
- 배운 점: `WHERE`의 각 줄은 빈칸 뚫린 문장 틀이고, 엔진은 그래프에 **글자 그대로 적힌** 문장과 짝을 맞춰 행을 만든다(짝 0개면 탈락, N개면 N행, 같은 변수 = JOIN). 변수는 주어·관계·목적어 어느 자리든 올 수 있다. 엔진 처리 순서는 `WHERE → ORDER BY → SELECT 투영 → DISTINCT → OFFSET → LIMIT`이며, 중복은 대개 투영에서 열을 버릴 때 생긴다. `ORDER BY` 없는 행 순서는 보장되지 않으므로 `LIMIT`은 정렬과 짝으로 쓴다. 원본에 없는 "당연한 사실"(`Customer subClassOf Customer`, `minsu a Customer`)은 짝이 안 되며, `*` 경로나 RDFS 추론 모델로 메울 수 있다(추론 모델에서는 같은 쿼리가 6행).

### O1-8. 조건 걸기: `FILTER`와 값의 타입, `BIND`

- 계획: 숫자·날짜 비교 `FILTER`와 `&&`·`||`(스텝 1) → `lang()`·`CONTAINS`·`STR()`로 문자열·언어 조건(스텝 2) → `BIND`·`IF`로 금액 구간 라벨 계산 열(스텝 3) → 문자열 금액 `"25000"`(order103)이 숫자 `FILTER`에서 조용히 빠지는 실패 재현·`datatype()`·`xsd:integer()` 복구 + JUnit(스텝 4). 준비: 빈 골격 `O18FilterAndBind.java`, fixture는 `shopops_sparql.ttl` 재사용.
- 관찰 증거: `Main` 실행으로 금액 10만 이상 2행·12월 이후 3행·`&&` 결합 2행, 라벨 전체 17행 → `lang` ko 14행, `CONTAINS "API"` 5행(영어 라벨·매뉴얼 포함), IRI에 `CONTAINS` 0행 → `STR()` 3행, `BIND(IF())` 등급 4행(order103만 빈칸) → 고액 2행을 확인하고 `O18FilterAndBindTest`(6건) 및 `scripts/check.ps1` 통과.
- 실패와 복구: ① 패턴에 없는 변수(`?amount`·`?orderData`)와 날짜 vs 숫자 비교로 예외 없이 0행 → 필요한 값을 패턴에서 각각 다른 변수로 꺼내 복구. ② `FILTER(A) && FILTER(B)`는 `QueryParseException` → `FILTER(A && B)`로 복구. ③ 문자열 금액 `"25000"`(order103)이 `?amount < 100000`에서 누락(1행) → `datatype()`으로 `xsd:string` 확인 → `xsd:integer(?amount)` 변환으로 2행 복구. 데이터를 `25000`으로 고치면 변환 없이도 `LOW_RAW` 2행·`GRADE` `"일반"`이 됨을 확인하고, 실패 재현용으로 fixture는 `"25000"`으로 되돌림.
- 배운 점: 패턴은 값을 꺼내 행을 만들고 `FILTER`는 그 행을 판정만 한다. SPARQL은 문자열을 숫자로 자동 변환하지 않으며, 비교 오류가 나면 `FILTER`는 행을 버리고(false와 구별 불가) `BIND`는 행을 남기고 칸만 비운다. `CONTAINS`는 글자, `lang()`은 언어 태그, `datatype()`은 타입을 보며 IRI는 `STR()`로 바꿔야 글자 검색이 된다. RDF는 저장할 때 타입을 검사하지 않고 `rdfs:range`도 검증이 아니라 추론이므로, 원인은 데이터에서 고치는 것이 기본이고 쿼리 변환은 못 고치는 외부 데이터용이다(입구 검사는 O3-3 SHACL). "무엇인가"는 이름 글자가 아니라 타입 패턴으로 묻는다.

### O1-9. 묶고, 합치고, 없는 것 찾기: 집계 · `UNION` · 부정

- 계획: `GROUP BY`·`COUNT`로 팀별 서비스 수(스텝 1-a) → `SUM`·`HAVING`으로 고객별 주문 합계와 그룹 조건(스텝 1-b) → `UNION`·`VALUES`(스텝 2) → 런북 없는 서비스를 `FILTER NOT EXISTS`·`MINUS`·`OPTIONAL`+`!BOUND` 세 방법 비교(스텝 3) → `COUNT(*)` vs `COUNT(?runbook)` 조용한 실패·그룹 밖 변수 `QueryParseException` 재현·복구 + JUnit(스텝 4).
- 관찰 증거: `SERVICE_COUNT` 3행(teamPay 2, teamData 1, teamLogistics 1), `SERVICE_COUNT_HAVING` 1행(teamPay 2), `CUSTOMER_TOTAL` 3행(minsu 빈칸, younghee 320000, jisoo 89000), `ASSET_UNION` 4행(billingApi·ordersPipe·paymentApi·shippingApi), `CUSTOMER_VALUES` 4행(고객 2명 × 라벨 ko/en), "런북 없는 서비스" 세 방법 모두 2행(billingApi·shippingApi), `RUNBOOK_COUNT_WRONG` 3행 모두 1 → `RUNBOOK_COUNT_GROUP_MIX_FIXED` paymentApi 1 / billingApi 0 / shippingApi 0, 에러 쿼리 `QueryParseException: Non-group key variable in SELECT: ?team`. `O19AggregateUnionNegationTest`(6건) 및 `scripts/check.ps1` 통과.
- 실패와 복구: ① `CUSTOMER_TOTAL`에서 `minsu` 합계가 `190000`이 아니라 빈칸 — 주문 103 금액이 문자열 `"25000"`이라 `SUM` 오류 → 행은 남고 칸만 빔(조용한 실패). ② `SELECT ?service ?team ... GROUP BY ?service` 실행 시 `QueryParseException: Non-group key variable in SELECT: ?team`(시끄러운 실패) → `GROUP BY ?service ?team`으로 그룹 키에 `?team` 추가해 복구. ③ `OPTIONAL` 뒤 `COUNT(*)`는 런북 없는 서비스도 1로 세는 조용한 실패 → `COUNT(?runbook)`으로 0/0/1 복구.
- 배운 점: 평가 순서는 `WHERE → FILTER → BIND → GROUP BY → HAVING → SELECT(집계) → ORDER BY → DISTINCT → OFFSET/LIMIT`이며, `BIND`는 그룹 전(행 단위), 집계·`SELECT AS`는 그룹 후(그룹 단위)라 집계 함수는 `BIND`에 못 쓴다. `GROUP BY`는 결과 행의 단위를 그룹 1개로 바꾸고, 그룹 키에 없는 변수를 SELECT하면 파싱 단계에서 막힌다(시끄러운 실패). `COUNT(*)`는 빈 칸이 있어도 행을 세고 `COUNT(?var)`는 값이 결합된 행만 센다(SQL `COUNT(*)` vs `COUNT(col)`과 같음). `;`는 같은 주어로 두 속성을 이어 쓰는 AND이고 목적어 OR는 `,`, 패턴 OR는 `UNION`. `VALUES`는 SQL `IN` 자리이며, 패턴이 여러 매칭(라벨 ko/en)을 만들면 행도 매칭 수만큼 나온다. `BOUND(expr)`은 값이 결합되었는지만 보고(값이 `false`여도 true), `!BOUND`는 `OPTIONAL`의 빈 칸 검사, `MINUS`는 공유 변수 기준 집합 차, `FILTER NOT EXISTS`는 행별 존재 시험이다.

### O1-10. 경로 연산자 · `ASK`/`CONSTRUCT` · 추론 그래프 질의

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-1. Java/TS 상속과 다른 "다중 분류" 계층

- 계획: `shopops_tbox.ttl`에 `a`와 `rdfs:subClassOf`로 클래스 계층을 작성·로드(스텝 1) → `shopops_abox.ttl`에 한 개체가 2개 클래스에 동시에 속하는 다중 분류를 넣고 TBox·ABox를 따로 로드해 합치기(스텝 2) → TBox·ABox 혼재 파일 교체 시 설계도 유실 실패 재현 및 분리 로드로 복구 + JUnit 테스트(스텝 3) 순서로 진행한다.
- 관찰 증거: `Main` 실행으로 `tbox(13)` + `abox(6)` = `combined(19)`, 다중 분류(`minsu -> [EnterpriseCustomer, VipCustomer]`, `paymentApi -> [CriticalAsset, Service]`), 혼재 교체 시 `subClassOf == 0` vs 분리 교체 시 `subClassOf == 5`·`younghee -> [VipCustomer]`·`minsu -> []`를 확인하고 `O21MultiClassificationTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: (1) `shopops_tbox.ttl`에서 `@prefix rdfs:` 누락(`Undefined prefix`) 및 `https://` 오타로 `RDFS.subClassOf` 조회가 `[]`이 된 실패 → W3C 표준 `http://www.w3.org/2000/01/rdf-schema#`로 복구, (2) `shopops_abox.ttl`과 `NS`의 `http://` vs `tbox`의 `https://` 불일치 → 우리 도메인 `shop:` 전체를 `https://shopops.example/ns#`로 통일, (3) TBox·ABox 혼재 모델 `removeAll()` 교체 시 `subClassOf` 0건으로 설계도 유실 → 불변 TBox + 교체 가능한 ABox 분리 후 `ModelFactory.createUnion(tbox, newAbox)` 스냅샷 교체로 복구.
- 배운 점: 온톨로지에서는 한 개체가 여러 클래스에 동시에 속하는 다중 분류(`a :VipCustomer, :EnterpriseCustomer`)가 자연스럽다. W3C 표준 네임스페이스(`rdf`/`rdfs`/`owl`/`xsd`)는 항상 `http://`를 쓰며, 설계도(TBox)와 실제 데이터(ABox)는 둘 다 Triple이므로 파일·그래프 저장소를 물리적으로 분리해야 매일 ABox 배치 교체 시 TBox가 손상되지 않는다.

### O2-2. 검증이 아니라 추론: `domain`과 `range`의 반전

- 계획: `shopops_tbox.ttl`에 `dependsOn`·`ownedBy`·`hasTier` 속성의 `domain`/`range` 선언(스텝 1) → Jena `ModelFactory.createRDFSModel(tbox, abox)`로 `OwnerTeam`에 `dependsOn`을 연결했을 때 에러 대신 `Service`로 자동 분류되는 반전 확인(스텝 2) → 범용 속성 `ownedBy`의 `domain`을 `Service`로 좁게 선언해 `DataPipeline`이 `Service`로 오분류되는 실패 재현 및 `Asset`으로 복구 + JUnit 테스트(스텝 3) 순서로 진행한다.
- 관찰 증거: `Main` 실행으로 `tbox(22)`(`domain` 3, `range` 3), `minsu`의 상위 클래스 `Customer` 자동 추론, `teamPay`가 `dependsOn` 연결 시 에러 없이 `[Asset, OwnerTeam, Service]`로 자동 분류됨, 좁은 `domain`에서 `ordersPipe`가 `[Asset, DataPipeline, Service]`로 오분류되고 `Asset` 복구 시 `[Asset, DataPipeline]`으로 정리됨을 확인하고 `O22DomainRangeInferenceTest` 및 `scripts/check.ps1` 통과.
- 실패와 복구: (1) 스텝 1에서 Turtle 문장 끝 `.` 누락(`Triples not terminated by DOT`) 및 `shopService` 콜론 누락·`http://` 혼동 → 문법 수정 및 `https://shopops.example/ns#` 통일로 복구, (2) 스텝 3에서 `ownedBy`의 `domain`을 `Service`로 좁게 선언해 `DataPipeline`이 `Service`로 오분류되는 실패 → 공통 상위 클래스 `Asset`으로 `domain`을 넓혀 복구.
- 배운 점: `rdfs:domain`/`rdfs:range`는 RDB의 `FK`/`CHECK`처럼 잘못된 입력을 막는 검증기가 아니라, 해당 속성을 쓴 개체에 새 타입을 자동으로 붙여 주는 추론 규칙이다. 범용 속성에 `domain`을 너무 좁게 걸면 정상 데이터까지 엉뚱한 클래스로 오분류되어 후속 SPARQL 질의와 AI 에이전트 응답을 오염시킨다.

### O2-3. 없으면 틀린 것(DB/CWA) vs 아직 모르는 것(온톨로지/OWA)

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-4. 관계를 자동으로 늘려주는 OWL 규칙 (`Transitive` · `Inverse`)

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-5. 논리 충돌을 선언하는 OWL 규칙 (`Disjoint` · `Functional`)

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-1. 추론기 돌려보기: 내가 넣은 사실 vs 추론된 사실

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-2. 프롬프트 대신 결정론적 비즈니스 규칙 (`SPARQL CONSTRUCT` · 결정 테이블)

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-3. SHACL 첫 걸음: 필수 값(`minCount`)과 타입 검사하기

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-4. 추론과 SHACL의 결합 순서 & 값 범위 제약

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-5. 추론이 망가지는 3가지 사고와 안전장치

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O4-1. SQL 테이블을 그래프로 바꾸는 설계서: R2RML 읽기

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O4-2. SQLite 테이블 → RDF 자동 변환 파이프라인

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O4-3. 데이터가 수정·삭제될 때: 낡은 사실 정리와 증분 갱신

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-1. Java 온톨로지 코어를 표준 Python으로 옮기기 (문법 브릿지)

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-2. Apache Jena 개념을 Python `rdflib`·`owlrl`·`pyshacl`로 연결하기

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-3. OntoBricks 전체 그림: 4단계 Context Factory

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-4. Unity Catalog · SQL Warehouse · Lakebase 역할 나누기

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-5. AI가 초안을 만들고 사람이 승인하는 거버넌스 & GitOps

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-6. 로컬 에뮬레이션과 Databricks App/DABs 배포·드리프트 복구

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-1. AI 에이전트가 그래프를 읽는 창구: OntoBricks 스타일 MCP 도구

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-2. REST/GraphQL과 MCP가 같은 온톨로지 코어를 공유하기

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-3. 일반 문서 검색(Vector RAG) vs 온톨로지 근거 답변

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-4. 프롬프트 인젝션 방어·권한 경계·Golden 평가 게이트

- 계획:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

## 진행 규칙

한 번에 한 소단원, 그 안에서도 `CURRICULUM.md`의 `스텝 분해`에 따라 한 턴에 새 스텝은 최대 1개씩 진행한다(한 스텝이 여러 턴에 걸쳐도 되고, 무거우면 `2-a`·`2-b`로 쪼갠다). 커밋은 준비·스텝 종료·완료 시점마다 1개씩, 학습 코드와 진도 기록을 함께 담아 푸시하며, 스텝 종료 커밋은 학습자가 `다음`이라고 한 뒤에 한다. 소단원을 완료하면 관찰 증거와 실패·복구 기록을 남기고 `./scripts/check.sh`(또는 `./scripts/check.ps1`)를 통과시킨다. 사용자가 `넘어가자`고 요청하기 전에는 다음 단원을 시작하지 않는다. 세부 규칙은 `AGENTS.md`가 정본이다.
