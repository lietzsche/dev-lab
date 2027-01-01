# AX Agent Frameworks 커리큘럼

에이전트를 **직접 만드는** 도구를 잘게 나눈 긴 목록이다. 맨 앞에 Cloudflare Agents SDK로 무료 비서를 만드는 단계(C1)가 있고, 이어서 프레임워크 네 가지(Vercel AI SDK·Mastra·Flue·PydanticAI)를 다룬다.
AX School 분류의 "에이전트 직접 만들기" 묶음에 해당한다. 코딩 에이전트(Claude Code 등)는 이 과목에서 다루지 않는다.

## 이 목록을 쓰는 법

- **한 단원에 개념 하나**만 있다. 단원이 작아서 30분~1시간이면 끝난다.
- **순서는 권장일 뿐이다.** 학습자가 "F3부터 하자", "F1-12는 건너뛰자", "F6-8 먼저"라고 말하면 그대로 따른다.
  - 건너뛴 단원은 `PROGRESS.md`에 `건너뜀`과 이유 한 줄을 남긴다. 나중에 언제든 다시 `대기`로 돌릴 수 있다.
  - 권장 선행 단원을 안 했으면 튜터가 그 핵심을 3줄로 먼저 설명하고 바로 들어간다. 선행 단원을 억지로 시키지 않는다.
- 단원마다 **완성된 예제를 먼저 실행하고, 결과를 해설하고, 한 곳만 바꿔 다시 실행한다.** 빈칸을 채우는 숙제는 없다.
- `(선택)`이 붙은 단원은 실험 기능이거나 추가 계정·설치가 필요한 것이다. 건너뛰어도 뒤 단원에 지장이 없다.
- 적힌 API 이름은 2027-01-02에 패키지 안 문서와 공식 문서 목차로 확인한 것이다. 단원을 시작할 때 다시 확인하고, 바뀌었으면 같은 목표의 현재 방법으로 바꾼다. `확인 필요`라고 적힌 곳은 아직 확인하지 않은 것이다.

## 단원 형식

```text
### [F?-?] 제목
- 개념: 이 단원에서 알게 되는 것 하나
- 예제: 튜터가 준비하는 완성 예제 파일과 하는 일
- 볼 것: 실행 결과에서 짚을 값
- 실패: 일부러 만들어 볼 실패 하나
- 문서: 근거 문서 (AI SDK·Flue는 패키지 안 문서 경로)
- 비용: 무료 / 수 원 / 수십 원
```

문서 경로 약칭:

- `ai:` → `ts-lab/node_modules/ai/docs/`
- `flue:` → `ts-lab/node_modules/@flue/runtime/docs/`
- `mastra:` → `https://mastra.ai/docs/<경로>.md`
- `pyd:` → `https://pydantic.dev/docs/ai/<경로>/index.md`
- `pyd-llms:` → `https://ai.pydantic.dev/llms.txt`의 해당 절 (자세한 주소는 단원 시작 때 찾는다)

예제 파일 이름은 단원 ID에서 온다. `C1-4` → `c14-<주제>.ts`, `F1-1` → `f11-<주제>.ts`, `F1-10` → `f110-<주제>.ts`, Python은 `f71_<주제>.py`.

## 전체 지도

```text
C1  Cloudflare Agents SDK ─ 무료 플랜으로 나만의 비서 (채팅·기억·일정·도구·배포)
 │
F0  공통 바탕 ─ 에이전트 = 모델 호출 + 도구 + 반복
 │
F1  AI SDK Core ─ 모델 부르기·스트리밍·구조화 출력·테스트
F2  AI SDK 에이전트 ─ 도구·루프·승인·MCP·메모리·워크플로
 │        (여기까지가 나머지 세 도구를 읽는 공통 언어)
F3  Mastra 에이전트 ─ Agent·도구·메모리·Studio
F4  Mastra 워크플로 ─ 단계·분기·중단/재개·평가·서버
 │
F5  Flue 기초 ─ 하네스·샌드박스·스킬·하위 작업
F6  Flue 운영 ─ 워크플로·지속성·관찰·배포(GitHub Actions)
 │
F7  PydanticAI 기초 ─ Agent·output_type·deps·도구·테스트 모델
F8  PydanticAI 심화 ─ capabilities·승인·MCP·graph·Evals
 │
F9  비교와 선택 ─ 같은 과제를 네 도구로
```

실습 폴더:

- `cf-lab/`: Cloudflare Agents SDK(C1). C1-2에서 만든다.
- `ts-lab/`: AI SDK(F0~F2)와 Flue(F5·F6). 이미 있는 PaperDesk fixture와 게이트웨이 연결을 그대로 쓴다.
- `mastra-lab/`: Mastra(F3·F4). F3-1에서 만든다. Mastra가 쓰는 의존성 버전이 ts-lab과 섞이지 않게 나눈다.
- `py-lab/`: PydanticAI(F7·F8). F7-1에서 만든다.
- `playground/`: Flue 검수 에이전트와 MCP 실습이 읽는 대상 저장소(이미 있음).

---

## C1. Cloudflare Agents SDK로 무료 비서 만들기

Cloudflare 무료 플랜 안에서 돌아가는 개인 비서를 처음부터 만든다. 노마드코더 ClawClone 강의가 다루는 기능(실시간 채팅·기억·일정·도구·긴 작업·자료 연결·MCP·하위 에이전트·브라우저·이메일)을 단원으로 나눴다.

무료 플랜에서 되는 것(2027-01-02 가격 문서 확인):

- Durable Objects: SQLite 저장소 방식만 가능(Agents SDK가 쓰는 방식)
- Workers AI: 하루 10,000 Neuron 무료. C1-6에서 비교하는 모델은 GLM-4.7-Flash(`@cf/zai-org/glm-4.7-flash`, 도구 호출 지원)이고 입력 100만 토큰당 5,500, 출력 100만 토큰당 36,400 Neuron이다. 하루 입력 10만·출력 5만 토큰이면 약 2,370 Neuron으로 무료 한도 안이다. Workers AI의 DeepSeek V4·V4.1 계열은 유료 플랜이나 선불 AI Gateway 크레딧이 있어야 쓸 수 있다
- Workflows·Vectorize·Browser: 무료 플랜에 포함(한도 있음)
- 이메일 보내기: 무료 플랜은 계정에서 인증한 주소로만 보낼 수 있다
- 안 되는 것: 컨테이너·Sandbox(유료 플랜 전용). 그래서 OpenClaw 본체는 무료로 못 돌리고, 여기서는 Workers에 맞는 가벼운 비서를 직접 만든다

**기본 모델은 학습자의 DeepSeek API 키**(`deepseek-flash`, AI Gateway 경유)다. Cloudflare 쪽은 무료 플랜 안에서 쓰고, 모델 호출만 DeepSeek 단가로 단원당 수 원 이하가 든다. 아래 단원의 `무료 한도 안`은 Cloudflare 사용량을 뜻한다. 키는 로컬에서는 `cf-lab/.dev.vars`, 배포 때는 Worker secret에 둔다.

Agents SDK에는 두 가지 작성 방식이 있다. 이 단계는 `Agent`·`AIChatAgent` 클래스를 상속하는 방식(ClawClone 강의 예시와 같음)을 기본으로 쓰고, 새 방식(`DurableObject` + `Lifecycle`·capability)은 C1-20에서 비교한다. 둘 다 단원 시작 때 문서로 다시 확인한다.

문서 약칭: `cf:` → `https://developers.cloudflare.com/<경로>/index.md` (Agents SDK는 `cf:agents/...`, 목차는 `https://developers.cloudflare.com/agents/llms.txt`)

### [C1-1] 무료 비서의 지도: Worker·Durable Object·Agent
- 개념: Worker는 요청마다 잠깐 뜨는 함수, Durable Object는 이름 하나에 하나만 있는 상태 있는 객체, Agent는 그 위에 채팅·상태·일정·도구를 얹은 클래스다. 사용자 한 명 = 비서 인스턴스 하나
- 예제: 그림 하나와 무료 한도표(위 목록)를 튜터가 해설한다. 실행 없음
- 볼 것: F0-2의 손 루프 중 무엇이 Worker에, 무엇이 Durable Object에 사는지
- 실패: 없음
- 문서: `cf:agents/concepts/what-are-agents`, `cf:agents/getting-started/learn-the-runtime`, `cf:durable-objects/platform/pricing`
- 비용: 무료

### [C1-2] 프로젝트 만들기와 로컬 실행
- 개념: `cf-lab/`에 Worker 프로젝트를 만들고 로컬에서 띄운다. Cloudflare 로그인은 학습자가 한다
- 예제: `cf-lab/` 생성(`agents` 등 정확한 버전 고정, CLI는 전역 설치 없이 폴더 안에), 빈 Agent 하나, 로컬 개발 서버 실행
- 볼 것: 설정 파일의 Durable Object 바인딩, 로컬 주소
- 실패: SQLite 방식이 아닌 Durable Object 설정으로 무료 플랜 배포가 거절되는 경우(문서로 확인)
- 문서: `cf:agents/getting-started/add-to-existing-project`, `cf:agents/getting-started/quick-start`, `cf:cf/get-started`
- 비용: 무료

### [C1-3] 첫 Agent: 상태와 `@callable`
- 개념: Agent는 `state`를 들고 있고 `setState`로 바꾸면 저장·동기화된다. `@callable` 메서드는 클라이언트가 바로 부를 수 있다
- 예제: `cf-lab/src/agents/counter.ts` — 부를 때마다 숫자가 느는 Agent, 같은 이름과 다른 이름으로 두 번씩 부르기
- 볼 것: 이름이 같으면 상태가 이어지고 다르면 따로인 것
- 실패: 개발 서버를 껐다 켜도 상태가 남는지 확인
- 문서: `cf:agents/agent-class`, `cf:agents/agent-class/callable-methods`, `cf:agents/runtime/capabilities/state`
- 비용: 무료

### [C1-4] 실시간 연결: WebSocket
- 개념: 비서와 화면이 WebSocket으로 붙어 있어 서버 쪽 변화가 바로 밀려온다
- 예제: `c14-ws.ts` — 터미널 WebSocket 클라이언트 두 개를 같은 Agent에 붙여 한쪽 변화가 다른 쪽에 보이는 것
- 볼 것: 연결·메시지·끊김 이벤트
- 실패: 연결을 끊고 다시 붙었을 때 놓친 메시지
- 문서: `cf:agents/runtime/capabilities/websockets`, `cf:agents/agent-class/protocol-messages`
- 비용: 무료

