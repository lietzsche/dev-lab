import { routeAgentRequest } from "agents";

// Durable Object 클래스는 Worker의 진입 파일에서 export해야 한다.
export { CounterAgent } from "./agents/counter.ts";
export { HelloAgent } from "./agents/hello.ts";

export default {
  async fetch(request: Request, env: Env): Promise<Response> {
    // /agents/hello-agent/<이름> → 그 이름의 HelloAgent
    return (
      (await routeAgentRequest(request, env)) ??
      new Response("Not found\n", { status: 404 })
    );
  },
} satisfies ExportedHandler<Env>;
