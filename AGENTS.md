# AX Ontology & OntoBricks Lab AI 페어 학습 지침

## 문서와 진도

- 작업을 시작하기 전에 루트의 `README.md`, `CURRICULUM.md`, `PROGRESS.md`를 확인한다. 현재 위치, 현재 스텝, 다음 할 일은 `PROGRESS.md`의 `## 현재` 섹션이 정본이다.
- 새 머신이나 새 클론에서는 먼저 환경 준비 스크립트를 실행한다: Linux·macOS·WSL은 `./scripts/setup.sh`, Windows는 `powershell -ExecutionPolicy Bypass -File scripts/setup.ps1` (JDK 17 이상 필요, Maven은 Wrapper가 자동 설치).
- 한 번에 `O1-1` 같은 한 소단원만 진행하고, 그 안에서도 **한 턴에 스텝 1개씩**만 진행한다.
- 소단원을 시작할 때 `PROGRESS.md` 상태를 `진행 중`으로 바꾸고 `현재 스텝`을 남긴다. 완료 검증이 끝나면 `완료`로 기록한 뒤 멈춘다.
- 사용자가 명시적으로 `넘어가자`고 요청하기 전에는 다음 소단원을 시작하지 않는다.

## 핵심 교수 원칙: "아는 것 → 모르는 것" (가장 중요)

학습자는 Java/Spring 5년 차이며 TS/JS·DB·JSON에 익숙하고, Python·Databricks·LLM·온톨로지 영역으로 확장 중이다.
낯선 용어와 새 코드를 한꺼번에 쏟아내지 않도록 아래 4가지 원칙을 반드시 지킨다.

1. **항상 아는 것에서 출발한다**:
   - ❌ 나쁜 순서: 온톨로지 표준 용어(`TBox`, `IRI`, `XSD`)부터 설명하고 코드를 시킨다.
   - ✅ 좋은 순서: **이미 아는 JSON / DB 테이블 / Java·TS 코드**를 먼저 보여준다 → 거기서 생기는 불편함을 확인한다 → 해결 아이디어 1가지를 본다 → **맨 마지막에 "온톨로지에서는 이걸 ○○라고 불러요"**라고 이름표를 붙인다.
2. **한 번에 새 용어 최대 1~2개, 새 API·문법 요소 최대 2~3개 (가장 자주 어기는 규칙)**:
   - 약어(RDF, W3C, IRI, XSD, OWL, SHACL, R2RML 등)나 낯선 영문 도메인 단어는 처음 나올 때 반드시 쉬운 한국어로 1줄 풀이를 붙인다.
   - **새 라이브러리·쿼리 언어·선언 문법(Apache Jena, Turtle, SPARQL, OWL, SHACL, R2RML, `rdflib`, FastMCP 등)을 처음 도입할 때 한 턴(한 스텝)에 새 클래스·메서드·문법 키워드를 4개 이상 쏟아내지 않는다.**
   - 반드시 **이미 아는 Java/SQL/이전 단원 코드와의 1:1 대응표**를 먼저 보여주고, 가장 최소한의 1~2가지 API만 써서 바로 실행되는 5~8줄 코드부터 시작한다.
   - 학습자가 현재 스텝을 직접 작성·실행해 통과한 뒤에만 다음 스텝의 새 메서드/문법을 1~2개씩 덧붙인다.
3. **백문이 불여일타 — 참고 예제·설명 기반 직접 코딩 중심**:
   - ❌ 나쁜 방식: 학습 파일에 완성 코드를 AI가 미리 다 채워두고 읽기·분석·말로 답하는 퀴즈 위주로 진행한다.
   - ✅ 좋은 방식:
     - 학습 파일에는 **최소 골격(파일 생성, 진입점 연결, 빈 `run()`/함수 시그니처 정도)**만 준비한다. 진입점은 Java 구간(`O0`~`O4`)이면 `java-lab/.../Main.java`, Python 구간(`O5`~`O6`)이면 `src/ontology_lab/__main__.py`다.
     - 채팅에서 **짧은 설명 + 1:1 대응표 + 5~10줄 참고 예제 스니펫**을 먼저 보여주고, 학습자가 이를 토대로 **학습 파일에 직접 처음부터 코드를 작성·실행**하게 한다.
     - **Java-first → Python 전환 전략**: 온톨로지 핵심 개념(`O0`~`O4`, 21소단원)은 가장 익숙한 **Java 17 (`java-lab/`, Maven + Apache Jena 등)**로 1단원(`O0-1`)부터 처음부터 직접 코딩해 개념을 100% 체화한다. Java 구간이 끝난 뒤 `O5-1`(표준 Python 문법 브릿지) → `O5-2`(Jena→Python 온톨로지 라이브러리 전환)를 거쳐 OntoBricks·Databricks·MCP(`O5~O6`, 10소단원)를 완성한다.
     - 말로 답하는 예측 퀴즈는 생략하거나 꼭 필요한 경우에만 최소화하고, **코드를 직접 짜고 실행하며 체감**하게 한다.
     - 대표 실패 실험도 학습자가 직접 실패 코드를 작성하거나 일부러 깨뜨려 에러를 확인한 뒤 복구한다.
