import { bindings, defineConfig, exports } from "cf/config";
import * as entrypoint from "./src/index.ts" with { type: "cf-worker" };

export default defineConfig({
  worker: {
    name: "paperdesk-assistant",
    entrypoint,
    compatibilityDate: "2026-12-17",
    compatibilityFlags: ["nodejs_compat"],
    // 이 Worker가 내놓는 Durable Object 클래스와 저장 방식
    exports: {
      HelloAgent: exports.durableObject({ storage: "sqlite" }),
      CounterAgent: exports.durableObject({ storage: "sqlite" }),
    },
    // 코드에서 env.HelloAgent로 그 클래스를 찾게 해 주는 연결(바인딩)
    env: {
      HelloAgent: bindings.durableObject({
        worker: "paperdesk-assistant",
        exportName: "HelloAgent",
      }),
      CounterAgent: bindings.durableObject({
        worker: "paperdesk-assistant",
        exportName: "CounterAgent",
      }),
    },
  },
});