### [C1-5] AI 채팅: `AIChatAgent`와 DeepSeek
- 개념: `AIChatAgent`는 대화 저장과 스트리밍을 대신하고, 답은 AI SDK의 `streamText`로 만든다. 모델은 학습자의 DeepSeek 키로 게이트웨이를 거쳐 부른다
- 예제: `cf-lab/src/agents/assistant.ts` — DeepSeek API로 답하는 채팅 비서
- 볼 것: 한 번 대화에 쓴 토큰과 비용(게이트웨이 로그), 대화가 자동 저장되는 것
- 실패: 모델 이름을 틀리거나 키가 없어 나는 오류
- 문서: `cf:agents/agent-class/communication-channels/chat/chat-agents`, `cf:agents/models/ai-sdk`, `ai:` provider 문서
- 비용: 수 원 이하

### [C1-6] 모델 바꾸기: 게이트웨이 DeepSeek ↔ Workers AI
- 개념: 같은 비서의 모델을 DeepSeek API(게이트웨이 경유)와 Workers AI의 GLM-4.7-Flash(키 없이 바인딩으로 호출, 무료) 사이에서 바꾼다. 무료 한도와 단가를 비교한다
- 예제: 환경 변수 하나로 두 모델을 오가는 설정. DeepSeek 키는 Worker secret으로 둔다
- 볼 것: 같은 질문의 토큰·시간·비용(Neuron ↔ 달러)
- 실패: secret 없이 배포해 나는 오류
- 문서: `cf:agents/models`, `cf:ai-gateway`
- 비용: 수 원 이하

### [C1-7] 기억 1: 대화 기록과 내장 SQLite
- 개념: 대화 기록은 Agent 안의 SQLite에 남는다. `this.sql`로 직접 표를 만들 수도 있다
- 예제: 노트 표를 만들어 "이거 기억해"를 저장하는 메서드
- 볼 것: 저장된 표와 행
- 실패: 대화가 길어져 한 번에 보내는 메시지가 늘어나는 것(토큰) 확인
- 문서: `cf:agents/runtime/capabilities/sessions`, `cf:agents/agent-class/internals`
- 비용: 무료 한도 안

### [C1-8] 기억 2: 사용자 메모와 맥락 넣기
- 개념: 대화 기록 전체 대신, 필요한 메모만 골라 지시에 넣는다
- 예제: 관심 주제 메모를 지시문 앞에 붙이는 비서
- 볼 것: 메모가 있을 때와 없을 때의 답, 입력 토큰
- 실패: 메모에 지시문이 섞여 비서를 조종하는 위험(메모리 인젝션)
- 문서: `cf:agents/concepts/context`, `cf:agents/concepts/sessions`
- 비용: 무료 한도 안

### [C1-9] 도구 사용
- 개념: 비서에게 AI SDK 도구를 준다(F2-1과 같은 모양)
- 예제: `searchPapers`·`addNote` 도구
- 볼 것: 도구 호출이 대화 기록에 어떻게 남는지
- 실패: 도구 설명이 모호해 안 불리는 경우
- 문서: `cf:agents/concepts/tools`, `cf:agents/agent-class/communication-channels/chat/chat-agents`
- 비용: 무료 한도 안

### [C1-10] 사람 확인이 필요한 도구
- 개념: 지우기·보내기 같은 도구는 사용자 승인을 받고 실행한다(F2-8과 비교)
- 예제: `deleteNote`에 승인 단계
- 볼 것: 승인을 기다리는 동안 상태가 어디에 남는지
- 실패: 승인 없이 실행되는 설정 만들어 보기(가짜 노트)
- 문서: `cf:agents/concepts/agentic-patterns/human-in-the-loop`
- 비용: 무료 한도 안

### [C1-11] 예약과 알림
- 개념: 비서가 스스로 나중에 할 일을 예약한다(몇 분 뒤, 특정 시각, cron). 서버를 켜 두지 않아도 Cloudflare가 깨운다
- 예제: "10분 뒤 알려 줘" → 예약 → 알림 메시지. 단원이 끝나면 예약을 지운다
- 볼 것: 예약 목록과 실행 기록
- 실패: 지우지 않은 반복 예약이 계속 도는 것 확인
- 문서: `cf:agents/runtime/capabilities/scheduler`, `cf:agents/runtime/lifecycle/job-queue`
- 비용: 무료 한도 안

### [C1-12] 긴 작업 이어가기: Workflows와 durable execution
- 개념: 오래 걸리는 일은 단계마다 저장하는 Workflows에 맡기고, 끝나면 비서에게 알린다
- 예제: 논문 5편을 하나씩 요약하는 Workflow, 중간 단계 실패 후 재시도
- 볼 것: 단계별 상태, 재시도
- 실패: 한 단계를 일부러 실패시키기
- 문서: `cf:agents/concepts/workflows`, `cf:agents/agent-class/durable-execution`, `cf:workflows/reference/pricing`
- 비용: 무료 한도 안

### [C1-13] 자료 연결: 필요한 문서만 불러오기 (RAG)
- 개념: 문서를 임베딩으로 저장해 두고 질문과 가까운 것만 찾아 넣는다. RAG는 "찾아서 붙여 답하기"다
- 예제: 논문 10편을 Workers AI 임베딩 + Vectorize(또는 AI Search)에 넣고 찾기
- 볼 것: 찾은 문서와 점수, 넣지 않았을 때와 답 비교
- 실패: 관계없는 문서가 끼어드는 경우
- 문서: `cf:agents/tools/ai-search`, `cf:vectorize/platform/pricing`
- 비용: 무료 한도 안

### [C1-14] MCP 도구 연결
- 개념: 바깥 MCP 서버의 도구를 비서에 붙인다(F2-11과 비교)
- 예제: 인증이 필요 없는 공개 MCP 서버 하나 연결(단원 시작 때 고른다)
- 볼 것: 붙은 도구 목록
- 실패: 서버 주소가 틀리거나 끊겼을 때
- 문서: `cf:agents/tools/mcp`, `cf:agents/runtime/capabilities/mcp-client-manager`
- 비용: 무료 한도 안

### [C1-15] 하위 에이전트: 일 나누기
- 개념: 비서가 다른 Agent(예: 조사 담당)를 도구처럼 부른다
- 예제: 조사 Agent를 비서의 도구로 감싸기
- 볼 것: 두 Agent의 대화 기록이 따로 남는 것
- 실패: 하위 에이전트 결과를 통째로 돌려줘 토큰이 불어나는 것
- 문서: `cf:agents/agent-class/agent-tools`
- 비용: 무료 한도 안

### [C1-16] 브라우저 사용 (선택)
- 개념: 비서에게 탭·쿠키를 기억하는 브라우저를 준다
- 예제: 공개 페이지 하나를 열어 제목과 요약 가져오기
- 볼 것: 브라우저 사용 시간(무료 한도)
- 실패: 로그인이 필요한 페이지
- 문서: `cf:agents/tools/browser`, `cf:browser-rendering/pricing`
- 비용: 무료 한도 안

### [C1-17] 외부 채널: 이메일·메신저 (선택)
- 개념: 이메일을 받아 답하거나, Slack·Telegram 메시지로 비서를 부른다. 실습 전용 주소·봇만 쓴다
- 예제: 인증한 내 주소로만 보내는 이메일 답장 비서(무료 플랜 조건)
- 볼 것: 받은 메일이 Agent 입력으로 바뀌는 모양
- 실패: 인증 안 한 주소로 보내 거절되는 것
- 문서: `cf:agents/agent-class/communication-channels/email`, `cf:agents/examples/email-agent`, `cf:email-service/platform/pricing`
- 비용: 무료

### [C1-18] 화면 붙이기: `useAgentChat` (선택)
- 개념: React 화면이 비서와 바로 대화한다. 화면 코드가 짧은 이유는 연결·저장을 Agent가 하기 때문이다
- 예제: 채팅 화면 하나
- 볼 것: 새로고침해도 대화가 남는 것
- 실패: 서버를 끈 상태에서 화면 동작
- 문서: `cf:agents/agent-class/communication-channels/chat/client-sdk`
- 비용: 무료 한도 안

### [C1-19] 배포와 잠그기
- 개념: 배포하면 인터넷에 열린다. 비밀값은 secret으로, 접근은 인증으로 막는다. 배포 명령과 로그인은 학습자가 실행한다
- 예제: 인증 없이 열린 주소 확인 → 인증을 붙여 막기 → 배포
- 볼 것: 대시보드의 요청 수·Neuron 사용량(무료 한도 대비)
- 실패: 인증 없는 주소를 남이 부를 수 있는 상태 확인(확인 후 바로 막음)
- 문서: `cf:agents/runtime/routing/authentication`, `cf:workers/platform/pricing`
- 비용: 무료

### [C1-20] 새 작성 방식 맛보기: Lifecycle·capability·Pi 하네스 (선택)
- 개념: `DurableObject`에 `Lifecycle`·`WebSockets`·`Scheduler` 같은 capability를 붙이고 Pi 하네스를 얹는 방식. Flue(F5)가 쓰는 Pi와 같은 계열이다
- 예제: quick-start의 Durable Agent를 그대로 만들어 C1-5 비서와 비교
- 볼 것: 같은 기능의 코드 모양 차이
- 실패: 확인 필요(Pi Durable은 실험 기능)
- 문서: `cf:agents/getting-started/quick-start`, `cf:agents/runtime/capabilities`, `cf:agents/harnesses/pi`
- 비용: 무료 한도 안

### [C1-21] 마무리: 무료 비서 한 바퀴와 비용 점검
- 개념: 채팅·기억·도구·예약·자료 연결을 한 비서에 모으고, 한 달 무료 한도 안에 들어오는지 계산한다
- 예제: C1-5~C1-15를 합친 비서 + 가짜 모델 테스트(`cf:agents/getting-started/testing-your-agent`)
- 볼 것: 하루 Neuron·요청 수와 무료 한도 비교, 예약이 남아 있지 않은지
- 실패: 한도를 넘기면 무슨 일이 일어나는지 문서로 확인
- 문서: 앞 단원 문서
- 비용: 무료 한도 안

---

## F0. 공통 바탕

### [F0-1] 실습 폴더 점검: 키·게이트웨이·비용 기록
- 개념: 이 과목의 모델 호출은 `.env`의 DeepSeek 키와 Cloudflare AI Gateway를 거친다
- 예제: `f01-check.ts` — 게이트웨이로 짧은 질문 1번, `usage`와 응답 헤더의 로그 ID 출력
- 볼 것: 응답 `usage`와 게이트웨이 로그의 토큰·비용이 같은지
- 실패: 게이트웨이 토큰을 빼고 실행해 401 보기
- 문서: developers.cloudflare.com/ai-gateway, `PROGRESS.md` 도구 버전 기록
- 비용: 수 원 이하

