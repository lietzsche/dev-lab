# AX Agent Tools Lab

AI 코딩 에이전트와 에이전트 개발 도구를 **예제 하나를 키워 가며** 직접 써 보는 독립 학습 브랜치다.
도구 소개를 읽는 데서 끝내지 않고, 각 도구가 **어디에 쓰이고 어떻게 써야 유용한지**를 실행 결과와
비용 기록으로 확인한다.

이 브랜치는 `learn/ax-agent-tools` 전용이며 다른 과목 브랜치나 `main`으로 병합하지 않는다.
저장소 전체의 과목 순서와 선택 기준은 [STUDY_ROADMAP.md](STUDY_ROADMAP.md)를 따른다.

## 대상과 선수지식

- 대상: Java/Spring 5년 차 백엔드 개발자. TypeScript·Python을 써 봤고 AI 업무로 역할을 넓히는 중
- 선수지식: Git·터미널, TypeScript 또는 Python으로 작은 CLI를 만들 수 있는 정도
- 이미 쓰고 있는 것: Claude Code(구독), OpenCode + DeepSeek API 키
- 이 과정이 **하지 않는 것**: 프로그래밍 입문, 모델 내부 이론(`learn/llm-systems`에서 다룬다)

## 학습 목표

과정을 마치면 아래 질문에 **내가 만든 예제와 실행 기록**으로 답할 수 있어야 한다.

- 코딩 에이전트(Claude Code·Codex·OpenCode)에게 일을 맡길 때 규칙 파일·스킬·훅·서브에이전트를 언제 쓰는가?
- 같은 과제를 여러 에이전트에 맡기면 품질·비용·속도가 어떻게 다른가?
- LLM을 코드에서 부를 때 구조화 출력·도구 호출 루프·프롬프트 캐싱은 어떻게 동작하는가?
- Flue·Mastra·PydanticAI는 각각 어떤 문제에 맞는가?
- MCP 서버를 만들고 권한과 인증을 어떻게 지키는가?
- Hermes Agent·OpenClaw 같은 개인 에이전트 플랫폼은 무엇이 편리하고 무엇이 위험한가?
- 실제 서비스로 낼 때 AI Gateway·Evals·보안 점검·비용 예산을 어떻게 붙이는가?

## 하나의 예제를 끝까지 키운다: `PaperDesk`

논문·글 후보를 모아 분류하고 요약하는 작은 도구 `PaperDesk`를 과정 내내 확장한다.

```text
X1  코딩 에이전트가 PaperDesk CLI에 기능을 넣고 버그를 고친다
 ↓
X2  PaperDesk가 코드로 모델을 부른다 (요약 · 스키마 분류 · 도구 호출 · 캐싱)
 ↓
X3  프레임워크로 에이전트를 만든다 (Flue 검수 봇 · Mastra 워크플로 · PydanticAI 추출기)
 ↓
X4  PaperDesk를 MCP 서버로 연다 (검색 도구 → 권한 → OAuth)
 ↓
X5  개인 에이전트 플랫폼에 붙인다 (Hermes 데일리 요약 · OpenClaw 격리 · Agents API)
 ↓
X6  서비스로 운영한다 (AI Gateway · Evals · 보안 · 비용 예산)
 ↓
X7  내 실제 문제 하나에 적용하는 종합 프로젝트
```

## 학습 방식

- **두 개의 세션을 구분한다.**
  - **튜터 세션**: 이 저장소에서 Claude와 대화하며 설명·예제·피드백을 받는 세션
  - **실습 세션**: 학습자가 직접 띄우는 별도 터미널의 에이전트(Claude Code·Codex·OpenCode 등)나 직접 실행하는 명령
  - 코딩 에이전트를 배우는 X1에서는 실습 세션이 곧 학습 대상이다. 튜터는 실습 세션의 결과(출력·diff·비용)를 보고 해설한다.
- 한 번에 한 소단원, 그 안에서도 한 번에 한 스텝만 진행한다. 학습자가 `다음`이라고 해야 넘어간다.
- 매 스텝은 **예제 과제 → 직접 실행 → 결과 해설** 순서다. 핵심 작성물(프롬프트, 스키마, 도구 정의, 에이전트 설정, 평가 케이스)은 학습자가 쓰고, 배관·설정·fixture는 튜터가 준비할 수 있다.
- 도구는 빠르게 바뀐다. 단원을 시작할 때마다 튜터가 공식 문서로 **현재 버전과 API를 확인하고 고정(pin)**한 뒤 [PROGRESS.md](PROGRESS.md)에 적는다.

