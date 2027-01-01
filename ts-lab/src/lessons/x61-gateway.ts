// X6-1 스텝 1: 같은 호출을 Cloudflare AI Gateway를 거쳐 보낸다 (유료 호출 1번)
import { generateText } from "ai";
import { createGatewayDeepSeek } from "../gateway.ts";
import { loadPaper } from "../papers.ts";

const paper = await loadPaper("p-001");
const started = performance.now();

const { text, usage } = await generateText({
  model: createGatewayDeepSeek()("deepseek-flash"),
  instructions: "논문 초록을 한국어 세 줄로 요약한다. 수치는 그대로 남긴다.",
  prompt: `${paper.title}\n\n${paper.abstract}`,
  maxOutputTokens: 300,
  providerOptions: { deepseek: { thinking: { type: "disabled" } } },
});

console.log(text);
console.log(
  `\n입력 ${usage.inputTokens}  출력 ${usage.outputTokens}  ${Math.round(performance.now() - started)}ms`,
);