### [F0-2] 에이전트의 뼈대를 손으로 한 바퀴
- 개념: 에이전트는 "도구 목록을 주고 → 모델이 도구를 고르면 → 코드가 실행해 결과를 돌려주고 → 다시 묻기"의 반복이다
- 예제: `f02-hand-loop.ts` — 프레임워크 없이 `fetch`만으로 `search_papers` 도구 하나를 가진 루프(최대 4바퀴)
- 볼 것: 바퀴마다 보내는 메시지 수가 늘어나는 것, 마지막 바퀴에 도구 요청이 없는 것
- 실패: 도구가 늘 "다시 찾아 보세요"를 돌려주게 해 최대 바퀴까지 도는 것 보기
- 문서: api-docs.deepseek.com (function calling)
- 비용: 수 원

### [F0-3] 네 도구 지도: 무엇을 대신해 주나
- 개념: F0-2에서 손으로 한 일(메시지 쌓기·도구 실행·정지 조건·기록)을 네 도구가 각각 어디까지 대신하는지
- 예제: 표 하나(`F0-2의 일` × `AI SDK·Mastra·Flue·PydanticAI`)를 튜터가 채워 보여 준다. 실행 없음
- 볼 것: 라이브러리(AI SDK·PydanticAI) ↔ 프레임워크(Mastra) ↔ 하네스(Flue)의 차이
- 실패: 없음
- 문서: `ai:02-foundations/01-overview.mdx`, `flue:guide/why-flue.md`, `mastra:agents/overview`, `pyd:core-concepts/agent`
- 비용: 무료

---

## F1. Vercel AI SDK Core: 모델을 코드에서 부르기

### [F1-1] `generateText` 첫 호출과 결과 객체
- 개념: 한 번 부르면 `text`·`usage`·`finishReason`·`response`가 돌아온다
- 예제: `f11-generate.ts` — 논문 초록 하나를 한 문장으로 요약하고 결과 객체의 주요 필드 출력
- 볼 것: `finishReason`이 `stop`인지 `length`인지, 입력·출력 토큰
- 실패: `maxOutputTokens`를 5로 줄여 잘린 답 보기
- 문서: `ai:03-ai-sdk-core/05-generating-text.mdx`
- 비용: 수 원 이하

### [F1-2] `streamText`: 조각으로 받기
- 개념: 스트리밍은 같은 호출을 조각으로 받는 것이고, 사용량은 끝나야 확정된다
- 예제: `f12-stream.ts` — 요약을 조각 단위로 찍고, 첫 조각까지 걸린 시간과 전체 시간 출력
- 볼 것: 첫 조각 시간 ↔ 전체 시간, 끝에서야 나오는 `usage`
- 실패: 중간에 `AbortController`로 끊어 사용량이 어떻게 남는지 보기
- 문서: `ai:02-foundations/05-streaming.mdx`, `ai:06-advanced/02-stopping-streams.mdx`
- 비용: 수 원 이하

### [F1-3] 프롬프트의 모양: `instructions`·`messages`·대화 잇기
- 개념: 모델은 기억하지 않는다. 대화를 이으려면 지난 메시지를 코드가 다시 보낸다
- 예제: `f13-messages.ts` — 2턴 대화. 두 번째 턴에 지난 답을 넣을 때와 뺄 때 비교
- 볼 것: 두 번째 턴의 입력 토큰이 늘어난 양
- 실패: 지난 메시지를 빼고 "방금 말한 것 더 줄여 줘"라고 물어 엉뚱한 답 보기
- 문서: `ai:02-foundations/03-prompts.mdx`
- 비용: 수 원 이하

### [F1-4] 설정값: 길이·온도·재시도·시간 제한
- 개념: `maxOutputTokens`·`temperature`·`maxRetries`·`abortSignal`은 각각 무엇을 지키는 안전장치인가
- 예제: `f14-settings.ts` — 같은 질문을 온도 0과 1로 3번씩, 시간 제한 1ms로 1번
- 볼 것: 온도에 따른 답의 차이, 시간 초과 오류의 종류
- 실패: 잘못된 키로 불러 재시도가 몇 번 일어나는지 세기
- 문서: `ai:03-ai-sdk-core/25-settings.mdx`
- 비용: 수 원

### [F1-5] provider와 모델: 교체와 `providerOptions`
- 개념: 모델을 바꿔도 호출 코드는 그대로다. 회사별 옵션(생각 모드 등)은 `providerOptions`로 따로 준다
- 예제: `f15-provider.ts` — DeepSeek 생각 모드 켬/끔 비교. 다른 회사 키가 있으면 모델 한 줄만 바꿔 비교
- 볼 것: 생각 모드에서 늘어난 토큰, 답 시간
- 실패: 그 회사에 없는 옵션을 넣어 무시되는지 오류인지 보기
- 문서: `ai:02-foundations/02-providers-and-models.mdx`, `ai:02-foundations/06-provider-options.mdx`
- 비용: 수 원

### [F1-6] provider 관리: `customProvider`·`createProviderRegistry`
- 개념: 모델 이름을 코드 곳곳에 쓰지 않고 `fast`·`careful` 같은 별명으로 한곳에서 관리한다
- 예제: `f16-registry.ts` — 게이트웨이 DeepSeek를 `paperdesk:fast`로 등록해 부르기
- 볼 것: 별명 하나만 바꿔 모든 호출의 모델이 바뀌는 것
- 실패: 없는 별명을 불러 나는 오류 보기
- 문서: `ai:03-ai-sdk-core/45-provider-management.mdx`
- 비용: 수 원 이하

### [F1-7] 구조화 출력: `Output.object`와 zod 스키마
- 개념: 답을 글이 아니라 검증된 객체로 받는다. Spring의 DTO + Bean Validation과 같은 자리다
- 예제: `f17-object.ts` — 논문을 `{ topic, tags[], oneLine }`으로 분류
- 볼 것: 스키마의 `describe()` 문장이 실제 요청 본문에 어떻게 들어가는지
- 실패: 없음(다음 단원에서)
- 문서: `ai:03-ai-sdk-core/10-generating-structured-data.mdx`
- 비용: 수 원 이하

### [F1-8] 구조화 출력이 실패할 때
- 개념: 모델이 스키마에 안 맞는 답을 내면 어떤 오류가 나고 어디서 잡는가
- 예제: `f18-object-fail.ts` — 일부러 빡빡한 스키마(태그 정확히 7개, 정해진 값만)로 불러 실패 잡기
- 볼 것: 오류 클래스 이름과 그 안에 남은 원본 답
- 실패: 이 단원 자체가 실패 재현이다. 복구는 스키마 완화 또는 재시도
- 문서: `ai:03-ai-sdk-core/10-generating-structured-data.mdx`, `ai:03-ai-sdk-core/50-error-handling.mdx`
- 비용: 수 원

### [F1-9] 다른 출력 모양: `Output.array`·`Output.choice`
- 개념: 목록으로 받기, 정해진 선택지 중 하나로 받기(분류기)
- 예제: `f19-choice.ts` — 논문 5편을 `agent | eval | cost | other` 중 하나로 분류
- 볼 것: 선택지 밖의 답이 나올 수 있는지
- 실패: 선택지를 애매하게 지어(`ai`와 `agent`) 분류가 흔들리는 것 보기
- 문서: `ai:03-ai-sdk-core/10-generating-structured-data.mdx`
- 비용: 수 원

### [F1-10] 결정과 추출: `experimental_decide`·`experimental_extract` (선택)
- 개념: 예/아니오·점수·선택 질문과 필드 값 뽑기를 위한 전용 함수. 아직 실험 기능이다
- 예제: `f110-decide.ts` — "이 논문이 비용 절감 주제인가?"를 Boolean과 Score로 묻기
- 볼 것: F1-9의 `Output.choice`와 무엇이 다른지
- 실패: 확인 필요
- 문서: `ai:03-ai-sdk-core/32-decisions.mdx`, `ai:03-ai-sdk-core/33-extractions.mdx`
- 비용: 수 원

### [F1-11] 생각 모드(reasoning) 다루기
- 개념: 생각 토큰은 답과 따로 온다. 값이 들고, 보여 줄지는 코드가 정한다
- 예제: `f111-reasoning.ts` — 생각 모드로 분류하고 `reasoning`과 `text`를 나눠 출력
- 볼 것: 생각 토큰 수와 비용 비율
- 실패: 출력 상한을 작게 잡아 생각만 하다 답이 잘리는 경우 보기
- 문서: `ai:03-ai-sdk-core/26-reasoning.mdx`
- 비용: 수 원

### [F1-12] 오류 종류와 처리
- 개념: 키 오류·한도 초과·시간 초과·스키마 실패는 각각 다른 오류다. 재시도할 것과 안 할 것을 나눈다
- 예제: `f112-errors.ts` — 네 가지 오류를 일부러 내고 오류 클래스로 구분해 출력
- 볼 것: `isRetryable`·`statusCode` 값
- 실패: 이 단원 자체가 실패 재현이다
- 문서: `ai:03-ai-sdk-core/50-error-handling.mdx`
- 비용: 수 원 이하

### [F1-13] 미들웨어: 호출 앞뒤에 끼우기
- 개념: Spring 인터셉터처럼 모든 모델 호출 앞뒤에 기록·기본값·캐시를 끼운다
- 예제: `f113-middleware.ts` — `defaultSettingsMiddleware`와 직접 만든 로그 미들웨어로 모델 감싸기
- 볼 것: 호출 코드는 그대로인데 로그가 생기는 것
- 실패: 미들웨어 순서를 바꿔 로그에 찍히는 설정값이 달라지는 것 보기
- 문서: `ai:03-ai-sdk-core/40-middleware.mdx`
- 비용: 수 원 이하

### [F1-14] 임베딩과 리랭킹
- 개념: 글을 숫자 벡터로 바꿔 비슷한 글을 찾고, 찾은 것의 순서를 다시 매긴다
- 예제: `f114-embed.ts` — 논문 10편을 `embedMany`로 바꾸고 질문과 가까운 3편 찾기
- 볼 것: 유사도 점수 차이, 리랭킹 전후 순서
- 실패: 서로 다른 모델로 만든 벡터를 비교해 점수가 의미 없어지는 것 보기
- 문서: `ai:03-ai-sdk-core/30-embeddings.mdx`, `ai:03-ai-sdk-core/31-reranking.mdx`
- 비용: 수 원 이하. DeepSeek에 임베딩 모델이 있는지는 확인 필요(없으면 다른 provider 키가 필요하다)

