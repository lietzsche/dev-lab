# AX Agent Frameworks 학습 진행 상황

## 현재

- 프로젝트: AX Agent Frameworks Lab (`learn/ax-agent-frameworks`)
- 단계: C1 Cloudflare Agents SDK로 무료 비서
- 상태: 멈춤 (학습자 요청)
- 현재 스텝: C1-3 시작 전 — `CounterAgent`와 호출 스크립트는 준비 완료, 학습자는 아직 실행하지 않았다(스텝 1/3부터)
- 직전 완료: C1-2
- 다음 액션: 학습자가 `docs/audio/`의 문서를 오디오 오버뷰로 듣는 동안 진도를 멈춘다. 다시 하자고 하면 C1-3 스텝 1이나 학습자가 고른 단원에서 시작한다(`AGENTS.md`의 "순서 바꾸기와 건너뛰기").
- 학습 방식: 학습자의 목적은 개념 이해와 실전 도구 적응이고 시간이 많지 않다. 개념 설명과 완성된 예제를 먼저 주고, 코드를 채우게 하지 않는다.

## 커리큘럼 조정 기록

- 2027-01-02 (초기 설정): `learn/ax-agent-tools`의 X3(프레임워크) 단원이 너무 듬성듬성해 이해가 어렵다는 학습자 의견에 따라, AX School 분류 중 "에이전트 직접 만들기" 묶음(Vercel AI SDK·Mastra·Flue·PydanticAI)만 떼어 긴 과목으로 만들었다. 한 단원에 개념 하나, 10단계 115단원이다. 학습자가 공부하면서 순서를 바꾸고 건너뛰기로 했으므로 모든 단원을 `건너뜀`으로 둘 수 있게 했다. 코딩 에이전트(Claude Code 등)는 학습자가 나중에 따로 한다.
- 2027-01-02 (초기 설정): `learn/ax-agent-tools`에서 이어 온 것: `ts-lab/`(AI SDK 7·Flue 2.3.1 고정, 게이트웨이 연결, PaperDesk fixture, Flue 검수 에이전트, 오프라인 테스트), `playground/`(검수 대상 CLI), `.env` 규칙. X 과목의 관찰용 스크립트는 지우고, Flue 실행 기록 스크립트만 F5-3용으로 옮겼다. 그 과목의 진도와 비용 기록은 그 브랜치에 남아 있다.
- 2027-01-02 (초기 설정): X3-1 스텝 1에서 `doc-reviewer`를 한 번 실행해 본 적이 있다(모델 호출 7번, `read_file` 12번, 약 $0.00224). F5-2는 이 결과를 복습하는 데서 시작할 수 있다.
- 2027-01-02 (C1 추가): 학습자 요청으로 Cloudflare Agents SDK 무료 비서 단계(C1, 21단원)를 맨 앞에 넣었다. 노마드코더 ClawClone 강의가 무료 플랜에서 비서를 만든다는 점을 보고 정한 것이다. OpenClaw 본체(Moltworker)는 Sandbox가 유료 플랜 전용이라 제외했다. 모델은 Workers AI의 DeepSeek V4.1 Flash를 기본으로 해 키 없이 무료 한도 안에서 쓰고, C1-6에서 게이트웨이 DeepSeek와 비교한다. F 단계보다 먼저 하므로 도구·루프 개념은 튜터가 필요한 만큼 먼저 설명한다. 전체 136단원.
- 2027-01-02 (C1-1): C1의 기본 모델을 Workers AI의 DeepSeek V4.1 Flash에서 GLM-4.7-Flash로 바꿨다. 가격 문서에 DeepSeek V4·V4.1 계열은 유료 플랜이나 선불 AI Gateway 크레딧이 필요하다고 적혀 있어 무료 플랜 목표와 맞지 않는다. C1-6의 비교 상대(게이트웨이 DeepSeek API)는 그대로 둔다.
- 2027-01-02 (C1-1): 학습자가 이미 쓰는 DeepSeek API 키를 쓰자고 해, C1의 기본 모델을 DeepSeek API(게이트웨이 경유)로 다시 정했다. Workers AI의 GLM-4.7-Flash는 C1-6의 비교 상대로 옮겼다. C1-5·C1-6 제목과 내용을 맞췄다.
- 2027-01-02 (오디오 문서): 구현을 AI가 다 하니 따라 하는 의미가 적다는 학습자 의견에 따라 진도를 C1-3 앞에서 멈추고, 전체 과정을 한 편씩 듣는 문서 17개와 Gemini 프롬프트를 `docs/audio/`에 만들었다. 학습 방식 규칙(`AGENTS.md`)은 바꾸지 않았다.
- 2027-01-02 (이름 변경 확인): 설치된 문서와 커리큘럼이 다른 곳. AI SDK 7은 `stepCountIs` 대신 `isStepCount`(F2-2), `needsApproval` 대신 `toolApproval`(F2-8)을 쓴다. Flue 2는 `workflows`를 없앴으므로 F6-1은 `init()` 호출, `durable` 도구, 외부 워크플로 중 하나로 바꿔야 한다. 해당 단원을 시작할 때 고친다.