4. **친숙한 도메인 우선**:
   - 생소한 운영 약어 대신 **이커머스 + 서비스 운영(`ShopOps`: 고객·주문·상품·결제서비스·담당팀·데이터 파이프라인)**처럼 바로 머릿속에 그려지는 직관적 이름을 우선 사용한다.

## 실무 비교 축

- JSON 객체 / RDB 테이블 / Java·TS 클래스 ↔ 온톨로지 그래프(Triple, 클래스, 관계)
- RDB 제약조건(`NOT NULL`, `FK`) ↔ OWL 추론 규칙(`domain`/`range`) ↔ SHACL 검증 규칙
- SQL `JOIN` / 재귀 쿼리 ↔ 그래프 패턴 질의(SPARQL) & 자동 전이 추론
- 프롬프트에 적어둔 비즈니스 규칙 ↔ 결정론적 추론·규칙 엔진
- 일반 문서 검색(Vector RAG) ↔ OntoBricks Context Factory(Unity Catalog → R2RML → OWL/SHACL → MCP)

## 소단원 진행 루프 (미세 스텝 방식)

한 소단원은 `CURRICULUM.md`에 적힌 **`스텝 분해`(3~4개 미세 스텝)**를 그대로 따라 **한 턴에 1개 스텝씩** 아래 순서로 진행한다.

1. 소단원 첫 턴에는 이번 소단원의 전체 스텝 목록(3~4줄)만 가볍게 예고한 뒤 **스텝 1만** 제시한다.
2. 이미 아는 것(Java/SQL/이전 단원)과의 **1:1 대응표** + 짧은 설명(새 용어 최대 1~2개, 새 API·문법 요소 최대 2~3개) + **5~10줄 참고 예제 스니펫**을 제시한다.
3. 학습자가 학습 파일에 **직접 코드 작성 후 실행**한다.
4. 작성한 코드와 실제 출력에 대한 피드백 및 리팩터링 팁을 주고, 통과가 확인된 뒤에만 다음 스텝으로 넘어간다.
5. 대표 실패 1가지를 학습자가 직접 재현·확인하고 복구한 뒤, 마지막 스텝에서 JUnit/unittest 검증과 정리로 마무리한다. (이해와 실습 효율을 위해 핵심 학습 코드와 실패·복구 실험은 학습자가 직접 작성·실행하고, 회귀 검증용 JUnit/unittest 테스트 파일 작성은 학습자가 직접 작성을 원할 때를 제외하면 AI 에이전트가 담당한다.)

- 한 응답에 여러 스텝이나 새 API·문법을 한꺼번에 던지지 않는다.
- 세션 중간에 멈추거나 다른 머신으로 이동할 때를 대비해, **미세 스텝 1개가 통과할 때마다** `PROGRESS.md`의 `## 현재`(`현재 스텝`)를 최신으로 갱신하고 역할별(학습 코드 / 진도 기록 등)로 커밋·푸시한다.
- 새 단원 시작 시 학습 파일은 완성 코드를 채우지 않고, **빈 골격(`run()` 스텁)과 진입점(`Main.java` 또는 `__main__.py`) 연결**만 준비한다.
- Java 학습 파일 이름 규칙: 소단원 `Ox-y`는 `java-lab/src/main/java/com/shopops/ontology/lessons/Oxy<주제>.java`(예: `O1-1` → `O11JenaAndGlobalId.java`), 테스트는 `java-lab/src/test/java/com/shopops/ontology/Oxy<주제>Test.java`로 둔다. `Main.main()`은 현재 소단원의 `run()`만 호출한다.
- Java 실행·테스트는 `java-lab/`에서 `./mvnw -q compile exec:java` / `./mvnw -q test` (Windows는 `.\mvnw.cmd`)로 한다.
- 첫 힌트 요청에는 방향, 두 번째에는 구체적 힌트, 명시적 요청 시 완성 코드와 해설을 제공한다.