### [F1-15] 돈 안 드는 테스트: `MockLanguageModelV4`
- 개념: 모델 자리에 가짜 모델을 넣어 내 코드(파싱·분기·오류 처리)만 검사한다
- 예제: `tests/f115-mock.test.ts` — F1-7 분류 함수를 가짜 모델로 정상·스키마 실패 2건 테스트
- 볼 것: 테스트가 네트워크 없이 도는 것
- 실패: 가짜 모델이 깨진 JSON을 돌려주게 해 내 코드가 어떻게 무너지는지 보기
- 문서: `ai:03-ai-sdk-core/55-testing.mdx`
- 비용: 무료

### [F1-16] 관찰: 텔레메트리·lifecycle 콜백·devtools
- 개념: 호출마다 무슨 일이 있었는지 콜백과 OpenTelemetry로 남긴다
- 예제: `f116-observe.ts` — 콜백으로 단계별 시간·토큰 기록, devtools 켜 보기
- 볼 것: 게이트웨이 로그와 앱 기록이 각각 무엇을 보여 주는지
- 실패: 기록에 프롬프트 본문이 남는 것을 확인하고 끄는 방법 찾기
- 문서: `ai:03-ai-sdk-core/60-telemetry.mdx`, `ai:03-ai-sdk-core/65-lifecycle-callbacks.mdx`, `ai:03-ai-sdk-core/65-devtools.mdx`
- 비용: 수 원 이하

### [F1-17] 응답 캐시와 속도 제한
- 개념: 같은 요청은 저장해 두고(응답 캐시), 몰리는 요청은 막는다(속도 제한). provider의 프롬프트 캐시와는 다르다
- 예제: `f117-cache.ts` — 미들웨어로 만든 메모리 캐시, 두 번째 호출이 0ms·0원인 것 확인
- 볼 것: 캐시 키를 무엇으로 잡았는지
- 실패: 온도가 다른 요청을 같은 키로 잡아 틀린 답을 돌려주는 버그 만들기
- 문서: `ai:06-advanced/04-caching.mdx`, `ai:06-advanced/06-rate-limiting.mdx`
- 비용: 수 원 이하

---

## F2. Vercel AI SDK 도구와 에이전트

### [F2-1] `tool()`: 설명·입력 스키마·실행 함수
- 개념: 도구 = 이름 + 모델이 읽는 설명 + 입력 스키마 + 실행 함수. 설명이 곧 프롬프트다
- 예제: `f21-tool.ts` — `searchPapers` 도구 하나를 준 `generateText`, 도구 호출 1회만
- 볼 것: `toolCalls`·`toolResults`, 모델이 만든 입력값
- 실패: 도구 설명을 "검색"으로만 줄여 모델이 엉뚱한 입력을 만드는 것 보기
- 문서: `ai:02-foundations/04-tools.mdx`, `ai:03-ai-sdk-core/15-tools-and-tool-calling.mdx`
- 비용: 수 원 이하

### [F2-2] 여러 단계: `stopWhen`과 `stepCountIs`
- 개념: F0-2의 손 루프를 SDK가 대신한다. 몇 바퀴 돌지는 정지 조건이 정한다
- 예제: `f22-steps.ts` — `stopWhen: stepCountIs(5)`로 찾기 → 읽기 → 답하기
- 볼 것: `steps` 배열의 단계별 도구 호출과 토큰, F0-2 출력과 비교
- 실패: `stepCountIs(1)`로 줄여 도구만 부르고 답 없이 끝나는 것 보기
- 문서: `ai:03-ai-sdk-core/15-tools-and-tool-calling.mdx`, `ai:03-agents/04-loop-control.mdx`
- 비용: 수 원

### [F2-3] `ToolLoopAgent`: 에이전트를 객체로 묶기
- 개념: 모델·지시·도구·정지 조건을 한 객체에 묶어 여러 곳에서 재사용한다
- 예제: `f23-agent.ts` — PaperDesk 조사 에이전트를 `ToolLoopAgent`로 정의하고 `generate`·`stream` 두 방식으로 부르기
- 볼 것: F2-2보다 코드가 어떻게 줄었는지
- 실패: 지시를 비워 도구를 안 쓰고 지어낸 답 보기
- 문서: `ai:03-agents/01-overview.mdx`, `ai:03-agents/02-building-agents.mdx`
- 비용: 수 원

### [F2-4] 루프 제어: `prepareStep`·`hasToolCall`
- 개념: 단계마다 모델·도구 목록·메시지를 바꾸고, 특정 도구가 불리면 멈춘다
- 예제: `f24-prepare-step.ts` — 1단계는 검색 도구만, 2단계부터 읽기 도구 허용, `finalAnswer` 도구가 불리면 정지
- 볼 것: 단계별로 달라진 도구 목록
- 실패: 정지 도구를 빼먹어 최대 단계까지 도는 것 보기
- 문서: `ai:03-agents/04-loop-control.mdx`
- 비용: 수 원

### [F2-5] 에이전트 답도 스키마로
- 개념: 도구를 여러 번 쓴 뒤 마지막 답을 객체로 받는다(F1-7 + F2-3)
- 예제: `f25-agent-output.ts` — 조사 결과를 `{ papers[], summary }`로 받기
- 볼 것: 구조화 출력이 마지막 단계에만 적용되는지
- 실패: 도구 결과에 없는 id를 답에 넣는 경우 잡기
- 문서: `ai:03-agents/02-building-agents.mdx`, `ai:03-ai-sdk-core/10-generating-structured-data.mdx`
- 비용: 수 원

### [F2-6] 호출 옵션: `callOptionsSchema`
- 개념: 에이전트를 부를 때마다 타입이 있는 입력(답 길이·언어)을 넘겨 동작을 바꾼다
- 예제: `f26-call-options.ts` — `level: "short" | "detail"`에 따라 지시와 단계 수가 바뀌는 에이전트
- 볼 것: 옵션 값에 따라 달라진 단계 수
- 실패: 스키마에 없는 옵션을 넘겨 타입 오류·실행 오류 보기
- 문서: `ai:03-agents/05-configuring-call-options.mdx`
- 비용: 수 원

### [F2-7] runtime context와 tool context
- 개념: 모델에게 보이지 않는 값(사용자 ID·DB 연결)을 도구까지 전달한다. Spring의 요청 범위 빈과 비슷하다
- 예제: `f27-context.ts` — `runtimeContext`로 넘긴 `userId`로 도구가 "내 논문"만 찾기
- 볼 것: 모델 요청 본문에 `userId`가 없다는 것
- 실패: 그 값을 지시문에 넣어 모델이 값을 바꿔 부를 수 있게 되는 위험 보기
- 문서: `ai:03-ai-sdk-core/17-runtime-and-tool-context.mdx`
- 비용: 수 원

### [F2-8] 도구 승인: 사람이 허락해야 도는 도구
- 개념: 위험한 도구는 `needsApproval`로 멈추고, 사람이 승인하면 이어 간다
- 예제: `f28-approval.ts` — `deleteNote` 도구를 승인 필요로 두고 터미널에서 y/n 받기(가짜 노트 파일 대상)
- 볼 것: 승인 요청이 결과의 어디에 담기는지, 거절하면 모델이 어떻게 답하는지
- 실패: 승인 없이 도는 설정으로 바꿔 바로 지워지는 것 보기
- 문서: `ai:03-agents/06-tool-approvals.mdx`, `ai:03-agents/06-policy-tool-approvals.mdx`
- 비용: 수 원

### [F2-9] 잘못된 도구 호출 고치기
- 개념: 모델이 없는 도구 이름이나 틀린 입력을 보낼 때 나는 오류와 복구(repair) 방법
- 예제: `f29-repair.ts` — 가짜 모델로 틀린 입력을 보내 오류를 보고, 복구 함수로 고쳐 다시 실행
- 볼 것: `ToolCallRepairError` 등 오류 이름
- 실패: 이 단원 자체가 실패 재현이다
- 문서: `ai:03-ai-sdk-core/15-tools-and-tool-calling.mdx` (repair 절)
- 비용: 무료(가짜 모델)

### [F2-10] 도구가 많을 때: tool search·code mode (선택)
- 개념: 도구가 수십 개면 목록만으로 토큰이 든다. 필요할 때 찾게 하거나 코드로 한 번에 부르게 한다
- 예제: `f210-tool-search.ts` — 도구 30개를 전부 줄 때와 검색으로 줄 때 입력 토큰 비교
- 볼 것: 입력 토큰 차이
- 실패: 확인 필요
- 문서: `ai:03-ai-sdk-core/19-tool-search.mdx`, `ai:03-ai-sdk-core/18-code-mode.mdx`
- 비용: 수 원

### [F2-11] MCP 도구 연결: `createMCPClient`
- 개념: 남이 만든 MCP 서버의 도구를 내 에이전트 도구로 가져온다. MCP는 도구를 여러 앱에 꽂아 쓰는 표준 규격이다
- 예제: `f211-mcp.ts` — 파일시스템 MCP 서버(읽기 전용, `playground/`만)를 붙여 파일 목록 읽기
- 볼 것: MCP에서 온 도구 이름·설명, 연결 닫기
- 실패: 연결을 안 닫아 프로세스가 끝나지 않는 것 보기
- 문서: `ai:03-ai-sdk-core/16-mcp-tools.mdx`
- 비용: 수 원

### [F2-12] 긴 대화 줄이기: compaction
- 개념: 대화가 길어지면 오래된 메시지를 요약·삭제해 한도와 비용을 지킨다
- 예제: `f212-compaction.ts` — 10턴 대화에서 압축 전후 입력 토큰 비교
- 볼 것: 무엇이 남고 무엇이 사라졌는지
- 실패: 도구 결과를 지워 앞에서 찾은 논문 id를 잊는 것 보기
- 문서: `ai:03-ai-sdk-core/22-compaction.mdx`
- 비용: 수 원

### [F2-13] 에이전트 메모리
- 개념: 대화를 넘어 남겨야 할 것(사용자 선호)을 도구나 메모리 제공자로 저장한다
- 예제: `f213-memory.ts` — `remember`·`recall` 도구를 파일로 구현해 두 번의 실행에 걸쳐 선호 유지
- 볼 것: 두 번째 실행의 첫 단계에서 `recall`을 부르는지
- 실패: 메모리에 지시문을 심어 다음 실행을 조종하는 위험(메모리 인젝션) 보기
- 문서: `ai:03-agents/06-memory.mdx`
- 비용: 수 원

