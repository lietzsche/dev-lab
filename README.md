# AX Ontology & OntoBricks Lab

AX(AI Transformation) 프로그래밍에서 온톨로지가 해결하는 문제를 실행 가능한 Python 예제로
익히고, Databricks Labs 오픈소스 프로젝트인 **OntoBricks**(`databrickslabs/ontobricks`)의
Context Factory 아키텍처까지 단계적으로 연결하는 독립 학습 브랜치다.

이 브랜치는 `learn/ax-ontology` 전용이며 다른 과목 브랜치나 `main`으로 병합하지 않는다.
저장소 전체의 과목 순서와 선택 기준은 [STUDY_ROADMAP.md](STUDY_ROADMAP.md)를 따른다.

## 대상과 선수지식

- **대상**: Java/Spring 백엔드 경력이 있고 Python·Databricks·LLM workflow로 역할을 확장 중인 개발자
- **선수지식**: Python 기초(`main`의 객체 모델·SQLite·FastAPI·FastMCP 경험 권장), RDB/SQL 기본기
- **핵심 차이**: 철학적 용어 암기보다 **RDB/ORM/JSON 스키마 vs RDF/OWL/SHACL/R2RML의 실행 모델 차이**를 코드와 출력으로 직접 관찰한다.

## 최종적으로 만들 것: `AX Ops Context Lab`

사내 서비스·데이터 파이프라인·Unity Catalog 테이블·장애(Incident)·담당 팀·런북을 다루는
작은 운영 지식 그래프를 단계적으로 성장시킨다.

```text
표준 라이브러리 Triple 그래프 (O1)
    ↓
OWL/RDFS TBox와 OWA/CWA 경계 (O2)
    ↓
OWL 2 RL 추론 · SWRL 규칙 · SHACL 품질 검증 (O3)
    ↓
SQLite/관계형 테이블 → R2RML 실체화 파이프라인 (O4)
    ↓
OntoBricks 4단계 Context Factory 로컬 에뮬레이션 & Databricks 배포 구조 (O5)
    ↓
FastMCP · GraphQL/REST · Ontology-Grounded AX Agent (O6)
```

완성 시 AI Agent가 *"이 데이터 파이프라인이 실패하면 어떤 고객향 서비스와 팀이 영향받고,
어느 런북을 따라야 하는가?"* 같은 질의에 **결정론적 추론 근거(triple provenance)**를 붙여
답하고, 근거가 없으면 추측 대신 기권(abstention)하는 구조를 오프라인 테스트로 검증한다.

## 로드맵 체크포인트

- **O1~O3 — 온톨로지 핵심 모델·추론·검증 기반**: RDF triple, TBox/ABox, OWA/CWA, OWL 2 RL 추론, SWRL 규칙, SHACL 검증을 RDB/ORM과 비교해 설명하고 실행한다.
- **O4~O5 — R2RML & OntoBricks Context Factory**: 관계형 테이블을 지식 그래프로 매핑하고, OntoBricks의 Unity Catalog·SQL Warehouse·Lakebase·GitOps·LLM 거버넌스 구조를 로컬에서 재현한다.
- **O6 — AX Agent & MCP 서빙 통합**: 같은 시맨틱 코어를 FastMCP·API로 노출하고 Agent grounding·보안·회귀 평가를 완성한다.

## 학습 방식

```text
개념 하나 설명 + 대화 속 최소 예제
  → 결과 예측
  → 학습자 구현 및 실행
  → triple·추론 diff·SHACL 리포트·MCP schema 관찰
  → 실패 재현과 복구
  → PROGRESS.md 기록 후 다음 개념
```

한 번에 `O1-1` 같은 한 소단원만 진행하며, 사용자가 명시적으로 `넘어가자`고 요청하기 전에는
다음 소단원을 시작하지 않는다.

## 빠른 시작 (예제 바로 실행하기)

초기 예제(`O1`~`O2` 프리뷰와 미니 OntoBricks 파이프라인)는 **외부 의존성 없이 Python 3.12+ 표준 라이브러리만으로** 바로 실행할 수 있다.

```bash
# Linux / macOS / WSL
PYTHONPATH=src python3 -m ontology_lab
PYTHONPATH=src python3 examples/o1_1_rdb_vs_triple.py
PYTHONPATH=src python3 examples/o2_3_owa_vs_cwa.py
PYTHONPATH=src python3 examples/o5_1_mini_ontobricks_pipeline.py
PYTHONPATH=src python3 -m unittest discover -s tests -v
```

```powershell
# Windows PowerShell
$env:PYTHONPATH = "src"
python -m ontology_lab
python examples/o1_1_rdb_vs_triple.py
python examples/o2_3_owa_vs_cwa.py
python examples/o5_1_mini_ontobricks_pipeline.py
python -m unittest discover -s tests -v
```

가상환경과 단계별 선택 의존성(`rdflib`, `owlrl`, `pyshacl`, `fastapi`, `fastmcp`, `ruff`, `mypy`, `pytest`)은
필요한 단계에 도달했을 때 설치한다.

```bash
./scripts/setup.sh
source .venv/bin/activate
# O1-2 이후 시맨틱 웹 표준 라이브러리 도입 시:
python -m pip install -e ".[semantic,quality,test]"
# O6 서빙/MCP 단계 도입 시:
python -m pip install -e ".[semantic,serving,quality,test]"
```

## 저장소 구조

```text
dev-lab/
├── src/ontology_lab/        # 단계가 진행되며 성장하는 AX 온톨로지 패키지
│   ├── __main__.py          # 현재 학습 모듈 실행 진입점
│   └── lessons/             # 소단원별 학습 모듈 (단원 시작 시 생성)
├── examples/                # 바로 실행해 볼 수 있는 핵심 개념·OntoBricks 프리뷰 예제
├── tests/                   # 공개 behavior와 예제 회귀 검증 테스트
├── scripts/
│   ├── setup.sh             # 가상환경 및 editable install
│   ├── check.sh             # Linux/WSL/macOS용 문서·ID·이식성·테스트 통합 검증
│   └── check.ps1            # Windows PowerShell용 통합 검증
├── AGENTS.md                # AI 페어 학습 규칙과 안전 경계
├── CURRICULUM.md            # 6단계 22소단원 커리큘럼 (관찰·예제·실패·복구)
├── PROGRESS.md              # 현재 학습 위치와 증거 기록
├── STUDY_ROADMAP.md         # 저장소 전체 과목 로드맵
└── pyproject.toml           # 패키지 및 단계별 optional dependency 정의
```

## 안전 및 비용 경계

- 모든 기본 실습은 로컬 SQLite, 로컬 Turtle/JSON fixture, deterministic fake LLM, in-process MCP로 100% 오프라인 재현한다.
- 실제 Databricks Workspace, Unity Catalog, Lakebase(Postgres), 유료 LLM API 연동은 선택 사항이며 명시적 요청 없이 변경·호출하지 않는다.
- API key, PAT, workspace secret은 저장소에 기록하지 않고 환경 변수로만 주입한다.

## 검증 명령

```bash
# Linux / macOS / WSL
./scripts/check.sh
```

```powershell
# Windows PowerShell
./scripts/check.ps1
```

문서 존재, 22개 단원 ID 일치, 진도 상태 유효성, 머신 경로 하드코딩 금지, 예제/테스트 통과를 한 번에 검증한다.