## 건너뜀·보류 목록

학습자가 건너뛰거나 미룬 단원과 이유를 적는다. 다시 할 때는 진도표 상태를 `대기`로 되돌리고 여기 줄에 날짜를 더한다.

| 단원 | 이유 | 날짜 | 다시 볼 때 |
| :--- | :--- | :--- | :--- |

## 체크포인트 지도

- **C1**: Cloudflare Agents SDK로 무료 비서
- **F0**: 에이전트 뼈대와 실습 환경
- **F1~F2**: Vercel AI SDK (나머지 도구를 읽는 공통 언어)
- **F3~F4**: Mastra
- **F5~F6**: Flue
- **F7~F8**: PydanticAI
- **F9**: 비교와 선택

## 소단원 진도표

상태는 `대기`·`진행 중`·`완료`·`건너뜀` 중 하나이며, `진행 중`은 한 번에 하나뿐이다. `권장 선행`은 권장일 뿐 강제하지 않는다.

| ID | 소단원 | 권장 선행 | 상태 | 완료 증거 |
| :--- | :--- | :--- | :--- | :--- |
| **C1-1** | 무료 비서의 지도: Worker·Durable Object·Agent | - | 완료 | 세 겹 구조와 무료 한도 해설, 기본 모델을 DeepSeek API로 결정 |
| **C1-2** | 프로젝트 만들기와 로컬 실행 | C1-1 | 완료 | 로컬에서 `alice` 1→2·`bob` 1, 20초 뒤 `alice` 1로 초기화, `legacy-kv` 실패와 복구 확인, 테스트 2개 통과 |
| **C1-3** | 첫 Agent: 상태와 `@callable` | C1-2 | 대기 | - |
| **C1-4** | 실시간 연결: WebSocket | C1-3 | 대기 | - |
| **C1-5** | AI 채팅: `AIChatAgent`와 DeepSeek | C1-4 | 대기 | - |
| **C1-6** | 모델 바꾸기: 게이트웨이 DeepSeek ↔ Workers AI | C1-5 | 대기 | - |
| **C1-7** | 기억 1: 대화 기록과 내장 SQLite | C1-6 | 대기 | - |
| **C1-8** | 기억 2: 사용자 메모와 맥락 넣기 | C1-7 | 대기 | - |
| **C1-9** | 도구 사용 | C1-8 | 대기 | - |
| **C1-10** | 사람 확인이 필요한 도구 | C1-9 | 대기 | - |
| **C1-11** | 예약과 알림 | C1-10 | 대기 | - |
| **C1-12** | 긴 작업 이어가기: Workflows와 durable execution | C1-11 | 대기 | - |
| **C1-13** | 자료 연결: 필요한 문서만 불러오기 (RAG) | C1-12 | 대기 | - |
| **C1-14** | MCP 도구 연결 | C1-13 | 대기 | - |
| **C1-15** | 하위 에이전트: 일 나누기 | C1-14 | 대기 | - |
| **C1-16** | 브라우저 사용 (선택) | C1-15 | 대기 | - |
| **C1-17** | 외부 채널: 이메일·메신저 (선택) | C1-16 | 대기 | - |
| **C1-18** | 화면 붙이기: `useAgentChat` (선택) | C1-17 | 대기 | - |
| **C1-19** | 배포와 잠그기 | C1-18 | 대기 | - |
| **C1-20** | 새 작성 방식 맛보기: Lifecycle·capability·Pi 하네스 (선택) | C1-19 | 대기 | - |
| **C1-21** | 마무리: 무료 비서 한 바퀴와 비용 점검 | C1-20 | 대기 | - |
| **F0-1** | 실습 폴더 점검: 키·게이트웨이·비용 기록 | C1-21 | 대기 | - |
| **F0-2** | 에이전트의 뼈대를 손으로 한 바퀴 | F0-1 | 대기 | - |
| **F0-3** | 네 도구 지도: 무엇을 대신해 주나 | F0-2 | 대기 | - |
| **F1-1** | `generateText` 첫 호출과 결과 객체 | F0-3 | 대기 | - |
| **F1-2** | `streamText`: 조각으로 받기 | F1-1 | 대기 | - |
| **F1-3** | 프롬프트의 모양: `instructions`·`messages`·대화 잇기 | F1-2 | 대기 | - |
| **F1-4** | 설정값: 길이·온도·재시도·시간 제한 | F1-3 | 대기 | - |
| **F1-5** | provider와 모델: 교체와 `providerOptions` | F1-4 | 대기 | - |
| **F1-6** | provider 관리: `customProvider`·`createProviderRegistry` | F1-5 | 대기 | - |
| **F1-7** | 구조화 출력: `Output.object`와 zod 스키마 | F1-6 | 대기 | - |
| **F1-8** | 구조화 출력이 실패할 때 | F1-7 | 대기 | - |
| **F1-9** | 다른 출력 모양: `Output.array`·`Output.choice` | F1-8 | 대기 | - |
| **F1-10** | 결정과 추출: `experimental_decide`·`experimental_extract` (선택) | F1-9 | 대기 | - |
| **F1-11** | 생각 모드(reasoning) 다루기 | F1-10 | 대기 | - |
| **F1-12** | 오류 종류와 처리 | F1-11 | 대기 | - |
| **F1-13** | 미들웨어: 호출 앞뒤에 끼우기 | F1-12 | 대기 | - |
| **F1-14** | 임베딩과 리랭킹 | F1-13 | 대기 | - |
| **F1-15** | 돈 안 드는 테스트: `MockLanguageModelV4` | F1-14 | 대기 | - |
| **F1-16** | 관찰: 텔레메트리·lifecycle 콜백·devtools | F1-15 | 대기 | - |
| **F1-17** | 응답 캐시와 속도 제한 | F1-16 | 대기 | - |
| **F2-1** | `tool()`: 설명·입력 스키마·실행 함수 | F1-17 | 대기 | - |
| **F2-2** | 여러 단계: `stopWhen`과 `stepCountIs` | F2-1 | 대기 | - |
| **F2-3** | `ToolLoopAgent`: 에이전트를 객체로 묶기 | F2-2 | 대기 | - |
| **F2-4** | 루프 제어: `prepareStep`·`hasToolCall` | F2-3 | 대기 | - |
| **F2-5** | 에이전트 답도 스키마로 | F2-4 | 대기 | - |
| **F2-6** | 호출 옵션: `callOptionsSchema` | F2-5 | 대기 | - |
| **F2-7** | runtime context와 tool context | F2-6 | 대기 | - |
| **F2-8** | 도구 승인: 사람이 허락해야 도는 도구 | F2-7 | 대기 | - |
| **F2-9** | 잘못된 도구 호출 고치기 | F2-8 | 대기 | - |
| **F2-10** | 도구가 많을 때: tool search·code mode (선택) | F2-9 | 대기 | - |
| **F2-11** | MCP 도구 연결: `createMCPClient` | F2-10 | 대기 | - |
| **F2-12** | 긴 대화 줄이기: compaction | F2-11 | 대기 | - |
| **F2-13** | 에이전트 메모리 | F2-12 | 대기 | - |
| **F2-14** | 하위 에이전트(subagents) | F2-13 | 대기 | - |
| **F2-15** | 워크플로 패턴: 순차·라우팅·병렬·평가-개선 | F2-14 | 대기 | - |
| **F2-16** | 오래 걸리는 에이전트: durability와 `WorkflowAgent` (선택) | F2-15 | 대기 | - |
| **F2-17** | UI로 흘려보내기: UI 메시지 스트림 (선택) | F2-16 | 대기 | - |
| **F2-18** | 하네스: `HarnessAgent` (선택) | F2-17 | 대기 | - |
| **F2-19** | AI SDK 마무리: PaperDesk 조사 에이전트 + 회귀 테스트 | F2-18 | 대기 | - |
| **F3-1** | 설치와 프로젝트 구조, Studio 열기 | F2-19 | 대기 | - |
| **F3-2** | 첫 `Agent`와 모델 지정 | F3-1 | 대기 | - |
| **F3-3** | `createTool`: 도구 | F3-2 | 대기 | - |
| **F3-4** | 구조화 출력 | F3-3 | 대기 | - |
| **F3-5** | Memory 1: 메시지 기록과 thread·resource | F3-4 | 대기 | - |
| **F3-6** | Memory 2: working memory | F3-5 | 대기 | - |
| **F3-7** | Memory 3: semantic recall과 observational memory (선택) | F3-6 | 대기 | - |
| **F3-8** | processors와 guardrails | F3-7 | 대기 | - |
| **F3-9** | 에이전트의 human-in-the-loop | F3-8 | 대기 | - |
| **F3-10** | 하위 에이전트와 skills | F3-9 | 대기 | - |
| **F3-11** | Studio로 실행 기록(tracing) 보기 | F3-10 | 대기 | - |
| **F4-1** | `createWorkflow`·`createStep`: 단계와 스키마 | F3-11 | 대기 | - |
| **F4-2** | 제어 흐름: 병렬·분기·반복 | F4-1 | 대기 | - |
| **F4-3** | 워크플로 상태 | F4-2 | 대기 | - |
| **F4-4** | 워크플로 안의 에이전트와 도구 | F4-3 | 대기 | - |
| **F4-5** | 중단과 재개(suspend·resume) | F4-4 | 대기 | - |
| **F4-6** | 오류 처리와 재시도 | F4-5 | 대기 | - |
| **F4-7** | time travel과 동적 워크플로 (선택) | F4-6 | 대기 | - |
| **F4-8** | 예약 워크플로 (선택) | F4-7 | 대기 | - |
| **F4-9** | MCP: 가져오기와 내보내기 | F4-8 | 대기 | - |
| **F4-10** | Evals 1: 기본 scorer | F4-9 | 대기 | - |
| **F4-11** | Evals 2: 직접 만든 scorer와 CI | F4-10 | 대기 | - |
| **F4-12** | 서버와 클라이언트 | F4-11 | 대기 | - |
| **F4-13** | harness와 durable agents (선택) | F4-12 | 대기 | - |
| **F4-14** | Mastra 마무리: 다이제스트 워크플로 + 회귀 테스트 | F4-13 | 대기 | - |
| **F5-1** | Flue는 왜 다른가: 하네스와 프로젝트 구조 | F4-14 | 대기 | - |
| **F5-2** | 첫 에이전트를 로컬에서 | F5-1 | 대기 | - |
| **F5-3** | 실행 기록 읽기: events | F5-2 | 대기 | - |
| **F5-4** | 모델과 provider 설정 | F5-3 | 대기 | - |
| **F5-5** | 내 도구 붙이기 | F5-4 | 대기 | - |
| **F5-6** | 샌드박스: `useSandbox()`와 파일·셸 도구 | F5-5 | 대기 | - |
| **F5-7** | 쓰기 권한을 열었을 때의 실패와 복구 | F5-6 | 대기 | - |
| **F5-8** | skills | F5-7 | 대기 | - |
| **F5-9** | 하위 작업: `task`와 subagents | F5-8 | 대기 | - |
| **F5-10** | agent hooks | F5-9 | 대기 | - |
| **F5-11** | 오류와 설정 문제 | F5-10 | 대기 | - |
| **F6-1** | workflows | F5-11 | 대기 | - |
| **F6-2** | 지속성: durability와 database | F6-1 | 대기 | - |
| **F6-3** | HTTP로 열기: routing과 Node target | F6-2 | 대기 | - |
| **F6-4** | SDK 클라이언트 | F6-3 | 대기 | - |
| **F6-5** | 관찰: OpenTelemetry | F6-4 | 대기 | - |
| **F6-6** | Evals: vitest-evals | F6-5 | 대기 | - |
| **F6-7** | MCP 연결 | F6-6 | 대기 | - |
| **F6-8** | 배포 1: GitHub Actions PR 검수 봇 | F6-7 | 대기 | - |
| **F6-9** | 채널과 일정 (선택) | F6-8 | 대기 | - |
| **F6-10** | 배포 2: Cloudflare target (선택) | F6-9 | 대기 | - |
| **F6-11** | Flue 마무리: 검수 봇 + 회귀 점수 | F6-10 | 대기 | - |
| **F7-1** | 설치와 첫 `Agent` | F6-11 | 대기 | - |
| **F7-2** | 게이트웨이를 거치게: provider 객체 | F7-1 | 대기 | - |
| **F7-3** | 실행 방식: `run`·`run_sync`·`run_stream`·`iter` | F7-2 | 대기 | - |
| **F7-4** | `instructions`와 동적 지시 | F7-3 | 대기 | - |
| **F7-5** | `output_type`: Pydantic 모델로 받기 | F7-4 | 대기 | - |
| **F7-6** | 출력 검증과 `ModelRetry` | F7-5 | 대기 | - |
| **F7-7** | 의존성 주입: `deps`와 `RunContext` | F7-6 | 대기 | - |
| **F7-8** | 도구: `@agent.tool`과 `@agent.tool_plain` | F7-7 | 대기 | - |
| **F7-9** | 도구 재시도와 오류 | F7-8 | 대기 | - |
| **F7-10** | 메시지 기록과 대화 잇기 | F7-9 | 대기 | - |
| **F7-11** | 스트리밍: 텍스트·구조화 출력·이벤트 | F7-10 | 대기 | - |
| **F7-12** | 돈 안 드는 테스트: `TestModel`·`FunctionModel` | F7-11 | 대기 | - |
| **F8-1** | 재시도·시간 제한·폴백 모델 | F7-12 | 대기 | - |
| **F8-2** | hooks | F8-1 | 대기 | - |
| **F8-3** | capabilities: 기능 묶음 | F8-2 | 대기 | - |
| **F8-4** | 승인이 필요한 도구: deferred tools | F8-3 | 대기 | - |
| **F8-5** | 제어와 안전 capability (선택) | F8-4 | 대기 | - |
| **F8-6** | toolsets와 MCP | F8-5 | 대기 | - |
| **F8-7** | 멀티 에이전트: 위임과 넘겨주기 | F8-6 | 대기 | - |
| **F8-8** | pydantic-graph: 타입 있는 흐름 | F8-7 | 대기 | - |
| **F8-9** | 관찰: Logfire·OpenTelemetry | F8-8 | 대기 | - |
| **F8-10** | Pydantic Evals 1: 데이터셋과 기본 평가기 | F8-9 | 대기 | - |
| **F8-11** | Pydantic Evals 2: LLM 판정과 pytest | F8-10 | 대기 | - |
| **F8-12** | durable execution (선택) | F8-11 | 대기 | - |
| **F8-13** | PydanticAI 마무리: 추출기 + 테스트 + eval | F8-12 | 대기 | - |
| **F9-1** | 같은 과제, 네 도구: 분류 에이전트 | F8-13 | 대기 | - |
| **F9-2** | 테스트 전략 비교 | F9-1 | 대기 | - |
| **F9-3** | 어떤 일에 무엇을 고르나: 결정 기록 | F9-2 | 대기 | - |
| **F9-4** | Spring 개발자 시선의 대응표 (선택) | F9-3 | 대기 | - |