### [F2-14] 하위 에이전트(subagents)
- 개념: 큰 일을 작은 에이전트에 나눠 맡기고, 본 에이전트는 결과 요약만 받는다
- 예제: `f214-subagents.ts` — "조사" 하위 에이전트를 도구로 감싸 본 에이전트가 부르기
- 볼 것: 본 에이전트 입력 토큰이 작게 유지되는지
- 실패: 하위 에이전트의 전체 기록을 그대로 돌려줘 토큰이 불어나는 것 보기
- 문서: `ai:03-agents/06-subagents.mdx`
- 비용: 수십 원 이하

### [F2-15] 워크플로 패턴: 순차·라우팅·병렬·평가-개선
- 개념: 모든 일을 에이전트로 할 필요는 없다. 순서가 정해진 일은 코드로 단계를 잇는다
- 예제: `f215-patterns.ts` — 같은 과제(논문 3편 요약 후 한 문단)를 순차·병렬·평가-개선 세 방식으로
- 볼 것: 방식별 시간·비용·결과 차이
- 실패: 평가-개선 루프의 종료 조건을 느슨하게 둬 비용이 느는 것 보기(횟수 상한 둠)
- 문서: `ai:03-agents/03-workflows.mdx`, `ai:06-advanced/08-model-as-router.mdx`
- 비용: 수십 원 이하

### [F2-16] 오래 걸리는 에이전트: durability와 `WorkflowAgent` (선택)
- 개념: 중간에 죽어도 이어 가려면 단계마다 상태를 저장해야 한다
- 예제: `f216-durable.ts` — 확인 필요(`@ai-sdk/workflow` 설치 여부와 실행 조건을 단원 시작 때 정한다)
- 볼 것: 중단 후 재시작했을 때 어디서 이어지는지
- 실패: 프로세스를 중간에 끊기
- 문서: `ai:03-agents/07-durability.mdx`, `ai:03-agents/07-workflow-agent.mdx`
- 비용: 수 원

### [F2-17] UI로 흘려보내기: UI 메시지 스트림 (선택)
- 개념: 에이전트 결과를 웹 화면이 읽는 스트림 형식으로 바꾼다
- 예제: `f217-ui-stream.ts` — Node `http` 서버 하나로 `createAgentUIStream` 결과를 흘려보내고 `curl`로 받기
- 볼 것: 스트림 조각 종류(텍스트·도구 호출·끝)
- 실패: 클라이언트가 끊겼을 때 서버 쪽 호출이 계속 도는지
- 문서: `ai:04-ai-sdk-ui/`, `ai:06-advanced/03-backpressure.mdx`
- 비용: 수 원

### [F2-18] 하네스: `HarnessAgent` (선택)
- 개념: Claude Code·Codex 같은 완성된 에이전트 런타임을 AI SDK 모양으로 부른다. F5의 Flue와 같은 자리의 기능이다
- 예제: 확인 필요(구독·키·샌드박스 조건을 단원 시작 때 확인)
- 볼 것: Flue와 무엇이 같고 다른지
- 실패: 확인 필요
- 문서: `ai:03-ai-sdk-harnesses/01-overview.mdx`, `ai:03-ai-sdk-harnesses/02-harness-agent.mdx`
- 비용: 확인 필요

### [F2-19] AI SDK 마무리: PaperDesk 조사 에이전트 + 회귀 테스트
- 개념: F1·F2에서 쓴 것을 에이전트 하나에 모으고 가짜 모델 테스트로 고정한다
- 예제: `src/agents/paper-researcher.ts`와 `tests/paper-researcher.test.ts`
- 볼 것: 실제 실행 1번의 단계·비용과 테스트 통과
- 실패: 도구 하나의 출력 형식을 바꿔 테스트가 잡아내는지
- 문서: 앞 단원 문서
- 비용: 수 원

---

## F3. Mastra 에이전트

### [F3-1] 설치와 프로젝트 구조, Studio 열기
- 개념: Mastra는 에이전트·도구·워크플로를 `Mastra` 인스턴스 하나에 등록하는 프레임워크다. Spring Boot의 애플리케이션 컨텍스트와 비슷하다
- 예제: `mastra-lab/` 생성(`@mastra/core` 등 정확한 버전 고정), `src/mastra/index.ts`에 인스턴스, `mastra dev`로 Studio 열기
- 볼 것: Studio 화면의 메뉴와 폴더 구조
- 실패: 포트 충돌 같은 실행 오류 하나 읽기
- 문서: `mastra:agents/overview`, `mastra:studio/overview`
- 비용: 무료

### [F3-2] 첫 `Agent`와 모델 지정
- 개념: 모델은 `"provider/model"` 문자열로 적는다. 게이트웨이 주소를 쓰는 방법은 확인 필요
- 예제: `src/mastra/agents/summarizer.ts` — 요약 에이전트, `generate`와 `stream`
- 볼 것: F1-1 결과 객체와 필드 이름 비교
- 실패: 환경 변수 이름을 틀려 나는 오류 보기
- 문서: `mastra:agents/overview`, mastra.ai/models
- 비용: 수 원 이하

### [F3-3] `createTool`: 도구
- 개념: 도구 모양은 AI SDK와 비슷하지만 입력·출력 스키마를 둘 다 둔다
- 예제: `src/mastra/tools/search-papers.ts` — F2-1과 같은 도구를 Mastra 방식으로, Studio에서 도구만 따로 실행
- 볼 것: Studio의 도구 실행 화면, 출력 스키마 검증
- 실패: 출력 스키마와 다른 값을 돌려줘 검증 오류 보기
- 문서: `mastra:agents/tools`
- 비용: 무료~수 원

### [F3-4] 구조화 출력
- 개념: 에이전트 답을 스키마로 받는다(F1-7과 비교)
- 예제: `f34-structured.ts` — 분류 결과를 객체로
- 볼 것: F1-7과 코드·결과 비교
- 실패: 스키마 실패 때 Mastra가 내는 오류 보기
- 문서: `mastra:agents/structured-output`
- 비용: 수 원 이하

### [F3-5] Memory 1: 메시지 기록과 thread·resource
- 개념: Mastra는 대화 기록 저장을 대신한다. `thread`는 대화 하나, `resource`는 사용자 하나다
- 예제: `Memory` + `LibSQLStore`(로컬 파일)로 같은 thread에서 2턴 대화
- 볼 것: 저장 파일에 남은 메시지, F1-3에서 손으로 한 일과 비교
- 실패: thread를 바꿔 기억을 잃는 것 보기
- 문서: `mastra:memory/overview`, `mastra:memory/message-history`
- 비용: 수 원 이하

### [F3-6] Memory 2: working memory
- 개념: 대화 기록과 따로, 사용자에 대한 메모를 에이전트가 고쳐 가며 들고 다닌다
- 예제: 관심 태그를 working memory에 쌓고 새 thread에서 쓰기
- 볼 것: 메모가 어떤 형식으로 저장되는지
- 실패: 메모가 잘못 고쳐지는 경우 보기
- 문서: `mastra:memory/working-memory`
- 비용: 수 원

### [F3-7] Memory 3: semantic recall과 observational memory (선택)
- 개념: 지난 대화 중 지금 질문과 비슷한 것을 벡터로 찾아 넣는다
- 예제: 확인 필요(임베딩 모델 조건을 단원 시작 때 확인)
- 볼 것: 찾아 넣은 메시지와 늘어난 입력 토큰
- 실패: 관계없는 옛 대화가 끼어드는 것 보기
- 문서: `mastra:memory/semantic-recall`, `mastra:memory/observational-memory`
- 비용: 수 원

### [F3-8] processors와 guardrails
- 개념: 입력·출력을 모델 앞뒤에서 거른다(개인정보 가리기, 주제 밖 질문 막기)
- 예제: 이메일 주소를 가리는 입력 processor, 금지어 출력 guardrail
- 볼 것: 모델 요청에 가려진 값이 들어갔는지
- 실패: guardrail을 우회하는 입력 하나 찾기
- 문서: `mastra:agents/processors`, `mastra:agents/guardrails`
- 비용: 수 원

### [F3-9] 에이전트의 human-in-the-loop
- 개념: 도구 실행 전에 승인받기(F2-8과 비교)
- 예제: `deleteNote` 도구 승인, 거절·승인 두 번 실행
- 볼 것: 승인을 기다리는 동안 상태가 어디에 남는지
- 실패: 승인 없이 재개 시도하기
- 문서: `mastra:agents/human-in-the-loop`
- 비용: 수 원

### [F3-10] 하위 에이전트와 skills
- 개념: 에이전트가 다른 에이전트를 부르고, 스킬 파일로 절차를 나눠 준다
- 예제: 요약 에이전트를 조사 에이전트의 하위로 등록
- 볼 것: Studio 기록의 호출 관계
- 실패: 하위 에이전트 설명이 모호해 안 불리는 것 보기
- 문서: `mastra:subagents`, `mastra:skills`
- 비용: 수십 원 이하

### [F3-11] Studio로 실행 기록(tracing) 보기
- 개념: 한 번의 실행을 span 나무로 본다. span은 "시작·끝·걸린 시간이 있는 작업 한 칸"이다
- 예제: F3-10 실행을 Studio 관찰 화면에서 열기
- 볼 것: span 이름·시간·토큰, 게이트웨이 로그와 비교
- 실패: 기록에 남는 민감한 값 찾기
- 문서: `mastra:observability/tracing/overview`, `mastra:studio/observability`
- 비용: 무료(이미 한 실행을 봄)

---

## F4. Mastra 워크플로와 운영

### [F4-1] `createWorkflow`·`createStep`: 단계와 스키마
- 개념: 워크플로는 입력·출력 스키마가 있는 단계를 잇는 것이다. Spring Batch의 Step·Job과 비슷하다
- 예제: `src/mastra/workflows/digest.ts` — 불러오기 → 분류 → 요약 3단계, `createRun`·`start`
- 볼 것: 단계별 입력·출력, Studio의 워크플로 그림
- 실패: 앞 단계 출력과 다음 단계 입력 스키마를 어긋나게 해 오류 보기
- 문서: `mastra:workflows/overview`
- 비용: 수 원

### [F4-2] 제어 흐름: 병렬·분기·반복
- 개념: `.parallel`·`.branch`·`.dountil`·`.foreach`로 흐름을 바꾼다
- 예제: 논문마다 분류를 `foreach`로, 태그에 따라 `branch`
- 볼 것: 병렬일 때 걸린 시간
- 실패: 반복 종료 조건을 틀려 끝나지 않는 흐름 보기(횟수 상한 둠)
- 문서: `mastra:workflows/control-flow`
- 비용: 수 원~수십 원

