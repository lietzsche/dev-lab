// X6-1 스텝 3-a: 호출 한도. 대시보드에서 1분에 2번으로 제한한 뒤 4번 보낸다. (유료 호출 최대 4번, 아주 짧음)
import { APICallError, generateText } from "ai";
import { createGatewayDeepSeek } from "../gateway.ts";

/** 호출 실패를 사용자에게 보여 줄 말로 바꾼다. */
function toUserMessage(error: unknown): string {
  if (!APICallError.isInstance(error)) return "알 수 없는 오류입니다.";
  switch (error.statusCode) {
    case 429:
      return "요청이 많습니다. 잠시 뒤 다시 시도해 주세요.";
    case 401:
    case 403:
      return "서비스 설정에 문제가 있습니다. 관리자에게 알려 주세요.";
    default:
      return "AI 응답을 받지 못했습니다. 다시 시도해 주세요.";
  }
}

const deepSeek = createGatewayDeepSeek();

for (let n = 1; n <= 4; n++) {
  const started = performance.now();
  const elapsed = () => `${Math.round(performance.now() - started)}ms`;
  try {
    const { text } = await generateText({
      model: deepSeek("deepseek-flash"),
      prompt: `숫자 ${n}만 그대로 답해.`,
      maxOutputTokens: 10,
      maxRetries: 0, // SDK의 자동 재시도를 꺼서 한도가 그대로 보이게 한다
      providerOptions: { deepseek: { thinking: { type: "disabled" } } },
    });
    console.log(`${n}번째  성공  ${elapsed()}  답: ${text}`);
  } catch (error) {
    const status = APICallError.isInstance(error) ? error.statusCode : "-";
    console.log(`${n}번째  실패  ${elapsed()}  HTTP ${status}`);
    console.log(`  사용자에게: ${toUserMessage(error)}`);
    if (APICallError.isInstance(error)) {
      console.log(`  원문: ${error.responseBody?.slice(0, 200)}`);
    }
  }
}