## 도구 버전 기록

단원을 시작할 때 튜터가 공식 문서·변경 기록으로 확인한 버전과 주요 API를 적는다. 같은 도구를 다시 쓰는 단원에서 버전이 바뀌었으면 새 줄을 더한다. `learn/ax-agent-tools`에서 확인한 줄은 그대로 가져왔다.

| 날짜 | 단원 | 도구 | 고정한 버전 | 확인한 출처 | 메모 |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 2027-01-01 | (X0-1) | DeepSeek API | `deepseek-flash` (DeepSeek-V4.1-Flash-1214) | api-docs.deepseek.com | 생각 모드가 기본값. 비피크 단가(100만 토큰): 입력 $0.15, 캐시 적중 $0.003, 출력 $0.6. 피크(평일 KST 10~13시·15~19시)는 2배 |
| 2027-01-01 | (X2-1) | Vercel AI SDK | ai 7.1.23, @ai-sdk/deepseek 3.0.105, zod 4.6.7 | npm registry, 패키지에 든 문서(`ai/docs`) | 지시는 `instructions`, 출력 상한은 `maxOutputTokens`, 재시도 기본 2회. 가짜 모델은 `ai/test`의 `MockLanguageModelV4` |
| 2027-01-01 | (X2-4) | DeepSeek 컨텍스트 캐시 | 기본으로 켜짐 | api-docs.deepseek.com/guides/kv_cache | 앞부분이 일치해야 적중. 적중은 보장되지 않는다 |
| 2027-01-01 | (X6-1) | Cloudflare AI Gateway | 관리형 서비스 | developers.cloudflare.com/ai-gateway | 주소는 `gateway.ai.cloudflare.com/v1/{계정}/{게이트웨이}/deepseek`, 토큰은 `cf-aig-authorization: Bearer`. 로그에 프롬프트와 답 본문도 남는다 |
| 2027-01-01 | (X3-1) | Flue | @flue/runtime·@flue/cli 2.3.1, @earendil-works/pi-ai 1.12.0, valibot 1.6.0, node 22.24.0(폴더 안) | npm registry, 패키지에 든 문서(`@flue/runtime/docs`) | Node 22.19 이상 필요. 파일·셸 도구는 `useSandbox()`를 붙여야 생기고 `task`는 기본으로 들어간다. 게이트웨이 주소면 `reasoning_effort`가 빠져 `supportsReasoningEffort`를 켰다 |
| 2027-01-02 | (설정) | AI SDK 문서 목차 | ai 7.1.23 | `ai/docs` 폴더 | `Output.object·array·choice`, `ToolLoopAgent`, `stopWhen`·`prepareStep`, `needsApproval`, `callOptionsSchema`, `runtimeContext`, `createMCPClient`(`@ai-sdk/mcp`), `experimental_decide`·`experimental_extract`, `HarnessAgent`(`@ai-sdk/harness`), `WorkflowAgent`(`@ai-sdk/workflow`) 확인. 설치는 안 함 |
| 2027-01-02 | (설정) | Mastra | 최신 `@mastra/core` 1.91.0 (설치 전) | npm registry, mastra.ai/llms.txt, docs `agents/overview`·`workflows/overview`·`memory/overview` | `new Agent`(`@mastra/core/agent`), `createTool`(`@mastra/core/tools`), `createWorkflow`·`createStep`·`createRun`·`start`·`resume`, `Memory`(`@mastra/memory`)+`LibSQLStore`(`@mastra/libsql`), `mastra dev`로 Studio. 모델은 `"provider/model"` 문자열. F3-1에서 버전 고정 |
| 2027-01-02 | (설정) | PydanticAI | 최신 `pydantic-ai` 2.85.0 (설치 전, Python 3.11 이상) | PyPI, ai.pydantic.dev/llms.txt, docs `models/deepseek`·`guides/testing`·`core-concepts/agent`·`tools-toolsets/deferred-tools` | `Agent('deepseek:deepseek-flash')`, `DeepSeekProvider`, `run_sync`·`run_stream`·`run_stream_events`·`iter`, `RunContext`, `ModelRetry`, `TestModel`·`FunctionModel`·`override`·`ALLOW_MODEL_REQUESTS`, `requires_approval`·`DeferredToolRequests`. 이 PC에 uv가 없어 `venv`+`pip`로 설치 예정. F7-1에서 버전 고정 |
| 2027-01-02 | (C1 추가) | Cloudflare Agents SDK | 최신 `agents` 0.39.0, `wrangler` 4.177.0, `workers-ai-provider` 4.0.1 (설치 전) | npm registry, developers.cloudflare.com/agents/llms.txt, quick-start·chat-agents·callable-methods·scheduler·mcp·browser 문서 | 두 작성 방식이 있다: `Agent`·`AIChatAgent`(`@cloudflare/ai-chat`, `@callable`, `this.schedule`, `useAgentChat`)와 `DurableObject` + `Lifecycle`·capability(`agents/lifecycle`, `agents/websockets`, `agents/schedules`, Pi 하네스). quick-start는 `cf` CLI와 `cloudflare.config.ts`를 쓰고 Node 22.19 이상이 필요하다. C1-2에서 버전 고정 |
| 2027-01-02 | (C1 추가) | Cloudflare 무료 플랜 | Workers Free | developers.cloudflare.com 가격 문서(durable-objects, workers-ai, workflows, vectorize, browser-rendering, email-service) | Durable Objects는 SQLite 방식만. Workers AI는 하루 10,000 Neuron 무료, 넘기면 유료 플랜 필요. `@cf/deepseek-ai/deepseek-v4.1-flash-1017`은 입력 27,273·출력 109,091 Neuron/100만 토큰. 이메일은 인증한 주소로만. Workflows는 무료 플랜 상태 보관 3일 |
| 2027-01-02 | C1-1 | Workers Free 한도·모델 재확인 | `@cf/zai-org/glm-4.7-flash` (실행 전) | developers.cloudflare.com의 workers·durable-objects·workers-ai 가격 문서, 모델 문서 | 위 줄의 `deepseek-v4.1-flash-1017`은 무료 플랜에서 못 쓴다. GLM-4.7-Flash는 입력 5,500·출력 36,400 Neuron/100만 토큰, 문맥 131,072 토큰, 도구 호출 지원. Workers 하루 10만 요청·호출당 CPU 10ms, DO 하루 10만 요청·13,000 GB-s, SQLite 총 5GB. 한도는 00:00 UTC(KST 09:00)에 초기화되고 넘기면 오류가 난다 |
| 2027-01-02 | C1-2 | Cloudflare 로컬 개발 도구 | agents 0.39.0, cf 1.4.0, @cloudflare/vite-plugin 2.2.3, @cloudflare/vitest-plugin 1.13.2, vite 8.4.6, vitest 5.1.2, typescript 7.1.2, node 22.24.0(폴더 안) | npm registry, docs `agents/getting-started`·`cf/projects/cloudflare-config`·`workers/testing/vitest-integration`, `cf init` 템플릿 | 새 프로젝트 권장 CLI는 `wrangler`가 아니라 `cf`이고 설정은 `cloudflare.config.ts`다. `cf`는 Node 22.19 이상 필요 |
| 2027-01-02 | C1-3 | Agents SDK 상태·`@callable` | agents 0.39.0 (그대로) | docs `agents/agent-class/state`·`callable-methods`, 패키지 타입 | `@callable`은 Vite에서 `agents/vite` 플러그인이 필요하고 `experimentalDecorators`는 켜지 않는다. 자기 Worker의 클래스는 `cloudflare:workers`의 `exports`로 찾으면 타입이 따라온다 |

