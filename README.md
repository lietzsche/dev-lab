# AX Ontology & OntoBricks Lab

이미 익숙한 **JSON · DB 테이블 · Java/TS 클래스**에서 출발해 온톨로지(Ontology)가
AX(AI Transformation) 프로그래밍에서 무엇을 해결하는지 단계별로 익히고,
Databricks Labs의 오픈소스 프로젝트인 **OntoBricks**(`databrickslabs/ontobricks`)의
Context Factory 아키텍처까지 연결하는 독립 학습 브랜치다.

이 브랜치는 `learn/ax-ontology` 전용이며 다른 과목 브랜치나 `main`으로 병합하지 않는다.
저장소 전체의 과목 순서와 선택 기준은 [STUDY_ROADMAP.md](STUDY_ROADMAP.md)를 따른다.

## 학습 원칙: "아는 것 → 모르는 것"

- **어려운 약어부터 던지지 않는다**: JSON, SQL 테이블, Java/TS 클래스에서 출발해 문제를 눈으로 본 뒤, 마지막에 온톨로지 용어(한 번에 1~2개)를 붙인다.
- **친숙한 도메인 (`ShopOps`)**: 고객(`Customer`), 주문(`Order`), 상품(`Product`), 결제 서비스(`Service`), 주문 집계 파이프라인(`DataPipeline`), 담당 팀(`Team`)으로 끝까지 확장한다.
- **백문이 불여일타 (Java-first → Python 전환)**: 핵심 온톨로지(`O0`~`O4`)는 가장 익숙한 **Java 17 (`java-lab/`, Maven + Apache Jena)**로 처음부터 직접 코딩하며 개념을 100% 체화한 뒤, `O5`~`O6`에서 **Python (`src/ontology_lab/`)**으로 이어 붙여 OntoBricks·FastMCP까지 완성한다.

## 최종적으로 만들 것: `ShopOps Context Lab`

```text
온톨로지 첫 만남: JSON·DB 테이블 vs 3요소 트리플 & 설계도/데이터 분리 (O0, Java)
    ↓
표준 그래프(RDF)와 그래프 질의(SPARQL) (O1, Java · Apache Jena)
    ↓
설계도(OWL)와 열린 세계 vs 닫힌 세계 (O2, Java · Apache Jena)
    ↓
자동 추론(OWL 2 RL · 규칙)과 품질 검사(SHACL) (O3, Java · Apache Jena)
    ↓
SQLite/관계형 테이블 → R2RML 매핑 파이프라인 (O4, Java · JDBC/Jena)
    ↓
Python 전환 브릿지 & OntoBricks 4단계 Context Factory (O5, Python)
    ↓
FastMCP · REST/GraphQL · 근거 인용 AX AI 에이전트 (O6, Python)
```

완성 시 AI 에이전트가 *"주문 집계 파이프라인에 장애가 나면 어떤 결제 서비스와 VIP 주문이 영향받고,
어느 팀에 알려야 해?"* 같은 질문에 **추론 근거(출처)를 붙여 결정론적으로 답하고**,
근거가 없으면 추측하지 않고 기권(abstention)하는 구조를 오프라인 테스트로 검증한다.

## 로드맵 체크포인트

- **O0~O1 — 온톨로지 첫 만남 & 표준 그래프 (Java)**: 익숙한 Java/JSON/DB에서 3요소 그래프(RDF)·전역 ID·Turtle·SPARQL 질의로 자연스럽게 넘어가기
- **O2~O3 — 설계도·추론·품질 검사 (Java)**: OWL 추론(열린 세계)과 SHACL 검증(닫힌 세계)의 역할 구분
- **O4~O5 — R2RML (Java) → Python 전환 & OntoBricks Context Factory (Python)**: DB 테이블 → 지식 그래프 실체화 후 Python으로 이어 붙여 OntoBricks 4단계 아키텍처 로컬 재현
- **O6 — AX 에이전트 & MCP 서빙 통합 (Python)**: FastMCP·API 단일 코어 공유, 근거 인용·기권·보안·Golden 평가

## 빠른 시작

### 사전 준비 (공통)

- **JDK 17 이상** (`java -version`으로 확인). Maven은 따로 설치하지 않는다 — `java-lab/mvnw`(Maven Wrapper)가 첫 실행 때 Maven 3.9.16을 사용자 홈의 `.m2/wrapper` 아래에 자동으로 내려받는다.
  - Ubuntu: `sudo apt install openjdk-17-jdk`
  - Windows: `winget install EclipseAdoptium.Temurin.17.JDK`
