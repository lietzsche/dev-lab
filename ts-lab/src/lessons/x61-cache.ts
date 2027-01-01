// X6-1 스텝 2: 게이트웨이 캐시. 요청 3번 중 모델까지 가는 것은 2번이어야 한다.
import { generateText } from "ai";
import { createGatewayDeepSeek } from "../gateway.ts";
import { loadPaper } from "../papers.ts";

const paper = await loadPaper("p-001");
// 이 헤더가 있는 요청만 5분(300초) 동안 답을 저장한다.
const deepSeek = createGatewayDeepSeek({ "cf-aig-cache-ttl": "300" });

const base = "논문 초록을 한국어 세 문장으로 요약한다. 수치는 그대로 남긴다.";
const requests = [
  ["첫 요청", base],
  ["똑같은 요청", base],
  ["마침표 하나 추가", `${base}.`],
] as const;

for (const [name, instructions] of requests) {
  const started = performance.now();
  const { text, usage, response } = await generateText({
    model: deepSeek("deepseek-flash"),
    instructions,
    prompt: `${paper.title}\n\n${paper.abstract}`,
    maxOutputTokens: 300,
    providerOptions: { deepseek: { thinking: { type: "disabled" } } },
  });
  const ms = Math.round(performance.now() - started);
  const status = response.headers?.["cf-aig-cache-status"] ?? "헤더 없음";
  console.log(`\n== ${name}`);
  console.log(
    `캐시 ${status}  ${ms}ms  입력 ${usage.inputTokens}  출력 ${usage.outputTokens}`,
  );
  console.log(`${text.slice(0, 40)}...`);
}