## 비용 기록

유료 호출이 있었던 스텝마다 한 줄씩 적는다. 금액은 게이트웨이 로그나 응답 사용량으로 확인한 값이며, 추정치는 `약`을 붙인다.

| 날짜 | 단원·스텝 | 도구·모델 | 입력 토큰 | 출력 토큰 | 캐시 적중 | 비용 | 메모 |
| :--- | :--- | :--- | ---: | ---: | ---: | ---: | :--- |

## 세부 기록

소단원을 완료할 때마다 아래 형식으로 남긴다. 한 단원이 작으므로 줄마다 한두 문장이면 충분하다.

```text
### [F?-?] 소단원 이름 — 완료 YYYY-MM-DD
- 본 것: 실제 출력·사용량에서 확인한 사실
- 실패·복구: 재현한 실패와 복구 방법
- 배운 점: 이 기능을 언제·어떻게 쓰면 유용한지 (TOOLS_CHEATSHEET.md에도 반영)
```

### [C1-1] 무료 비서의 지도 — 완료 2027-01-02
- 본 것: Worker(상태 없는 길 안내) → Durable Object(이름마다 하나, 자기 SQLite) → Agent(그 위의 채팅·상태·일정·도구). 에이전트 루프는 Durable Object 안에서 돈다
- 실패·복구: 실행 없는 단원. 커리큘럼의 기본 모델(Workers AI의 DeepSeek V4.1 Flash)이 무료 플랜에서 안 되는 것을 가격 문서에서 찾아, 학습자의 DeepSeek API 키를 쓰기로 했다
- 배운 점: 무료 한도는 넘기면 오류가 나고 매일 00:00 UTC(KST 09:00)에 초기화된다

### [C1-2] 프로젝트 만들기와 로컬 실행 — 완료 2027-01-02
- 본 것: `alice` 1→2, `bob` 1(이름마다 다른 객체), `/`는 Worker가 404. 20초 쉬면 `alice`가 2→1, 코드를 저장하면 10부터 다시 시작(저장하지 않은 필드는 조용히 사라진다)
- 실패·복구: `storage: "legacy-kv"`로 바꾸면 타입 검사는 통과하고 첫 요청에서 `The storage.kv ... only available for SQLite-backed Durable Objects` 오류. `"sqlite"`로 되돌려 복구. 무료 플랜 배포 거절(`free_tier_requires_sqlite`)은 문서로만 확인
- 배운 점: 필드는 캐시로만 쓰고 잃으면 안 되는 값은 저장한다. 저장 방식은 배포 후 바꿀 수 없으니 처음부터 `sqlite`
