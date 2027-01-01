# AX Agent Frameworks Lab

에이전트를 **직접 만드는** 도구를 잘게 나눠 하나씩 익히는 독립 학습 브랜치다. 먼저 Cloudflare 무료 플랜으로 나만의 비서를 만들고(C1), 이어서 프레임워크 네 가지를 익힌다.

- **Cloudflare Agents SDK**: Workers·Durable Objects 위에서 채팅·기억·일정·도구를 갖춘 비서를 만드는 SDK. 무료 플랜 안에서 돌릴 수 있다

- **Vercel AI SDK**: TypeScript에서 모델을 부르고 도구 루프를 돌리는 라이브러리
- **Mastra**: 에이전트·워크플로·메모리·평가를 한 앱으로 묶는 TypeScript 프레임워크
- **Flue**: 파일·셸·하위 작업을 갖춘 에이전트 런타임(하네스)을 코드로 쓰게 해 주는 도구
- **PydanticAI**: Python에서 타입으로 검증되는 에이전트를 만드는 라이브러리

노마드코더 AX School 분류의 "에이전트 직접 만들기" 묶음이다. `learn/ax-agent-tools`에서는 이 도구들을 한 단원씩만 다뤄 너무 듬성듬성했으므로, 이 과목에서 **한 단원에 개념 하나씩 136단원**으로 늘렸다. 코딩 에이전트(Claude Code 등)는 이 과목에서 다루지 않는다.

이 브랜치는 `learn/ax-agent-frameworks` 전용이며 다른 과목 브랜치나 `main`으로 병합하지 않는다.
저장소 전체의 과목 순서와 선택 기준은 [STUDY_ROADMAP.md](STUDY_ROADMAP.md)를 따른다.

## 대상과 선수지식

- 대상: Java/Spring 5년 차 백엔드 개발자. TypeScript·Python을 써 봤고 AI 업무로 역할을 넓히는 중
- 선수지식: Git·터미널, TypeScript 또는 Python으로 작은 CLI를 만들 수 있는 정도
- 이 과목이 **하지 않는 것**: 프로그래밍 입문, 모델 내부 이론(`learn/llm-systems`), 코딩 에이전트 사용법(`learn/ax-agent-tools`와 따로 할 Claude Code 과정)

## 학습 목표

과정을 마치면 아래 질문에 **내가 실행한 예제와 기록**으로 답할 수 있어야 한다.

- Cloudflare 무료 플랜 안에서 채팅·기억·일정·도구·자료 연결을 갖춘 비서를 어떻게 만들고 배포하는가?
- 에이전트는 모델 호출·도구·반복으로 어떻게 이뤄지고, 각 도구는 그중 무엇을 대신해 주는가?
- 구조화 출력, 도구 승인, 메모리, 워크플로, 중단·재개, 가짜 모델 테스트, 평가는 네 도구에서 각각 어떻게 생겼는가?
- 어떤 일에는 라이브러리(AI SDK·PydanticAI), 프레임워크(Mastra), 하네스(Flue) 중 무엇을 고르는가?

## 학습 방식

- **완성된 예제를 먼저 실행하고, 결과를 해설받고, 한 곳만 바꿔 보고, 실패를 한 번 본다.** 빈칸을 채우는 숙제는 없다.
- 한 번에 한 단원, 그 안에서도 한 번에 한 스텝만 진행한다. `다음`이라고 해야 넘어간다.
- **순서와 범위는 학습자가 정한다.** 권장 순서는 C1 → F0 → F1 → … → F9이지만 언제든 바꾸고 건너뛸 수 있다.
- 도구는 빠르게 바뀐다. 단원을 시작할 때마다 튜터가 패키지 안 문서나 공식 문서로 API를 확인하고 버전을 고정한 뒤 [PROGRESS.md](PROGRESS.md)에 적는다.

자세한 규칙은 [AGENTS.md](AGENTS.md), 단원 목록은 [CURRICULUM.md](CURRICULUM.md), 현재 위치는 [PROGRESS.md](PROGRESS.md)의 `## 현재`가 정본이다.

## 튜터에게 이렇게 말하면 된다

```text
공부 시작하자               → 권장 순서대로 다음 단원
공부 이어서 하자            → PROGRESS의 현재 위치부터
F3-1부터 하자               → 그 단원으로 바로 이동
F1-10은 건너뛰자            → 건너뜀으로 기록하고 다음 단원
Mastra는 나중에 할래        → F3·F4를 건너뜀으로 기록
이건 이미 알아              → 예제 한 번만 실행하고 완료
오늘 여기까지               → 지금 상태를 커밋·푸시
```

## 빠른 시작

