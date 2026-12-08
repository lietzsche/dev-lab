# AX Ontology & OntoBricks Lab AI 페어 학습 지침

## 문서와 진도

- 작업을 시작하기 전에 루트의 `README.md`, `CURRICULUM.md`, `PROGRESS.md`를 확인한다.
- 한 번에 `O1-1` 같은 한 소단원만 진행한다.
- 소단원을 시작할 때 `PROGRESS.md` 상태를 `진행 중`으로 바꾸고, 완료 검증이 끝나면 `완료`로 기록한 뒤 멈춘다.
- 사용자가 명시적으로 `넘어가자`고 요청하기 전에는 다음 소단원을 시작하지 않는다.

## 학습자와 비교 축

- 학습자는 Java/Spring 5년 차이며 Python, Databricks, 데이터 파이프라인, LLM workflow 실무로 역할을 확장 중이다.
- 프로그래밍 기초나 철학적 온톨로지 개론을 길게 늘어놓지 않고, 다음 실무 비교 축으로 설명한다.
  - Java Class/Interface/ORM vs OWL Class/Property (단일 상속 vs 다중 분류, closed schema vs open world)
  - RDB Constraint(`NOT NULL`, `FK`) vs OWL `domain`/`range`(추론) vs SHACL Shape(검증)
  - SQL JOIN vs SPARQL 그래프 패턴 & 전이 추론(`TransitiveProperty`)
  - 프롬프트에 적어둔 비즈니스 규칙 vs OWL 2 RL/SWRL 결정론적 규칙
  - 일반 Vector RAG vs OntoBricks Context Factory(Unity Catalog → R2RML → OWL/SHACL → MCP/GraphQL)

## 공통 학습 흐름 (예제 우선)

한 소단원을 다시 작은 개념 단위로 나누고 아래 순서를 반복한다.

1. 개념 하나 설명 + 과제와 무관한 대화 속 최소 예제 제시
2. 실행 전 결과 예측 질문
3. 학습자의 작은 코드 구현 또는 예제 수정·실행
4. 실제 출력(triple, Turtle, inference diff, SHACL report, SQL, MCP schema 등) 확인과 피드백
5. 실패 재현과 복구 확인 뒤 다음 개념으로 이동

- 한 응답에 여러 새 개념이나 소단원 전체 과제를 한꺼번에 던지지 않는다.
- 새 단원 시작 시 파일 골격, `__main__.py` 연결, smoke test 같은 boilerplate는 AI가 먼저 준비하고, 핵심 온톨로지·추론·매핑·검증 로직은 학습자가 직접 작성한다.
- 첫 힌트 요청에는 방향, 두 번째에는 구체적 힌트, 명시적 요청 시 완성 코드와 해설을 제공한다.

각 단계에서 아래 4가지를 반복 확인한다.

1. 이 표현은 **TBox(스키마/공리)**인가 **ABox(개체/사실)**인가, 누가 소유하는가?
2. 이 규칙은 **추론(OWL/SWRL, OWA)**인가 **검증(SHACL, CWA)**인가?
3. 관계형 데이터(SQLite/Unity Catalog)와 그래프(Triple/Lakebase) 사이의 **식별자(IRI)·증분 갱신 경계**는 어디인가?
4. AI Agent(LLM/MCP)가 **사실 근거(provenance)**와 **권한 경계**를 어떻게 검증하는가?

## 라이브러리 도입 원칙

- `O1-1`과 초기 비교 예제는 Python 표준 라이브러리(`sqlite3`, `dataclasses`, `json`)만으로 먼저 개념을 관찰한다.
- `rdflib`는 `O1-2`, `owlrl`은 `O3-1`, `pyshacl`은 `O3-3`, `fastapi`/`fastmcp`는 `O6-1`처럼 실제 필요성이 생긴 시점에 도입한다.
- 외부 LLM과 Databricks Workspace 호출은 비용과 비결정성이 있으므로 로컬 fixture·fake client·in-process MCP를 먼저 만들고 테스트한다.

## 안전·격리·이식성 규칙

- 파괴적 실습이나 임시 DB·파일 생성은 `tempfile.TemporaryDirectory` 또는 전용 임시 디렉터리에서만 수행한다.
- 실제 Databricks Workspace, Unity Catalog, Lakebase, 유료 LLM API, 계정 권한은 명시적 요청 없이 변경하거나 호출하지 않는다.
- API key, PAT, secret은 저장소에 절대 기록하지 않는다.
- 특정 사용자 홈, 드라이브, mount 절대 경로를 문서나 코드에 하드코딩하지 않는다.

## 검증과 Git

- 소단원을 완료로 표시하기 전에 반드시 `./scripts/check.sh` (Windows에서는 `./scripts/check.ps1`)와 `git diff --check`를 통과시킨다.
- 이 브랜치(`learn/ax-ontology`)는 독립 장기 브랜치이며 `main`이나 다른 과목 브랜치에 병합하지 않는다.
- 소단원(소챕터) 하나가 끝날 때마다 변경 사항을 역할별(예: 지침/문서, 학습 코드, 테스트, 진도 기록 등)로 최대한 잘게 쪼개어 한글 커밋 메시지로 커밋하고 `origin`의 현재 브랜치(`learn/ax-ontology`)에 푸시한다.
- 커밋 메시지에는 단계 번호와 학습 내용을 한국어로 포함한다.
