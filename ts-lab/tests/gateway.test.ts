import assert from "node:assert/strict";
import { test } from "node:test";
import { generateText } from "ai";
import { createGatewayDeepSeek } from "../src/gateway.ts";

const ENV = {
  DEEPSEEK_API_KEY: "deepseek-key",
  CLOUDFLARE_ACCOUNT_ID: "0123456789abcdef".repeat(2),
  CLOUDFLARE_AI_GATEWAY_ID: "gw",
  CLOUDFLARE_API_TOKEN: "cf-token",
};

test("게이트웨이 주소로 두 가지 인증 헤더를 보낸다", async (t) => {
  Object.assign(process.env, ENV);
  const fetchMock = t.mock.method(globalThis, "fetch", async () =>
    Response.json({
      id: "1",
      created: 1,
      model: "deepseek-flash",
      choices: [
        {
          index: 0,
          message: { role: "assistant", content: "요약" },
          finish_reason: "stop",
        },
      ],
      usage: { prompt_tokens: 1, completion_tokens: 1, total_tokens: 2 },
    }),
  );
  const { text } = await generateText({
    model: createGatewayDeepSeek()("deepseek-flash"),
    prompt: "안녕",
  });
  assert.equal(text, "요약");
  const [url, init] = fetchMock.mock.calls[0]!.arguments as unknown as [
    string,
    RequestInit,
  ];
  assert.equal(
    String(url),
    `https://gateway.ai.cloudflare.com/v1/${ENV.CLOUDFLARE_ACCOUNT_ID}/gw/deepseek/chat/completions`,
  );
  const headers = new Headers(init.headers);
  assert.equal(headers.get("authorization"), "Bearer deepseek-key");
  assert.equal(headers.get("cf-aig-authorization"), "Bearer cf-token");
});

test("설정이 비면 어떤 값인지 알려 준다", () => {
  Object.assign(process.env, ENV, { CLOUDFLARE_ACCOUNT_ID: "" });
  assert.throws(() => createGatewayDeepSeek(), /CLOUDFLARE_ACCOUNT_ID/);
});

test("계정 ID 자리에 이메일을 넣으면 호출 전에 막는다", () => {
  Object.assign(process.env, ENV, { CLOUDFLARE_ACCOUNT_ID: "me@example.com" });
  assert.throws(() => createGatewayDeepSeek(), /32자리/);
});