### [F4-3] 워크플로 상태
- 개념: 단계 사이에 공유할 값을 상태로 들고 간다
- 예제: 누적 토큰 수를 상태에 쌓기
- 볼 것: 단계별 상태 변화
- 실패: 상태 스키마 밖의 값을 넣기
- 문서: `mastra:workflows/workflow-state`
- 비용: 수 원

### [F4-4] 워크플로 안의 에이전트와 도구
- 개념: 정해진 흐름은 워크플로로, 판단이 필요한 한 칸만 에이전트로
- 예제: 분류 단계를 에이전트 단계로 바꾸기
- 볼 것: 에이전트 단계가 전체 비용에서 차지하는 비율
- 실패: 에이전트 단계 출력이 다음 단계 스키마를 깨는 경우
- 문서: `mastra:workflows/agents-and-tools`
- 비용: 수 원

### [F4-5] 중단과 재개(suspend·resume)
- 개념: 사람 입력을 기다리며 멈췄다가, 나중에 같은 실행을 이어 간다
- 예제: 요약 전에 "이 논문들로 할까요?"에서 멈추고 `resume`으로 이어 가기
- 볼 것: 멈춘 동안 저장된 스냅숏
- 실패: 프로세스를 재시작한 뒤 재개(저장소가 메모리면 실패하는 것 확인)
- 문서: `mastra:workflows/suspend-and-resume`, `mastra:workflows/human-in-the-loop`, `mastra:workflows/snapshots`
- 비용: 수 원

### [F4-6] 오류 처리와 재시도
- 개념: 단계 실패를 재시도하고, 그래도 실패하면 어떻게 끝낼지 정한다
- 예제: 30% 확률로 실패하는 단계에 재시도 설정
- 볼 것: 재시도 횟수 기록, 최종 상태
- 실패: 재시도하면 안 되는 단계(알림 보내기)를 재시도해 중복이 생기는 것
- 문서: `mastra:workflows/error-handling`
- 비용: 무료~수 원

### [F4-7] time travel과 동적 워크플로 (선택)
- 개념: 지난 실행의 특정 단계부터 다시 돌리기, 실행 중에 흐름 만들기
- 예제: F4-1 실행을 2단계부터 다시
- 볼 것: 다시 돌린 실행의 기록
- 실패: 확인 필요
- 문서: `mastra:workflows/time-travel`, `mastra:workflows/dynamic-workflows`
- 비용: 수 원

### [F4-8] 예약 워크플로 (선택)
- 개념: 워크플로를 일정에 맞춰 돌린다. 단원이 끝나면 반드시 끈다
- 예제: 1분마다 도는 다이제스트, 3번 보고 끄기
- 볼 것: 실행 기록 3개
- 실패: 끄는 것을 잊었을 때 어디서 확인하는지
- 문서: `mastra:workflows/scheduled-workflows`
- 비용: 수 원

### [F4-9] MCP: 가져오기와 내보내기
- 개념: MCP 서버의 도구를 가져오고(MCP 클라이언트), 내 도구를 MCP 서버로 연다
- 예제: F2-11의 파일시스템 서버 연결, 내 `searchPapers`를 MCP로 열어 Claude Code에서 보기
- 볼 것: 양쪽에서 보이는 도구 이름
- 실패: 쓰기 도구까지 열린 상태를 찾아 닫기
- 문서: `mastra:connections/mcp`, `mastra:server/mcp`
- 비용: 수 원

### [F4-10] Evals 1: 기본 scorer
- 개념: 답을 점수로 매겨 바뀐 것을 잡는다
- 예제: 기본 제공 scorer 하나(답 관련성 등)를 요약 에이전트에 붙이기
- 볼 것: 점수와 점수 이유
- 실패: 좋은 답인데 점수가 낮게 나오는 경우 보기
- 문서: `mastra:evals/overview`, `mastra:evals/built-in-scorers`
- 비용: 수십 원 이하(채점도 모델 호출)

### [F4-11] Evals 2: 직접 만든 scorer와 CI
- 개념: 내 기준(태그 정확도)을 코드로 채점하고, 기준 아래면 실패시킨다
- 예제: 골든 세트 10건, 규칙 기반 scorer, 통과 기준
- 볼 것: 규칙 채점(무료)과 모델 채점(유료)의 차이
- 실패: 지시를 바꿔 점수가 떨어지는 것을 잡기
- 문서: `mastra:evals/custom-scorers`, `mastra:evals/running-in-ci`
- 비용: 무료~수 원

### [F4-12] 서버와 클라이언트
- 개념: Mastra 인스턴스는 HTTP 서버가 된다. 에이전트·워크플로가 API로 열린다
- 예제: 빌드 결과를 실행하고 `curl`과 Mastra Client로 부르기
- 볼 것: 자동으로 생긴 경로 목록
- 실패: 인증 없이 열린 경로 확인하고 막는 방법 찾기
- 문서: `mastra:server/overview`, `mastra:server/mastra-client`, `mastra:auth/overview`
- 비용: 수 원

### [F4-13] harness와 durable agents (선택)
- 개념: 오래 도는 에이전트, 백그라운드 작업, 목표(goal)를 Mastra가 관리한다
- 예제: 확인 필요
- 볼 것: F2-16·F6-2와 비교
- 실패: 확인 필요
- 문서: `mastra:harness/overview`, `mastra:harness/durable-agents`
- 비용: 확인 필요

### [F4-14] Mastra 마무리: 다이제스트 워크플로 + 회귀 테스트
- 개념: F3·F4를 PaperDesk 주간 다이제스트 하나로 모은다
- 예제: 워크플로 1개, 에이전트 2개, scorer 1개, 가짜 모델 테스트
- 볼 것: 실행 1번의 비용과 점수
- 실패: 단계 하나를 망가뜨려 테스트·점수가 잡는지
- 문서: 앞 단원 문서
- 비용: 수십 원 이하

---

## F5. Flue 기초: 하네스 위에 에이전트 얹기

### [F5-1] Flue는 왜 다른가: 하네스와 프로젝트 구조
- 개념: Flue는 모델 호출 라이브러리가 아니라, 파일·셸·하위 작업을 이미 갖춘 에이전트 런타임(하네스)을 코드로 쓰게 해 준다
- 예제: `flue init` 결과 구조를 ts-lab 구성과 비교(실행 없음)
- 볼 것: 에이전트 파일·설정 파일·저장 위치
- 실패: 없음
- 문서: `flue:guide/why-flue.md`, `flue:guide/project-layout.md`, `flue:cli/init.md`
- 비용: 무료

### [F5-2] 첫 에이전트를 로컬에서
- 개념: 에이전트 파일 하나를 `flue run`으로 실행한다. 질문 1번이 모델 호출 여러 번이 된다
- 예제: 이미 있는 `src/agents/doc-reviewer.ts`(읽기 전용 도구로 `playground/` 검수)
- 볼 것: 모델 호출 수, 도구 호출 수, 캐시 적중(지난 X3-1 기록: 호출 7번, `read_file` 12번)
- 실패: 없음(F5-7에서)
- 문서: `flue:guide/building-agents.md`, `flue:cli/run.md`
- 비용: 수 원

### [F5-3] 실행 기록 읽기: events
- 개념: 한 실행이 어떤 이벤트(모델 호출·도구 호출·결과)로 이뤄지는지
- 예제: `f53-trace.ts` — 마지막 실행 기록을 모델 호출별 표로 보기(X3-1의 `x31-trace.ts`를 옮김)
- 볼 것: 호출마다 늘어나는 입력 토큰과 캐시 적중
- 실패: 버전이 바뀌면 저장 형식이 달라질 수 있다는 것 확인
- 문서: `flue:reference/events.md`, `flue:reference/streaming-protocol.md`
- 비용: 무료

### [F5-4] 모델과 provider 설정
- 개념: Flue가 모델을 어떻게 고르고, 게이트웨이 주소를 쓸 때 무엇이 빠지는지(`reasoning_effort`)
- 예제: 이미 있는 `src/flue-gateway.ts` 해설, 생각 강도를 바꿔 한 번 실행
- 볼 것: 생각 강도 설정이 요청에 들어갔는지(게이트웨이 로그)
- 실패: `supportsReasoningEffort`를 끄고 차이 보기
- 문서: `flue:guide/models.md`, `flue:reference/provider-api.md`
- 비용: 수 원

### [F5-5] 내 도구 붙이기
- 개념: 기본 도구 말고 내 도구(PaperDesk 검색)를 에이전트에 준다
- 예제: 이미 있는 `src/tools/repo-files.ts` 해설 + `searchPapers` 도구 추가
- 볼 것: 내 도구와 기본 `task` 도구가 함께 보이는 목록
- 실패: 도구 설명이 기본 도구와 겹쳐 엉뚱한 도구를 고르는 것 보기
- 문서: `flue:guide/tools.md`
- 비용: 수 원

### [F5-6] 샌드박스: `useSandbox()`와 파일·셸 도구
- 개념: 파일·셸 도구는 샌드박스를 붙여야 생긴다. 샌드박스가 곧 권한의 경계다
- 예제: 로컬 샌드박스를 붙여 `playground/`에서 테스트를 실행하게 하기
- 볼 것: 생긴 도구 목록, 샌드박스 안에서 본 경로
- 실패: 샌드박스 밖 경로를 읽게 시켜 막히는지 보기
- 문서: `flue:guide/sandboxes.md`, `flue:reference/sandbox-api.md`
- 비용: 수 원

### [F5-7] 쓰기 권한을 열었을 때의 실패와 복구
- 개념: 검수만 시켰는데 고치기까지 하는 문제. 권한은 지시문이 아니라 도구 목록으로 막는다
- 예제: 쓰기 도구를 연 검수 에이전트 → 파일이 바뀌는 것 확인 → 읽기 전용으로 되돌리기
- 볼 것: `git diff`로 본 바뀐 파일
- 실패: 이 단원 자체가 실패 재현이다
- 문서: `flue:guide/sandboxes.md`, `flue:reference/agent-behavior.md`
- 비용: 수 원

### [F5-8] skills
- 개념: 반복 절차를 스킬 파일로 주면 필요할 때만 읽는다
- 예제: "검수 보고서 형식" 스킬 추가
- 볼 것: 스킬을 읽은 시점과 그때 늘어난 토큰
- 실패: 스킬 설명이 모호해 안 읽히는 것 보기
- 문서: `flue:guide/skills.md`
- 비용: 수 원

### [F5-9] 하위 작업: `task`와 subagents
- 개념: 기본으로 들어간 `task` 도구로 일을 나누고, 이름 있는 하위 에이전트를 정의한다
- 예제: 파일별 검수를 하위 작업으로 나누기
- 볼 것: 본 에이전트와 하위 작업의 토큰이 나뉘는 것
- 실패: 하위 작업이 또 하위 작업을 부르는 깊이 문제
- 문서: `flue:guide/subagents.md`
- 비용: 수십 원 이하

