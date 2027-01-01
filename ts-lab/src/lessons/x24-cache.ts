// X2-4: 같은 내용이라도 순서에 따라 프롬프트 캐시가 달라지는지 본다 (유료 호출 6번)
// DeepSeek은 여러 요청의 공통 앞부분을 찾은 뒤 저장하므로 보통 3번째 요청부터 적중한다.
import { deepSeek } from "@ai-sdk/deepseek";
import { generateText } from "ai";
import { setTimeout as sleep } from "node:timers/promises";
import { loadPaper } from "../papers.ts";

const PRICE = { miss: 0.15, hit: 0.003, output: 0.6 }; // 달러/100만 토큰, 비피크

const papers = await Promise.all(["p-001", "p-002", "p-005"].map(loadPaper));
const guide = [
  "너는 논문 검색 도우미다. 아래 자료만 근거로 한국어 한 문장으로 답한다.",
  ...papers.map((p) => `[${p.id}] ${p.title}\n${p.abstract}`),
].join("\n\n");

// 실행할 때마다 달라지는 값. 이전 실행의 캐시가 결과에 섞이지 않게도 해 준다.
const run = `실행 ${Date.now()}`;
const questions = [
  "캐시 적중을 막은 원인은?",
  "인젝션에 가장 믿을 만한 방어는?",
  "도구 설명을 고친 뒤 성공률은?",
];

const layouts = {
  "고정 내용 먼저": (q: string, n: number) => ({
    instructions: `${run}-A\n${guide}`,
    prompt: `요청 번호 ${n}\n${q}`,
  }),
  "바뀌는 값 먼저": (q: string, n: number) => ({
    instructions: `${run}-B 요청 번호 ${n}\n${guide}`,
    prompt: q,
  }),
};

for (const [name, build] of Object.entries(layouts)) {
  console.log(`\n== ${name}`);
  for (const [index, question] of questions.entries()) {
    if (index > 0) await sleep(5_000); // 캐시가 저장될 시간을 준다
    const { usage } = await generateText({
      model: deepSeek("deepseek-flash"),
      ...build(question, index + 1),
      maxOutputTokens: 100,
      providerOptions: { deepseek: { thinking: { type: "disabled" } } },
    });
    const input = usage.inputTokens ?? 0;
    const hit = usage.inputTokenDetails.cacheReadTokens ?? 0;
    const output = usage.outputTokens ?? 0;
    const cost =
      ((input - hit) * PRICE.miss + hit * PRICE.hit + output * PRICE.output) /
      1e6;
    console.log(
      `${index + 1}번째  입력 ${input}  적중 ${hit}  출력 ${output}  $${cost.toFixed(6)}`,
    );
  }
}
