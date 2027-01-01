import { exports } from "cloudflare:workers";
import { evictDurableObject, runInDurableObject } from "cloudflare:test";
import { getAgentByName } from "agents";
import { expect, it } from "vitest";

it("setState로 저장한 값만 메모리에서 내려간 뒤에도 남는다", async () => {
  const alice = await getAgentByName(exports.CounterAgent, "alice");
  await alice.increment(1);
  expect(await alice.increment(1)).toEqual({
    name: "alice",
    saved: 2,
    inMemory: 2,
  });

  await evictDurableObject(alice);

  expect(await alice.increment(1)).toEqual({
    name: "alice",
    saved: 3,
    inMemory: 1,
  });
});

it("클라이언트에는 @callable을 붙인 메서드만 열린다", async () => {
  const agent = await getAgentByName(exports.CounterAgent, "methods");
  await runInDurableObject(agent, (instance) => {
    expect([...instance.getCallableMethods().keys()]).toEqual(["increment"]);
  });
});
