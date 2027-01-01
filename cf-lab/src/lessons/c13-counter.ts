// C1-3: 터미널에서 CounterAgent의 @callable 메서드를 부른다.
// 먼저 다른 터미널에서 `npm run dev`를 켜 둔다.
import { AgentClient } from "agents/client";
import type { CounterAgent } from "../agents/counter.ts";

const host = "localhost:5173";

async function addTwice(name: string) {
  const agent = new AgentClient<CounterAgent>({
    agent: "CounterAgent",
    name,
    host,
  });
  await agent.ready;
  console.log(await agent.stub.increment(1));
  console.log(await agent.stub.increment(1));
  agent.close();
}

await addTwice("alice");
await addTwice("bob");
