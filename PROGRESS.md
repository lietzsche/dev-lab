# AX Ontology & OntoBricks 학습 진행 상황

## 현재

- 프로젝트: AX Ontology & OntoBricks Lab (`learn/ax-ontology`)
- 단계: O0-4. 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 (Java-first)
- 상태: 진행 중
- 다음 액션: `java-lab/`에서 `O0-4` 미션 1(주문 데이터를 3요소 Triple `record`로 표현) → 미션 2(1홉·2홉 연결 탐색) → 미션 3(관계 이름 오타 조용한 실패 재현·복구)을 Java로 직접 작성·실행한다.

## 커리큘럼 조정 기록

- 2026-12-08 (1차): 초기 `O1-1` 프로토타입 이후, **"아는 것 → 모르는 것" 순서 + 3단계 완만한 실습** 원칙과 `ShopOps` 도메인, `O0` 워밍업을 도입했다.
- 2026-12-08 (2차): 이전 `O0-1`(JSON vs Triple 첫 만남)을 먼저 경험한 뒤, 온톨로지 실습에 자주 쓰이는 Python 문법(`set`, comprehension, `json`, `dataclass`, `with`, `sqlite3`)을 먼저 가볍게 복습하고 온톨로지를 처음부터 다시 밟는 편이 훨씬 매끄럽다는 요청에 따라 **`O0-1`~`O0-3`에 Python 최소 문법 복습 3소단원**을 배치하고 총 7단계 27소단원(`O0-1`~`O6-4`)으로 정비했다. ([PYTHON_CHEATSHEET.md](PYTHON_CHEATSHEET.md) 추가)
  - 이전 탐색 기록 보존: JSON과 3요소 트리플 비교, 2단계 연결(`주문-101 → 결제서비스 → 결제팀`), 오타 관계 빈 결과 확인을 완료한 경험이 있으며 `O0-4`에서 깔끔하게 재정리한다.
- 2026-12-10 (3차): 가장 익숙한 **Java 17 (`java-lab/`, Maven)**로 온톨로지 핵심 개념(`O0-4`~`O4`)을 처음부터 직접 코딩하며 언어 장벽 없이 먼저 체화하고, 개념이 잡힌 뒤 `O0-3` 및 `O5~O6`에서 **Python**으로 옮기며 Python 문법·OntoBricks 생태계를 익히는 **Java-first → Python 전환** 방식으로 확정했다. (`O0-3`은 Python 전환 시점까지 `대기`로 두고 `O0-4`부터 Java로 진행)

## 체크포인트 지도

- **O0~O1**: 기초 워밍업 & 표준 그래프(RDF · 전역 ID · SPARQL)
- **O2~O3**: 설계도·추론·품질 검사(OWL · OWA/CWA · OWL 2 RL · 규칙 · SHACL)
- **O4~O5**: R2RML & OntoBricks Context Factory 실전
- **O6**: AX 에이전트 · MCP · API 통합

## 소단원 진도표