자세한 규칙은 [AGENTS.md](AGENTS.md), 단원 목록은 [CURRICULUM.md](CURRICULUM.md), 현재 위치는 [PROGRESS.md](PROGRESS.md)의 `## 현재`가 정본이다.

## 빠른 시작

```bash
./scripts/setup.sh      # 도구 확인 + .env 준비 (전역 설치는 하지 않음)
./scripts/check.sh      # 문서·진도·비밀값·경로 검사 (+ 생긴 실습 폴더의 테스트)
```

Windows PowerShell에서는 `powershell -ExecutionPolicy Bypass -File scripts/check.ps1`를 쓴다.

튜터 세션을 시작할 때는 이 폴더에서 Claude에게 "공부 이어서 하자" 정도로 말하면 된다.
튜터가 `PROGRESS.md`의 `## 현재`를 읽고 직전 내용을 3줄로 복습한 뒤 다음 스텝을 안내한다.

## 폴더 구조

처음에는 문서와 스크립트만 있다. 실습 폴더는 **해당 단원을 시작할 때** 만든다.

```text
dev-lab/ (learn/ax-agent-tools)
├── README.md · CURRICULUM.md · PROGRESS.md · AGENTS.md · CLAUDE.md
├── STUDY_ROADMAP.md          # 저장소 전체 과목 로드맵
├── TOOLS_CHEATSHEET.md       # 단원마다 쌓는 도구별 "언제·어떻게" 요약
├── CLAUDE_CODE_MAP.md        # Claude Code 기능 지도와 점검표 (별도 커리큘럼 준비용)
├── .env.example              # API 키 자리 (실제 값은 .env, 커밋 금지)
├── scripts/
│   ├── setup.sh              # 도구 확인 · .env 준비
│   ├── check.sh              # 통합 검사 (Linux·macOS·WSL)
│   └── check.ps1             # 통합 검사 (Windows)
├── playground/               # X1-1에서 생성: 코딩 에이전트 실습 대상 PaperDesk CLI
├── ts-lab/                   # X2-1에서 생성: TypeScript 실습 (AI SDK · Flue · Mastra · MCP)
├── py-lab/                   # X3-4에서 생성: Python 실습 (PydanticAI · Evals)
└── capstone/                 # X7-1에서 생성: 종합 프로젝트
```

## 비용과 안전 경계

- **유료 API 호출은 학습자가 직접 실행한다.** 튜터는 실행 전에 예상 비용의 크기를 알려 주고, 실행 후 실제 사용량을 `PROGRESS.md`의 `비용 기록`에 남긴다.
- 기본 모델은 비용이 낮은 DeepSeek다. Claude·OpenAI·Cloudflare 등 다른 유료 서비스는 해당 단원에서 필요할 때만 쓴다. X5-3(OpenAI Agents API)은 선택 단원이다.
- API 키·토큰은 `.env`에만 두고 커밋하지 않는다. `check.sh`가 키 모양의 문자열을 검사한다.
- 내 PC 권한으로 움직이는 에이전트(OpenClaw 등)는 **전용 컨테이너**에서만 실험하고 개인 파일·메일·브라우저에 연결하지 않는다.
- 전역 설치는 자동으로 하지 않는다. 필요한 라이브러리는 실습 폴더에 버전을 고정해 설치한다.
- 이 PC의 남은 디스크 공간이 크지 않으므로 Docker 이미지는 단원이 끝나면 정리한다.

## 완료 기준

- `PROGRESS.md`의 필수 소단원이 모두 `완료`(선택 단원은 `건너뜀` 가능)이고 각 단원에 완료 증거가 있다.
- `TOOLS_CHEATSHEET.md`에 도구별 "언제 쓰나·어떻게 쓰나·주의점"이 내 실행 기록을 근거로 정리되어 있다.
- X7 종합 프로젝트가 평가 점수·비용 기록과 함께 동작한다.
- `./scripts/check.sh`가 통과한다.