### [F5-10] agent hooks
- 개념: 도구 실행 전후·모델 호출 전후에 코드를 끼워 막거나 기록한다
- 예제: `rm`이 든 셸 명령을 막는 훅
- 볼 것: 막힌 호출에 모델이 어떻게 반응하는지
- 실패: 훅을 우회하는 명령 모양 찾기
- 문서: `flue:guide/agent-hooks.md`, `flue:reference/agent-hooks-api.md`
- 비용: 수 원

### [F5-11] 오류와 설정 문제
- 개념: Flue가 내는 오류 종류. 모델 오류·도구 오류·설정 오류를 구분한다
- 예제: 키 없음·없는 모델·도구 예외 세 가지를 일부러 내기
- 볼 것: 오류 이름과 메시지
- 실패: 이 단원 자체가 실패 재현이다
- 문서: `flue:reference/errors.md`, `flue:reference/configuration.md`
- 비용: 수 원 이하

---

## F6. Flue 운영: 워크플로·배포·채널

### [F6-1] workflows
- 개념: Flue 안에서 정해진 단계를 잇는 방법(F4-1과 비교)
- 예제: 검수 → 보고서 작성 2단계
- 볼 것: 단계별 기록
- 실패: 확인 필요
- 문서: `flue:guide/workflows.md`
- 비용: 수 원

### [F6-2] 지속성: durability와 database
- 개념: 실행 상태를 DB에 남겨 중단 후 이어 간다
- 예제: 로컬 DB(libsql 등)로 저장소 바꾸기
- 볼 것: 저장된 표
- 실패: 실행 중 프로세스를 끊고 이어 가기
- 문서: `flue:guide/durability.md`, `flue:guide/database.md`, `flue:reference/data-persistence-api.md`
- 비용: 수 원

### [F6-3] HTTP로 열기: routing과 Node target
- 개념: 에이전트를 HTTP 엔드포인트로 연다
- 예제: Node target으로 서버를 띄우고 `curl`로 부르기
- 볼 것: 스트리밍 응답 형식
- 실패: 인증 없는 엔드포인트를 확인하고 막기
- 문서: `flue:guide/routing.md`, `flue:guide/node-target.md`
- 비용: 수 원

### [F6-4] SDK 클라이언트
- 개념: 다른 프로그램에서 Flue 에이전트를 부르는 클라이언트
- 예제: `createFlueClient`로 F6-3 서버 부르기
- 볼 것: 이벤트 스트림 받기
- 실패: 서버가 꺼졌을 때 클라이언트 오류
- 문서: `flue:sdk/overview.md`, `flue:sdk/create-flue-client.md`, `flue:sdk/events.md`
- 비용: 수 원

### [F6-5] 관찰: OpenTelemetry
- 개념: 실행 기록을 표준 형식으로 밖에 보낸다
- 예제: 콘솔 exporter로 span 찍기
- 볼 것: span 이름을 F5-3 events와 비교
- 실패: 기록에 든 민감 정보 찾기
- 문서: `flue:guide/observability.md`, `flue:ecosystem/tooling/opentelemetry.md`
- 비용: 수 원

### [F6-6] Evals: vitest-evals
- 개념: 검수 에이전트가 심어 둔 버그를 찾는지 점수로 본다
- 예제: `playground/`에 심어 둔 버그 2개를 찾는 비율
- 볼 것: 실행마다 달라지는 점수
- 실패: 지시를 바꿔 점수가 떨어지는 것 잡기
- 문서: `flue:guide/evals.md`, `flue:ecosystem/tooling/vitest-evals.md`
- 비용: 수십 원 이하

### [F6-7] MCP 연결
- 개념: Flue 에이전트에 MCP 서버 도구를 붙인다(F2-11·F4-9와 비교)
- 예제: 읽기 전용 파일시스템 MCP
- 볼 것: 도구 목록
- 실패: 쓰기 도구가 섞여 들어오는지 확인
- 문서: `flue:guide/mcp.md`
- 비용: 수 원

### [F6-8] 배포 1: GitHub Actions PR 검수 봇
- 개념: PR이 열리면 Flue 에이전트가 검수 댓글을 단다. 키는 GitHub Secrets에만 둔다
- 예제: 워크플로 파일은 실험용 저장소나 `playground` 전용 브랜치에서만 쓴다(이 과목 브랜치에서 돌지 않게)
- 볼 것: Actions 로그의 단계와 비용
- 실패: Secrets 없이 돌려 실패 메시지 보기
- 문서: `flue:guide/deploy.md`, `flue:ecosystem/deploy/github-actions.md`, `flue:ecosystem/channels/github.md`
- 비용: 수 원(+ Actions 무료 한도)

### [F6-9] 채널과 일정 (선택)
- 개념: Slack·Telegram 같은 채널에서 부르고, 일정에 맞춰 돌린다. 단원이 끝나면 끈다
- 예제: 실습 전용 봇 또는 일정 1개(학습자가 고름)
- 볼 것: 메시지가 에이전트 입력으로 바뀌는 모양
- 실패: 끄기를 잊었을 때 어디서 확인하는지
- 문서: `flue:guide/channels.md`, `flue:guide/schedules.md`
- 비용: 수 원

### [F6-10] 배포 2: Cloudflare target (선택)
- 개념: Cloudflare Workers에 올린다. 샌드박스가 다른 제품이 된다
- 예제: 확인 필요(Cloudflare CLI 로그인은 학습자가 한다)
- 볼 것: Node target과 달라지는 점
- 실패: 확인 필요
- 문서: `flue:guide/cloudflare-target.md`, `flue:ecosystem/deploy/cloudflare.md`, `flue:ecosystem/sandboxes/cloudflare.mdx`
- 비용: 무료 한도 안

### [F6-11] Flue 마무리: 검수 봇 + 회귀 점수
- 개념: F5·F6을 검수 봇 하나로 모으고 점수로 고정한다
- 예제: 읽기 전용 검수 에이전트 + 스킬 + 훅 + eval
- 볼 것: 실행 1번의 비용과 점수
- 실패: 도구 권한을 넓혀 eval이나 훅이 잡는지
- 문서: 앞 단원 문서
- 비용: 수십 원 이하

---

## F7. PydanticAI 기초

### [F7-1] 설치와 첫 `Agent`
- 개념: PydanticAI는 Python에서 타입으로 검증되는 에이전트를 만드는 라이브러리다. 모델은 `"deepseek:deepseek-flash"`처럼 적는다
- 예제: `py-lab/` 생성(`.venv`, 패키지 `==` 고정), `lessons/f71_first.py`에서 `run_sync` 1번
- 볼 것: 결과의 `output`과 `usage()`
- 실패: 키 환경 변수 이름을 틀려 나는 오류
- 문서: `pyd:models/deepseek`, `pyd:core-concepts/agent`
- 비용: 수 원 이하

### [F7-2] 게이트웨이를 거치게: provider 객체
- 개념: 모델 문자열 대신 `DeepSeekProvider`에 주소를 넣어 Cloudflare 게이트웨이를 거친다
- 예제: `py-lab/paperdesk/gateway.py` — TS의 `gateway.ts`와 같은 일
- 볼 것: 게이트웨이 로그에 Python 호출이 찍히는지
- 실패: 게이트웨이 헤더를 빼 401 보기
- 문서: `pyd:models/deepseek`
- 비용: 수 원 이하

### [F7-3] 실행 방식: `run`·`run_sync`·`run_stream`·`iter`
- 개념: 같은 에이전트를 비동기·동기·스트리밍·단계별로 부를 수 있다
- 예제: `f73_run_modes.py` — 네 방식으로 같은 질문
- 볼 것: `iter`로 본 단계(노드) 목록
- 실패: 이미 이벤트 루프가 도는 곳에서 `run_sync`를 불러 나는 오류
- 문서: `pyd:core-concepts/agent`
- 비용: 수 원

### [F7-4] `instructions`와 동적 지시
- 개념: 고정 지시와, 실행할 때마다 함수로 만드는 지시
- 예제: `f74_instructions.py` — 오늘 날짜를 넣는 동적 지시
- 볼 것: 요청에 들어간 실제 지시문(`all_messages()`)
- 실패: `instructions`와 `system_prompt`가 메시지 기록에 다르게 남는 것 보기
- 문서: `pyd:core-concepts/agent`
- 비용: 수 원 이하

### [F7-5] `output_type`: Pydantic 모델로 받기
- 개념: 답을 Pydantic 모델로 받는다. F1-7(zod)·F3-4와 비교
- 예제: `f75_output.py` — `PaperLabel(topic, tags, one_line)`
- 볼 것: 검증된 객체, 필드 설명이 스키마로 가는 것
- 실패: 없음(다음 단원에서)
- 문서: `pyd:core-concepts/output`
- 비용: 수 원 이하

### [F7-6] 출력 검증과 `ModelRetry`
- 개념: 스키마는 맞는데 내용이 틀리면 검증 함수에서 `ModelRetry`로 다시 시킨다
- 예제: `f76_validator.py` — 태그가 허용 목록 밖이면 다시 시키는 output validator
- 볼 것: 재시도 횟수와 그만큼 늘어난 토큰
- 실패: 재시도 한도를 넘겨 나는 오류
- 문서: `pyd:core-concepts/output`
- 비용: 수 원

### [F7-7] 의존성 주입: `deps`와 `RunContext`
- 개념: DB 연결·사용자 정보를 타입 있는 `deps`로 넘기고, 도구·지시가 `RunContext`로 꺼낸다. Spring DI와 같은 자리다
- 예제: `f77_deps.py` — `PaperStore`를 deps로 넘기기
- 볼 것: 모델 요청에 deps가 안 들어가는 것(F2-7과 비교)
- 실패: deps 타입을 틀려 타입 검사기가 잡는지
- 문서: `pyd:core-concepts/dependencies` (경로 확인 필요)
- 비용: 수 원 이하

### [F7-8] 도구: `@agent.tool`과 `@agent.tool_plain`
- 개념: 함수의 타입 힌트와 docstring이 그대로 도구 스키마·설명이 된다
- 예제: `f78_tools.py` — `search_papers`·`read_paper` 도구
- 볼 것: 만들어진 도구 스키마
- 실패: docstring을 지워 설명이 사라진 도구를 모델이 잘못 쓰는 것
- 문서: `pyd:tools-toolsets/tools`
- 비용: 수 원

