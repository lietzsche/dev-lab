import { createProvider, envApiKeyAuth } from "@earendil-works/pi-ai";
import { openAICompletionsApi } from "@earendil-works/pi-ai/api/openai-completions.lazy";
import { deepseekProvider } from "@earendil-works/pi-ai/providers/deepseek";
import { setProvider } from "@flue/runtime";
import { gatewayConnection } from "./gateway.ts";

/** Flue의 deepseek 연결을 Cloudflare AI Gateway 주소로 바꾼다. */
export function connectGateway(): void {
  // 게이트웨이를 설정하지 않았으면 DeepSeek으로 바로 보낸다.
  if (!process.env.CLOUDFLARE_ACCOUNT_ID) return;
  const { baseURL, headers } = gatewayConnection();
  setProvider(
    createProvider({
      id: "deepseek",
      name: "DeepSeek (AI Gateway)",
      baseUrl: baseURL,
      auth: { apiKey: envApiKeyAuth("DeepSeek API key", ["DEEPSEEK_API_KEY"]) },
      models: deepseekProvider()
        .getModels()
        .map((model) => ({
          ...model,
          baseUrl: baseURL,
          headers,
          // 게이트웨이 주소면 pi-ai가 생각 강도를 빼고 보내므로 켜 둔다.
          compat: { ...model.compat, supportsReasoningEffort: true },
        })),
      api: openAICompletionsApi(),
    }),
  );
}
