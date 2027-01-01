import { exports } from "cloudflare:workers";
import { expect, it } from "vitest";

const call = (path: string) =>
  exports.default.fetch(new Request(`http://example.com${path}`));

it("이름이 같으면 같은 객체, 다르면 다른 객체에 닿는다", async () => {
  const names = ["alice", "alice", "bob"];
  const seen: unknown[] = [];
  for (const name of names) {
    const response = await call(`/agents/hello-agent/${name}`);
    seen.push(await response.json());
  }
  expect(seen).toEqual([
    { agent: "HelloAgent", name: "alice", callsInMemory: 1 },
    { agent: "HelloAgent", name: "alice", callsInMemory: 2 },
    { agent: "HelloAgent", name: "bob", callsInMemory: 1 },
  ]);
});

it("Agent 주소가 아니면 Worker가 404로 답한다", async () => {
  expect((await call("/")).status).toBe(404);
});