- **Python 3.12 이상** (통합 검증과 `O5`~`O6` Python 구간용)
- Apache Jena는 JDK 17 호환 마지막 계열인 **5.x**(`5.6.0`)를 쓴다. Jena 6.x는 Java 21 이상이 필요하다.

### Ubuntu / macOS / WSL (bash)

```bash
./scripts/setup.sh                       # JDK 확인 → Maven·Jena 의존성 준비 → .venv 생성
cd java-lab && ./mvnw -q compile exec:java   # 현재 소단원 실행 (O0~O4)
./mvnw -q test                           # JUnit 5 테스트
cd .. && ./scripts/check.sh              # 통합 검증 (문서 + Python + Java)
```

### Windows (PowerShell)

```powershell
powershell -ExecutionPolicy Bypass -File scripts/setup.ps1
cd java-lab; .\mvnw.cmd -q compile exec:java
.\mvnw.cmd -q test
cd ..; powershell -ExecutionPolicy Bypass -File scripts/check.ps1
```

### 다른 PC에서 개인 계정으로 Claude Code 쓰기 (선택)

전역 로그인이 다른 계정(예: 회사 계정)인 PC에서, 이 저장소에서만 개인 계정을 쓰려면
아래 스크립트로 실행한다. 로그인 정보는 저장소의 `.claude-me/`에 따로 저장되며 커밋되지 않는다.

```powershell
powershell -ExecutionPolicy Bypass -File scripts/claude-me.ps1              # 첫 실행 시 /login
powershell -ExecutionPolicy Bypass -File scripts/claude-me.ps1 auth status  # 계정 확인
powershell -ExecutionPolicy Bypass -File scripts/claude-me.ps1 -Code        # VS Code로 열기
```

- bash 환경은 `./scripts/claude-me.sh` (`--code`로 VS Code 열기).
- VS Code 확장은 워크스페이스 설정으로 계정을 나눌 수 없다. `-Code`는 VS Code를 완전히 끈 상태에서 실행해야 한다.

## 저장소 구조

```text
dev-lab/
├── java-lab/                # Java 17 (Maven) 온톨로지 핵심 실습 프로젝트 (O0~O4)
│   ├── pom.xml              # JDK 17 · JUnit 5 · Apache Jena 5.x (O1부터 사용)
│   ├── mvnw / mvnw.cmd      # Maven Wrapper (Linux·macOS / Windows, 전역 mvn 설치 불필요)
│   └── src/main/java/com/shopops/ontology/
├── src/ontology_lab/        # Python 전환 & OntoBricks 실습 패키지 (O5~O6)
│   ├── __main__.py          # Python 구간 실행 진입점
│   └── lessons/             # Python 전환 이후 소단원 모듈
├── examples/                # 미리 실행해 볼 수 있는 핵심 개념·OntoBricks 프리뷰 예제
├── tests/                   # 공개 behavior와 예제 회귀 검증 테스트
├── scripts/
│   ├── setup.sh             # Linux/WSL/macOS용 JDK 확인·Maven Wrapper 의존성·가상환경 준비
│   ├── setup.ps1            # Windows PowerShell용 동일 환경 준비
│   ├── check.sh             # Linux/WSL/macOS용 문서·ID·이식성·Python/Java 통합 검증
│   ├── check.ps1            # Windows PowerShell용 통합 검증
│   ├── claude-me.ps1        # 이 저장소 전용 계정으로 Claude Code 실행 (Windows)
│   └── claude-me.sh         # 같은 기능 (bash)
├── AGENTS.md                # "아는 것 → 모르는 것" AI 페어 학습 규칙
├── PYTHON_CHEATSHEET.md     # O5 Python 전환 시 참고할 최소 문법 치트시트
├── SPARQL_CHEATSHEET.md     # SQL ↔ SPARQL 대응 누적 정리 (O1-5~O1-10)
├── CURRICULUM.md            # 7단계 35소단원 커리큘럼 (O0~O6, 미세 스텝 분해 포함)
├── PROGRESS.md              # 현재 학습 위치와 관찰 증거
├── STUDY_ROADMAP.md         # 저장소 전체 과목 로드맵
└── pyproject.toml           # 패키지 및 단계별 optional dependency 정의
```

## 안전 및 비용 경계

- 모든 기본 실습은 로컬 SQLite, 로컬 Turtle/JSON fixture, deterministic fake LLM, in-process MCP로 100% 오프라인 재현한다.
- 실제 Databricks Workspace, Unity Catalog, Lakebase(Postgres), 유료 LLM API 연동은 선택 사항이며 명시적 요청 없이 변경·호출하지 않는다.
- API key, PAT, secret은 저장소에 절대 기록하지 않는다.