| ID | 소단원 | 목표 | 선행 | 상태 | 완료 증거 |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **O0-1** | Python 컬렉션 4종(`list`·`tuple`·`set`·`dict`)과 튜플 언패킹 | JS/TS·Java와 비교해 `{}` vs `set()`, `.add()` vs `.append()`, 튜플 꺼내기 복습 | - | 완료 | `o0_1_python_collections.py` · `test_o0_1_python_collections.py` · `check.ps1` 통과 |
| **O0-2** | Python Comprehension · `sorted()` · 집합 연산(`-`, `&`, `\|`) | `.filter().map()` 대체 문법, 일반 `for`와 차이, 추론 diff용 집합 연산 복습 | O0-1 | 완료 | `o0_2_comprehension_and_sets.py` · `test_o0_2_comprehension_and_sets.py` · `check.ps1` 통과 |
| **O0-3** | Python `json` · `dataclass` · `with` · `sqlite3` 최소 패턴 | `dumps`/`loads`, `frozen=True` 값 객체, `with` 자원 정리와 메모리 SQLite 복습 | O0-2 | 대기 | - |
| **O0-4** | 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 | 익숙한 주문 JSON과 SQL 테이블을 3요소 문장(주어-관계-목적어)으로 바꿔 비교 | O0-3 | 진행 중 | - |
| **O0-5** | 설계도(클래스/테이블) vs 실제 데이터(인스턴스/행) | Java/TS 클래스·DB 스키마와 데이터 행의 분리를 온톨로지(TBox/ABox)로 연결 | O0-4 | 대기 | - |
| **O1-1** | 왜 단순 문자열 대신 "전역 ID"와 "값 타입"이 필요할까? | 이름 충돌과 숫자/문자 혼동을 본 뒤 `rdflib`의 IRI(`URIRef`)와 `Literal`로 해결 | O0-5 | 대기 | - |
| **O1-2** | 같은 그래프를 파일로 저장하기: Turtle과 익명 노드 | JSON처럼 읽기 쉬운 Turtle 포맷 관찰과 Blank Node(익명 노드) 함정 체험 | O1-1 | 대기 | - |
| **O1-3** | SQL JOIN과 비교하며 배우는 그래프 질의(SPARQL) | 1홉 패턴 조회 → 누락 방지 `OPTIONAL` → 다중 홉 경로 `+` 비교 | O1-2 | 대기 | - |
| **O2-1** | Java/TS 상속과 다른 "다중 분류" 계층 | 한 개체가 동시에 `VIP고객`이자 `기업고객`이 되는 계층을 TBox 파일로 분리 | O1-3 | 대기 | - |
| **O2-2** | 검증이 아니라 추론: `domain`과 `range`의 반전 | DB 제약조건처럼 보이지만 실제로는 타입을 자동 추론하는 `domain`/`range` 재현 | O2-1 | 대기 | - |
| **O2-3** | 없으면 틀린 것(DB) vs 아직 모르는 것(온톨로지) | 닫힌 세계(CWA)와 열린 세계(OWA) 차이를 주문·담당자 예제로 비교 | O2-2 | 대기 | - |
| **O2-4** | 코드 없이 관계를 넓히는 4가지 OWL 규칙 | 전이(`Transitive`), 역관계(`Inverse`), 배타(`Disjoint`), 단일값(`Functional`) | O2-3 | 대기 | - |
| **O3-1** | 추론기(`owlrl`) 돌려보기: 내가 넣은 사실 vs 추론된 사실 | `owlrl`로 자동 추론된 새 사실(diff)을 눈으로 확인하고 원본과 분리 저장 | O2-4 | 대기 | - |
| **O3-2** | 프롬프트 대신 결정론적 비즈니스 규칙(SWRL 스타일) | VIP 주문 위험 판정·팀 알림 규칙을 프롬프트 대신 재현 가능한 규칙으로 분리 | O3-1 | 대기 | - |
| **O3-3** | 진짜 데이터 검증기 SHACL(`pyshacl`) | DB `NOT NULL`/체크 제약처럼 필수 속성·값 범위를 Shape로 검사하고 리포트 해석 | O3-2 | 대기 | - |
| **O3-4** | 추론이 망가지는 3가지 사고와 안전장치 | 순환 의존·추론 폭발·모순 공리를 재현하고 예산·순환·모순 차단기 구현 | O3-3 | 대기 | - |
| **O4-1** | SQL 테이블을 그래프로 바꾸는 설계서: R2RML 읽기 | `orders`/`services` 테이블 컬럼이 그래프 문장으로 바뀌는 R2RML 구조 해석 | O3-4 | 대기 | - |
| **O4-2** | SQLite 테이블 → RDF 자동 변환 파이프라인 | 테이블 행을 결정론적 IRI로 변환하고 공백·특수문자·NULL 안전 처리 | O4-1 | 대기 | - |
| **O4-3** | 데이터가 수정·삭제될 때: 낡은 사실 정리와 증분 갱신 | 단순 추가 시 남는 유령 데이터를 named graph 단위 교체로 멱등 복구 | O4-2 | 대기 | - |
| **O5-1** | OntoBricks 전체 그림: 4단계 Context Factory | Design(OWL) → Map(R2RML) → Reason/Validate → Serve 4단계 한 번에 조립 | O4-3 | 대기 | - |
| **O5-2** | Unity Catalog · SQL Warehouse · Lakebase 역할 나누기 | 메타데이터·연산·그래프/감사 저장소 경계를 로컬 SQLite 어댑터로 모델링 | O5-1 | 대기 | - |
| **O5-3** | AI가 초안을 만들고 사람이 승인하는 거버넌스 & GitOps | 스키마 기반 LLM 초안 생성 → 자동 SHACL/diff 검증 → 승인 커밋 루프 구현 | O5-2 | 대기 | - |
| **O5-4** | 로컬 에뮬레이션과 Databricks App/DABs 배포·드리프트 복구 | 번들 설정 검증, Git 정본 vs 라이브 저장소 드리프트 감지 및 재동기화 | O5-3 | 대기 | - |
| **O6-1** | AI 에이전트가 그래프를 읽는 창구: OntoBricks 스타일 MCP 도구 | 도메인 탐색·영향도 순회·SHACL 점검(`check_entity_shacl_facets`) 도구화 | O5-4 | 대기 | - |
| **O6-2** | REST/GraphQL과 MCP가 같은 온톨로지 코어를 공유하기 | FastAPI와 FastMCP 어댑터가 중복 없이 동일한 `SemanticService` 호출 | O6-1 | 대기 | - |
| **O6-3** | 일반 문서 검색(Vector RAG) vs 온톨로지 근거 답변 | 다중 홉 질문 비교, 출처(provenance) 인용 강제와 근거 부족 시 기권(abstention) | O6-2 | 대기 | - |
| **O6-4** | 프롬프트 인젝션 방어·권한 경계·Golden 평가 게이트 | 쓰기 권한 분리, 인젝션 차단, Golden 질의 회귀 테스트로 운영 게이트 완성 | O6-3 | 대기 | - |

