import { cloudflare } from "@cloudflare/vite-plugin";
import agents from "agents/vite";
import { defineConfig } from "vite";

// agents(): @callable 같은 데코레이터를 실행 가능한 코드로 바꿔 준다.
export default defineConfig({ plugins: [agents(), cloudflare()] });
