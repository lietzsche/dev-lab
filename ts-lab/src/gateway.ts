import { createDeepSeek } from "@ai-sdk/deepseek";

function required(name: string): string {
  const value = process.env[name];
  if (!value) throw new Error(`.env의 ${name}가 비어 있습니다.`);
  return value;
}

/** 게이트웨이의 DeepSeek 주소와 인증 헤더를 .env에서 만든다. */
export function gatewayConnection() {
  const account = required("CLOUDFLARE_ACCOUNT_ID");
  if (!/^[0-9a-f]{32}$/.test(account)) {
    throw new Error("CLOUDFLARE_ACCOUNT_ID는 32자리 16진수여야 합니다.");
  }
  const gateway = required("CLOUDFLARE_AI_GATEWAY_ID");
  return {
    baseURL: `https://gateway.ai.cloudflare.com/v1/${account}/${gateway}/deepseek`,
    headers: {
      "cf-aig-authorization": `Bearer ${required("CLOUDFLARE_API_TOKEN")}`,
    },
  };
}

/** DeepSeek을 Cloudflare AI Gateway를 거쳐 부르는 provider를 만든다. */
export function createGatewayDeepSeek(extraHeaders: Record<string, string> = {}) {
  const { baseURL, headers } = gatewayConnection();
  return createDeepSeek({
    apiKey: required("DEEPSEEK_API_KEY"),
    baseURL,
    headers: { ...headers, ...extraHeaders },
  });
}