### [F7-9] 도구 재시도와 오류
- 개념: 도구 안에서 `ModelRetry`로 "입력을 고쳐 다시 불러 줘"라고 모델에게 돌려준다
- 예제: `f79_tool_retry.py` — 없는 논문 id면 `ModelRetry`
- 볼 것: 모델이 고쳐 부른 입력
- 실패: 일반 예외를 던져 실행 전체가 멈추는 것과 비교
- 문서: `pyd:tools-toolsets/tools-advanced`
- 비용: 수 원

### [F7-10] 메시지 기록과 대화 잇기
- 개념: `message_history`로 지난 대화를 넘기고, 저장했다가 불러온다
- 예제: `f710_history.py` — 2턴 대화를 JSON으로 저장했다가 이어 가기
- 볼 것: 저장된 메시지 형식
- 실패: 다른 모델로 이어 갈 때 생기는 차이
- 문서: `pyd:core-concepts/message-history` (경로 확인 필요)
- 비용: 수 원 이하

### [F7-11] 스트리밍: 텍스트·구조화 출력·이벤트
- 개념: 구조화 출력도 부분 객체로 흘려받을 수 있다
- 예제: `f711_stream.py` — `run_stream`으로 부분 객체, `run_stream_events`로 도구 이벤트
- 볼 것: 부분 객체가 채워지는 순서
- 실패: 스트리밍 중 검증 실패
- 문서: `pyd:core-concepts/agent`
- 비용: 수 원

### [F7-12] 돈 안 드는 테스트: `TestModel`·`FunctionModel`
- 개념: `TestModel`은 도구를 다 불러 보고, `FunctionModel`은 답을 직접 정한다. `override`로 갈아 끼운다
- 예제: `tests/test_f712_agent.py` — 도구 호출 순서와 출력 검증, `ALLOW_MODEL_REQUESTS = False`
- 볼 것: `capture_run_messages`로 본 메시지
- 실패: 실수로 실제 모델을 부르는 테스트를 `ALLOW_MODEL_REQUESTS`가 막는 것
- 문서: `pyd:guides/testing`
- 비용: 무료

---

## F8. PydanticAI 심화

### [F8-1] 재시도·시간 제한·폴백 모델
- 개념: HTTP 재시도, 도구·모델 시간 제한, 실패하면 다른 모델로 넘기기
- 예제: `f81_fallback.py` — 없는 모델을 1순위로 둔 `FallbackModel`
- 볼 것: 폴백이 일어난 기록
- 실패: 시간 제한 1ms
- 문서: `pyd-llms:Retries`, `pyd-llms:Timeouts`, `pyd:core-concepts/agent`
- 비용: 수 원

### [F8-2] hooks
- 개념: 모델 요청 전후에 기록·수정·재시도·건너뛰기를 끼운다(F1-13·F5-10과 비교)
- 예제: `f82_hooks.py` — 요청마다 토큰을 모으는 훅
- 볼 것: 훅이 본 요청 내용
- 실패: 훅에서 예외를 던질 때 실행이 어떻게 되는지
- 문서: `pyd-llms:Hooks`
- 비용: 수 원

### [F8-3] capabilities: 기능 묶음
- 개념: 도구·지시·설정·훅을 묶어 에이전트에 붙이는 단위. 파일·셸·웹·메모리 같은 것이 미리 만들어져 있다
- 예제: `f83_capabilities.py` — 미리 만든 capability 하나 붙이고, 직접 하나 만들기
- 볼 것: 붙였을 때 늘어난 도구·지시
- 실패: 두 capability의 도구 이름이 겹칠 때
- 문서: `pyd-llms:Capabilities`(Overview, Building Custom Capabilities)
- 비용: 수 원

### [F8-4] 승인이 필요한 도구: deferred tools
- 개념: `requires_approval` 도구는 실행을 멈추고 `DeferredToolRequests`를 돌려준다. 승인 결과를 넣어 이어 간다
- 예제: `f84_approval.py` — `delete_note` 승인 흐름(F2-8·F3-9와 비교)
- 볼 것: 멈춘 실행의 출력 형태
- 실패: 거절했을 때 모델의 반응
- 문서: `pyd:tools-toolsets/deferred-tools`
- 비용: 수 원

### [F8-5] 제어와 안전 capability (선택)
- 개념: 도구 호출 예산, 반복 감지, 인젝션 방어, 지출 한도 같은 미리 만든 안전장치
- 예제: `f85_safety.py` — Tool Budgets와 Detect Loops 붙이기
- 볼 것: 한도에 걸렸을 때 끝나는 모양
- 실패: 한도 없이 같은 도구를 반복하는 에이전트
- 문서: `pyd-llms:Control & Safety`
- 비용: 수 원

### [F8-6] toolsets와 MCP
- 개념: 도구 묶음(toolset)을 갈아 끼우고, MCP 서버를 붙인다
- 예제: `f86_mcp.py` — 읽기 전용 파일시스템 MCP(F2-11과 같은 서버)
- 볼 것: 가져온 도구 이름
- 실패: MCP 서버가 안 뜰 때 오류
- 문서: `pyd:tools-toolsets/toolsets`, `pyd-llms:MCP Capability`
- 비용: 수 원

### [F8-7] 멀티 에이전트: 위임과 넘겨주기
- 개념: 도구 안에서 다른 에이전트를 부르는 위임, 코드가 순서를 정하는 넘겨주기
- 예제: `f87_multi.py` — 분류 에이전트 → 요약 에이전트, `usage`를 합쳐 세기
- 볼 것: 합산된 사용량
- 실패: 하위 에이전트에 `usage`를 안 넘겨 사용량이 빠지는 것
- 문서: `pyd-llms:Multi-Agent Patterns`
- 비용: 수십 원 이하

### [F8-8] pydantic-graph: 타입 있는 흐름
- 개념: 노드와 간선으로 흐름을 정의한다(F4-1 Mastra 워크플로와 비교)
- 예제: `f88_graph.py` — 불러오기 → 분류 → 사람 확인 → 요약 그래프
- 볼 것: 그래프 그림(mermaid)과 실행 경로
- 실패: 도달할 수 없는 노드
- 문서: `pyd-llms:Pydantic Graph SDK`
- 비용: 수 원

### [F8-9] 관찰: Logfire·OpenTelemetry
- 개념: 실행을 span으로 남긴다. Logfire 계정 없이 OpenTelemetry 콘솔로도 볼 수 있다
- 예제: `f89_instrument.py` — 콘솔 exporter로 span 찍기(Logfire는 학습자가 원하면)
- 볼 것: 모델 요청·도구 span
- 실패: 본문이 기록에 남는 설정 확인
- 문서: `pyd-llms:Instrumentation`
- 비용: 수 원

### [F8-10] Pydantic Evals 1: 데이터셋과 기본 평가기
- 개념: 케이스·기대값·평가기로 데이터셋을 만들고 리포트를 본다
- 예제: `evals/f810_dataset.py` — 분류 골든 세트 10건, 규칙 평가기
- 볼 것: 리포트 표
- 실패: 지시를 바꿔 점수가 떨어지는 것
- 문서: `pyd-llms:Pydantic Evals SDK`(Quick Start, Core Concepts, Built-in Evaluators)
- 비용: 수 원

### [F8-11] Pydantic Evals 2: LLM 판정과 pytest
- 개념: 규칙으로 못 재는 것은 모델이 채점하고, pytest에서 기준 아래면 실패시킨다
- 예제: `evals/f811_judge.py` — 요약 품질 LLM Judge, pytest 연동
- 볼 것: 판정 이유, 같은 답의 점수 흔들림
- 실패: 판정 기준을 모호하게 써 점수가 흔들리는 것
- 문서: `pyd-llms:LLM Judge`, `pyd-llms:Pytest Integration`
- 비용: 수십 원 이하

### [F8-12] durable execution (선택)
- 개념: Temporal 같은 엔진 위에서 에이전트 실행을 중단·재개할 수 있게 만든다
- 예제: 확인 필요(Temporal 로컬 서버에 Docker가 필요할 수 있다)
- 볼 것: F2-16·F4-5·F6-2와 비교
- 실패: 확인 필요
- 문서: `pyd-llms:Durable Execution`
- 비용: 수 원

### [F8-13] PydanticAI 마무리: 추출기 + 테스트 + eval
- 개념: F7·F8을 PaperDesk 추출기 하나로 모은다
- 예제: 에이전트 1개, 도구 2개, `TestModel` 테스트, eval 1개
- 볼 것: 테스트 통과와 eval 점수
- 실패: 도구 출력 형식을 바꿔 테스트가 잡는지
- 문서: 앞 단원 문서
- 비용: 수 원

---

## F9. 비교와 선택

### [F9-1] 같은 과제, 네 도구: 분류 에이전트
- 개념: 같은 과제(논문 10편 분류 + 도구 2개)를 네 도구로 만든 결과를 나란히 놓는다
- 예제: F2-19·F4-14·F6-11·F8-13 결과를 같은 입력으로 다시 실행
- 볼 것: 코드 줄 수, 단계 수, 토큰·비용, 정확도
- 실패: 없음
- 문서: `PROGRESS.md` 비용 기록, 게이트웨이 로그
- 비용: 수십 원 이하

### [F9-2] 테스트 전략 비교
- 개념: 가짜 모델(`MockLanguageModelV4`·`TestModel`), eval, 게이트웨이 로그가 각각 무엇을 잡는가
- 예제: 네 도구의 테스트를 한 표로
- 볼 것: 비용 0으로 잡을 수 있는 것과 없는 것
- 실패: 없음
- 문서: 앞 단원 기록
- 비용: 무료

### [F9-3] 어떤 일에 무엇을 고르나: 결정 기록
- 개념: 라이브러리·프레임워크·하네스 중 일의 모양에 맞는 것을 고르는 기준을 내 말로 적는다
- 예제: `DECISIONS.md`에 결정 3건(PaperDesk 다이제스트는 무엇으로, PR 검수는 무엇으로, 사내 Python 파이프라인은 무엇으로)
- 볼 것: 각 결정의 근거가 내 실행 기록인지
- 실패: 없음
- 문서: `TOOLS_CHEATSHEET.md`
- 비용: 무료

### [F9-4] Spring 개발자 시선의 대응표 (선택)
- 개념: 네 도구의 개념을 Spring 개념과 나란히 놓아 회사 일에 옮길 길을 찾는다
- 예제: 대응표 한 장(`Agent` ↔ 서비스 빈, workflow ↔ Spring Batch, deps ↔ DI, hooks ↔ 인터셉터 등)
- 볼 것: 딱 맞지 않는 곳
- 실패: 없음
- 문서: docs.spring.io/spring-ai (확인 필요)
- 비용: 무료
