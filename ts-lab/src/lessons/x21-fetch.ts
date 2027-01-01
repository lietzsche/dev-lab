// X2-1 스텝 1: SDK 없이 fetch로 모델 부르기
import { loadPaper } from "../papers.ts";

const apiKey = process.env.DEEPSEEK_API_KEY;
if (!apiKey) throw new Error("DEEPSEEK_API_KEY가 없습니다.");

const paper = await loadPaper("p-001");

const messages: { role: "system" | "user"; content: string }[] = [
  // TODO 1: system — 모델의 역할과 출력 규칙
  // TODO 2: user — 요약할 제목과 초록
];
if (messages.length === 0) throw new Error("messages를 먼저 채우세요.");

const response = await fetch("https://api.deepseek.com/chat/completions", {
  method: "POST",
  headers: {
    "Content-Type": "application/json",
    Authorization: `Bearer ${apiKey}`,
  },
  body: JSON.stringify({
    model: "deepseek-flash",
    messages,
    thinking: { type: "disabled" },
    max_tokens: 300,
  }),
});

console.log("HTTP", response.status);
console.log(JSON.stringify(await response.json(), null, 2));
