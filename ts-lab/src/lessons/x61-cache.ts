// X6-1 스텝 2: 게이트웨이 캐시. 저장이 늦어서 빗나가는지 보려고 간격을 바꿔 보낸다. (유료 호출 최대 4번)
import { setTimeout as sleep } from "node:timers/promises";
import { generateText } from "ai";
import { createGatewayDeepSeek } from "../gateway.ts";
import { loadPaper } from "../papers.ts";

const paper = await loadPaper("p-001");
// 이 헤더가 있는 요청만 5분(300초) 동안 답을 저장한다.
const deepSeek = createGatewayDeepSeek({ "cf-aig-cache-ttl": "300" });

const base = "논문 초록을 한국어 세 문장으로 요약한다. 수치는 그대로 남긴다.";
const requests = [
  ["첫 요청", base, 0],
  ["바로 다시", base, 0],
  ["10초 뒤 다시", base, 10],
  ["마침표 하나 추가", `${base}.`, 0],
] as const;

for (const [name, instructions, waitSeconds] of requests) {
  await sleep(waitSeconds * 1000);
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
  // cf-ray 끝 세 글자는 요청을 받은 Cloudflare 데이터센터다.
  const center = response.headers?.["cf-ray"]?.split("-").at(-1) ?? "?";
  console.log(`\n== ${name}`);
  console.log(
    `캐시 ${status}  ${ms}ms  센터 ${center}  입력 ${usage.inputTokens}  출력 ${usage.outputTokens}`,
  );
  console.log(`${text.slice(0, 40)}...`);
}
