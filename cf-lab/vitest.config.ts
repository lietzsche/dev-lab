import { cloudflareTest } from "@cloudflare/vitest-plugin";
import { defineConfig } from "vitest/config";

export default defineConfig({
  plugins: [cloudflareTest({ config: true })],
  // 첫 실행은 로컬 런타임을 준비하느라 기본 5초를 넘길 수 있다.
  test: { testTimeout: 30_000 },
});