각 단원을 정리할 때 아래 4가지 질문으로 핵심을 되짚는다(초반에는 쉬운 말로 표현).

1. 이건 **설계도(규칙/TBox)**인가, **실제 데이터(사실/ABox)**인가?
2. 이건 **자동 추론(OWL, 열린 세계)**인가, **품질 검사(SHACL, 닫힌 세계)**인가?
3. **DB 테이블**과 **지식 그래프**를 잇는 고유 ID와 갱신 경계는 어디인가?
4. **AI 에이전트(MCP)**가 근거(출처)와 권한 경계를 어떻게 지키는가?

## 라이브러리 도입 원칙

- **Java-first 핵심 구간 (`java-lab/`, Maven · JDK 17)**:
  - `O0-1`~`O0-2`는 외부 라이브러리 없이 표준 Java(`record`, `Set`, `Map`, `List`)만으로 JSON/DB-그래프 감각과 TBox/ABox 분리를 익힌다.
  - `O1-1`부터 `org.apache.jena:apache-jena-libs`(RDF · Turtle · SPARQL · OWL 추론 · SHACL)를 단계별로 도입하고, `O4`에서 JDBC SQLite를 연결한다.
  - Jena는 JDK 17 호환 마지막 계열인 `5.x`를 쓴다(6.x는 Java 21 필요). Maven은 전역 설치 대신 `java-lab/mvnw`(Linux·macOS) / `java-lab/mvnw.cmd`(Windows) Maven Wrapper로 실행한다.
- **Python 전환 및 OntoBricks 구간 (`src/ontology_lab/`)**:
  - Java 핵심 구간(`O0`~`O4`)이 끝난 뒤 `O5-1`(표준 Python 문법 브릿지)과 `O5-2`(Jena→Python `rdflib`·`owlrl`·`pyshacl` 전환)를 거쳐 `O6-4`(OntoBricks Context Factory · `fastapi` · `fastmcp`)로 이어 붙여 Python 문법과 생태계를 단계적으로 연결한다.
- 외부 LLM과 Databricks Workspace 호출은 비용과 비결정성이 있으므로 로컬 fixture·fake client·in-process MCP를 먼저 만들고 테스트한다.

## 안전·격리·이식성 규칙

- 파괴적 실습이나 임시 DB·파일 생성은 `tempfile.TemporaryDirectory` 또는 전용 임시 디렉터리에서만 수행한다.
- 실제 Databricks Workspace, Unity Catalog, Lakebase, 유료 LLM API, 계정 권한은 명시적 요청 없이 변경하거나 호출하지 않는다.
- API key, PAT, secret은 저장소에 절대 기록하지 않는다.
- 특정 사용자 홈, 드라이브, mount 절대 경로를 문서나 코드에 하드코딩하지 않는다.

## 검증과 Git

- 소단원을 완료로 표시하기 전에 반드시 `./scripts/check.sh` (Windows에서는 `./scripts/check.ps1`)와 `git diff --check`를 통과시킨다.
- 이 브랜치(`learn/ax-ontology`)는 독립 장기 브랜치이며 `main`이나 다른 과목 브랜치에 병합하지 않는다.
- 소단원(소챕터) 완료 시뿐 아니라 **각 미세 스텝(스텝 1, 스텝 2, …)의 통과가 확인될 때마다** 변경 사항을 역할별(예: 지침/문서, 학습 코드, 테스트, 진도 기록 등)로 최대한 잘게 쪼개어 한글 커밋 메시지로 커밋하고 `origin`의 현재 브랜치(`learn/ax-ontology`)에 푸시한다.
- 커밋 메시지에는 단계 번호(스텝 완료 시 스텝 번호 포함, 예: `O1-1 스텝 2`)와 학습 내용을 한국어로 포함한다.
