import assert from "node:assert/strict";
import { test } from "node:test";
import { init } from "@flue/runtime";
import { start } from "@flue/runtime/node";

test("Flue의 모델 호출이 인증 헤더와 생각 강도를 담아 게이트웨이로 간다", async (t) => {
  Object.assign(process.env, {
    DEEPSEEK_API_KEY: "deepseek-key",
    CLOUDFLARE_ACCOUNT_ID: "0123456789abcdef".repeat(2),
    CLOUDFLARE_AI_GATEWAY_ID: "gw",
    CLOUDFLARE_API_TOKEN: "cf-token",
  });
  const chunk = (delta: object, finish_reason: string | null) =>
    `data: ${JSON.stringify({
      id: "1",
      object: "chat.completion.chunk",
      created: 1,
      model: "deepseek-flash",
      choices: [{ index: 0, delta, finish_reason }],
    })}\n\n`;
  const fetchMock = t.mock.method(globalThis, "fetch", async () =>
    new Response(
      `${chunk({ role: "assistant", content: "없음" }, null)}${chunk({}, "stop")}data: [DONE]\n\n`,
      { headers: { "content-type": "text/event-stream" } },
    ),
  );
  // 환경 변수를 정한 뒤에 불러와야 게이트웨이 연결이 등록된다.
  const { DocReviewer } = await import("../src/agents/doc-reviewer.ts");
  await using _flue = await start({ agents: [DocReviewer] });
  const reviewer = init(DocReviewer);
  const reply = await reviewer.read(await reviewer.dispatch("검수해 줘"));
  assert.equal(reply.text, "없음");

  const [url, request] = fetchMock.mock.calls[0]!.arguments as unknown as [
    string,
    RequestInit,
  ];
  assert.match(String(url), /\/gw\/deepseek\/chat\/completions$/);
  const headers = new Headers(request.headers);
  assert.equal(headers.get("authorization"), "Bearer deepseek-key");
  assert.equal(headers.get("cf-aig-authorization"), "Bearer cf-token");
  assert.equal(JSON.parse(String(request.body)).reasoning_effort, "low");
});
