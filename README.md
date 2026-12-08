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
- **완만한 3단계 실습**: `돌아가는 최소 예제 실행·관찰` → `1~2줄 수정해보기` → `익숙해지면 작은 함수 직접 쓰기`.

## 최종적으로 만들 것: `ShopOps Context Lab`

```text
온톨로지 실습용 Python 최소 문법 복습 + JSON·DB 첫 만남 (O0)
    ↓
표준 그래프(RDF)와 그래프 질의(SPARQL) (O1)
    ↓
설계도(OWL)와 열린 세계 vs 닫힌 세계 (O2)
    ↓
자동 추론(OWL 2 RL · 규칙)과 품질 검사(SHACL) (O3)
    ↓
SQLite/관계형 테이블 → R2RML 매핑 파이프라인 (O4)
    ↓
OntoBricks 4단계 Context Factory 로컬 에뮬레이션 & Databricks 배포 구조 (O5)
    ↓
FastMCP · REST/GraphQL · 근거 인용 AX AI 에이전트 (O6)
```

완성 시 AI 에이전트가 *"주문 집계 파이프라인에 장애가 나면 어떤 결제 서비스와 VIP 주문이 영향받고,
어느 팀에 알려야 해?"* 같은 질문에 **추론 근거(출처)를 붙여 결정론적으로 답하고**,
근거가 없으면 추측하지 않고 기권(abstention)하는 구조를 오프라인 테스트로 검증한다.

## 로드맵 체크포인트

- **O0~O1 — Python 최소 문법 복습 · 기초 감각 & 표준 그래프**: JS/TS·Java 관점으로 Python 핵심 문법 7가지를 먼저 손에 익힌 뒤, JSON·DB에서 그래프(RDF)·전역 ID·SPARQL 질의로 자연스럽게 넘어가기
- **O2~O3 — 설계도·추론·품질 검사**: OWL 추론(열린 세계)과 SHACL 검증(닫힌 세계)의 역할 구분
- **O4~O5 — R2RML & OntoBricks Context Factory**: DB 테이블 → 지식 그래프 실체화와 OntoBricks 4단계 아키텍처 로컬 재현
- **O6 — AX 에이전트 & MCP 서빙 통합**: FastMCP·API 단일 코어 공유, 근거 인용·기권·보안·Golden 평가

## 빠른 시작

```powershell
# Windows PowerShell
.venv\Scripts\python.exe -m ontology_lab
.venv\Scripts\python.exe -m unittest discover -s tests -v
powershell -ExecutionPolicy Bypass -File scripts/check.ps1
```

```bash
# Linux / macOS / WSL
./scripts/setup.sh
source .venv/bin/activate
python -m ontology_lab
./scripts/check.sh
```

## 저장소 구조

```text
dev-lab/
├── src/ontology_lab/        # 단계가 진행되며 성장하는 온톨로지 패키지
│   ├── __main__.py          # 현재 학습 모듈 실행 진입점
│   └── lessons/             # 소단원별 학습 모듈 (단원 시작 시 생성)
├── examples/                # 미리 실행해 볼 수 있는 핵심 개념·OntoBricks 프리뷰 예제
├── tests/                   # 공개 behavior와 예제 회귀 검증 테스트
├── scripts/
│   ├── setup.sh             # 가상환경 및 editable install
│   ├── check.sh             # Linux/WSL/macOS용 문서·ID·이식성·테스트 통합 검증
│   └── check.ps1            # Windows PowerShell용 통합 검증
├── AGENTS.md                # "아는 것 → 모르는 것" AI 페어 학습 규칙
├── PYTHON_CHEATSHEET.md     # JS/TS·Java 개발자용 온톨로지 Python 최소 문법 치트시트
├── CURRICULUM.md            # 7단계 27소단원 커리큘럼 (O0~O6)
├── PROGRESS.md              # 현재 학습 위치와 관찰 증거
├── STUDY_ROADMAP.md         # 저장소 전체 과목 로드맵
└── pyproject.toml           # 패키지 및 단계별 optional dependency 정의
```

## 안전 및 비용 경계

- 모든 기본 실습은 로컬 SQLite, 로컬 Turtle/JSON fixture, deterministic fake LLM, in-process MCP로 100% 오프라인 재현한다.
- 실제 Databricks Workspace, Unity Catalog, Lakebase(Postgres), 유료 LLM API 연동은 선택 사항이며 명시적 요청 없이 변경·호출하지 않는다.
- API key, PAT, secret은 저장소에 절대 기록하지 않는다.