## 세부 기록

### O0-1. Python 컬렉션 4종(`list`·`tuple`·`set`·`dict`)과 튜플 언패킹

- 계획: JS/TS·Java와 비교해 `list`·`tuple`·`set`·`dict` 및 튜플 언패킹 최소 예제를 실행·관찰하고, 1~2줄 수정과 `set` 대표 실패 2종을 재현·복구한 뒤 `collect_relations()` 함수를 구현한다.
- 예측: (1) 중복 `"결제"`를 넣은 `set` 길이는 `2`, (2) 없는 키 `order.get('coupon')`은 에러 없이 `None`, (3) `{}`는 `dict` 타입, (4) `set("결제", "VIP")`는 성공할 것으로 예상.
- 관찰 증거: `python -m ontology_lab` 실행으로 4종 컬렉션 타입·중복 제거(`len=3`)·`dict.get()`(`None`/`결제완료`)·튜플 언패킹·`collect_relations()` 출력(`['결제 서비스', '주문했다', '포함한다']`)을 확인하고 `scripts/check.ps1` 및 `unittest` 통과.
- 실패와 복구: (1) `{}`에 `.add()` 호출 시 `AttributeError: 'dict' object has no attribute 'add'` → `set()`으로 복구, (2) `set("결제", "VIP")` 호출 시 `TypeError: set expected at most 1 argument, got 2` → `{"결제", "VIP"}`로 복구, (3) `for relation, _, _ in facts:`에서 1번째 칸(주어)이 뽑힌 실수 → `for _, relation, _ in facts:`로 2번째 칸(관계) 추출 복구.
- 배운 점: `{}`는 빈 `dict`, `{"a", "b"}`는 `set`, 빈 `set`은 반드시 `set()`을 쓰며 `set(...)` 생성자는 iterable 1개만 받는다. 3요소 튜플 `(주어, 관계, 목적어)` 언패킹 시 안 쓰는 자리는 `_`로 생략하되 위치 순서를 정확히 맞춰야 한다.

### O0-2. Python Comprehension · `sorted()` · 집합 연산(`-`, `&`, `|`)