```bash
./scripts/setup.sh      # 도구 확인 + .env 준비 (전역 설치는 하지 않음)
(cd ts-lab && npm ci)   # AI SDK·Flue 실습 의존성
./scripts/check.sh      # 문서·진도·비밀값·경로 검사 + 실습 폴더 테스트
```

Windows PowerShell에서는 `powershell -ExecutionPolicy Bypass -File scripts/check.ps1`를 쓴다.

## 단원 지도

```text
C1  Cloudflare 비서  (21) 무료 플랜: 채팅·기억·일정·도구·RAG·MCP·배포
F0  공통 바탕       (3)  에이전트 = 모델 호출 + 도구 + 반복
F1  AI SDK Core     (17) 호출·스트리밍·구조화 출력·미들웨어·테스트
F2  AI SDK 에이전트 (19) 도구·루프·승인·MCP·메모리·워크플로
F3  Mastra 에이전트 (11) Agent·도구·메모리·guardrail·Studio
F4  Mastra 워크플로 (14) 단계·분기·중단/재개·평가·서버
F5  Flue 기초       (11) 하네스·샌드박스·스킬·하위 작업·훅
F6  Flue 운영       (11) 워크플로·지속성·관찰·평가·배포
F7  PydanticAI 기초 (12) Agent·output_type·deps·도구·테스트 모델
F8  PydanticAI 심화 (13) capabilities·승인·MCP·graph·Evals
F9  비교와 선택     (4)  같은 과제를 네 도구로, 결정 기록
```

`(선택)`이 붙은 단원은 실험 기능이거나 추가 계정·설치가 필요한 것이다.

## 폴더 구조

```text
dev-lab/ (learn/ax-agent-frameworks)
├── README.md · CURRICULUM.md · PROGRESS.md · AGENTS.md · CLAUDE.md
├── STUDY_ROADMAP.md          # 저장소 전체 과목 로드맵
├── TOOLS_CHEATSHEET.md       # 단원마다 쌓는 도구별 "언제·어떻게" 요약
├── .env.example              # API 키 자리 (실제 값은 .env, 커밋 금지)
├── scripts/
│   ├── setup.sh              # 도구 확인 · .env 준비
│   ├── check.sh              # 통합 검사 (Linux·macOS·WSL)
│   └── check.ps1             # 통합 검사 (Windows)
├── docs/audio/               # 오디오 오버뷰용 문서 17편과 Gemini 프롬프트
├── cf-lab/                   # C1-2에서 생성: Cloudflare Agents SDK 무료 비서
├── ts-lab/                   # AI SDK(F0~F2) · Flue(F5·F6). PaperDesk fixture, 게이트웨이 연결
├── playground/               # Flue 검수·MCP 실습이 읽는 대상 CLI
├── mastra-lab/               # F3-1에서 생성: Mastra
└── py-lab/                   # F7-1에서 생성: PydanticAI
```

`ts-lab/`과 `playground/`는 `learn/ax-agent-tools`에서 이어 왔다. 그 과목의 진도와 비용 기록은 그 브랜치에 있다.

## 비용과 안전 경계

- **유료 API 호출은 학습자가 직접 실행한다.** 튜터는 실행 전에 예상 비용의 크기를 알려 주고, 실행 후 실제 사용량을 `PROGRESS.md`의 `비용 기록`에 남긴다.
- C1은 Cloudflare 무료 플랜 안에서 하고, 모델만 학습자의 DeepSeek API 키로 부른다(단원당 수 원 이하). 무료 모델인 Workers AI의 GLM-4.7-Flash는 C1-6에서 비교한다.
- F 단계의 기본 모델은 비용이 낮은 DeepSeek API이고, 호출은 Cloudflare AI Gateway를 거쳐 로그로 확인한다. 대부분의 단원은 몇 원 이하다.
- API 키·토큰은 `.env`에만 두고 커밋하지 않는다. `check.sh`가 키 모양의 문자열을 검사한다.
- 파일·셸 도구를 가진 에이전트는 `playground/`나 전용 컨테이너 안만 보게 한다.
- 전역 설치는 자동으로 하지 않는다. 필요한 라이브러리는 실습 폴더에 버전을 고정해 설치한다.

## 완료 기준

- `PROGRESS.md`의 모든 단원이 `완료` 또는 `건너뜀`이고, 완료한 단원에는 증거가 있다.
- `TOOLS_CHEATSHEET.md`에 네 도구의 "언제 쓰나·어떻게 쓰나·주의점"이 내 실행 기록을 근거로 정리되어 있다.
- F9-3의 결정 기록이 있다(F9를 건너뛰었다면 치트시트 마지막 절로 대신한다).
- `./scripts/check.sh`가 통과한다.