- 계획: 일반 `for+if`와 list comprehension을 비교하고, `sorted()` 반환 타입과 `set` 집합 연산(`-`, `&`, `|`)을 관찰한 뒤 대표 실패 2종을 재현·복구하고 `find_objects()`·`find_added_facts()` 함수를 구현한다.
- 예측: (1) `sorted(tags)` 결과는 `set`일 것으로 예상, (2) `after - before`는 `after`에만 있고 `before`에 없는 항목, (3) 일반 `for ... if:`는 불가, (4) 정렬 없는 `set`은 순서가 달라 비교가 불안정.
- 관찰 증거: `python -m ontology_lab`으로 `주문-102` 상품 조회(`['모니터', '키보드']`), `sorted(tags)` 타입 변환(`set` → `list`), `after - before` 2건(`['주문-101->알림팀', '주문-101->정산DB']`), `find_objects()`·`find_added_facts()` 출력을 확인하고 `scripts/check.ps1` 및 `unittest` 통과.
- 실패와 복구: (1) 일반 `for` 문 뒤에 `if`를 붙인 코드 컴파일 시 `SyntaxError: invalid syntax` → `if`를 다음 줄로 들여쓰거나 `[o for ... if ...]` comprehension으로 복구, (2) `PYTHONHASHSEED` 변경 시 `list(tags)` 순서가 실행마다 달라짐(`['빠른배송', '결제', 'VIP']` vs `['VIP', '결제', '빠른배송']`) → `sorted(tags)`로 결정론적 `list` 복구.
- 배운 점: `sorted()`는 `set` 같은 비순서 컬렉션을 받아도 항상 정렬된 새 `list`를 돌려준다. `for ... if ...` 한 줄 필터는 comprehension 전용이며, 추론 전후 비교(`after - before`)와 결정론적 테스트 출력을 위해 `set` 차집합과 `sorted()` 조합이 필수다.

### O0-3. Python `json` · `dataclass` · `with` · `sqlite3` 최소 패턴

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O0-4. 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O0-5. 설계도(클래스/테이블) vs 실제 데이터(인스턴스/행)

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O1-1. 왜 단순 문자열 대신 "전역 ID"와 "값 타입"이 필요할까?

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O1-2. 같은 그래프를 파일로 저장하기: Turtle과 익명 노드

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O1-3. SQL JOIN과 비교하며 배우는 그래프 질의(SPARQL)

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-1. Java/TS 상속과 다른 "다중 분류" 계층

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-2. 검증이 아니라 추론: `domain`과 `range`의 반전

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-3. 없으면 틀린 것(DB) vs 아직 모르는 것(온톨로지)

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O2-4. 코드 없이 관계를 넓히는 4가지 OWL 규칙

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-1. 추론기(`owlrl`) 돌려보기: 내가 넣은 사실 vs 추론된 사실

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-2. 프롬프트 대신 결정론적 비즈니스 규칙(SWRL 스타일)

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-3. 진짜 데이터 검증기 SHACL(`pyshacl`)

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O3-4. 추론이 망가지는 3가지 사고와 안전장치

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O4-1. SQL 테이블을 그래프로 바꾸는 설계서: R2RML 읽기

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O4-2. SQLite 테이블 → RDF 자동 변환 파이프라인

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O4-3. 데이터가 수정·삭제될 때: 낡은 사실 정리와 증분 갱신

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-1. OntoBricks 전체 그림: 4단계 Context Factory

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-2. Unity Catalog · SQL Warehouse · Lakebase 역할 나누기

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-3. AI가 초안을 만들고 사람이 승인하는 거버넌스 & GitOps

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O5-4. 로컬 에뮬레이션과 Databricks App/DABs 배포·드리프트 복구

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-1. AI 에이전트가 그래프를 읽는 창구: OntoBricks 스타일 MCP 도구

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-2. REST/GraphQL과 MCP가 같은 온톨로지 코어를 공유하기

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-3. 일반 문서 검색(Vector RAG) vs 온톨로지 근거 답변

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

### O6-4. 프롬프트 인젝션 방어·권한 경계·Golden 평가 게이트

- 계획:
- 예측:
- 관찰 증거:
- 실패와 복구:
- 배운 점:

## 진행 규칙

한 번에 한 소단원만 진행한다. 소단원을 완료하면 관찰 증거와 실패·복구 기록을 남기고 `./scripts/check.sh`(또는 `./scripts/check.ps1`)를 통과한 뒤 역할별로 잘게 쪼개 커밋·푸시한다. 사용자가 `넘어가자`고 요청하기 전에는 다음 단원을 시작하지 않는다.
