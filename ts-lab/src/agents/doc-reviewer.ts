"use agent";
import { fileURLToPath } from "node:url";
import { useModel, useTool } from "@flue/runtime";
import { connectGateway } from "../flue-gateway.ts";
import { readOnlyTools } from "../tools/repo-files.ts";

// 모델 호출이 Cloudflare AI Gateway를 지나가게 한다.
connectGateway();

const PLAYGROUND = fileURLToPath(
  new URL("../../../playground", import.meta.url),
);
const [listFiles, readFile] = readOnlyTools(PLAYGROUND);

export function DocReviewer() {
  // 1. 모델
  useModel("deepseek/deepseek-flash", { thinkingLevel: "low" });

  // 2. 도구: 여기 적은 것만 쓸 수 있다
  useTool(listFiles);
  useTool(readFile);

  // 3. 지시
  return `너는 문서 검수자다. README.md의 설명이 실제 코드의 동작과 다른 곳을 찾는다.

- 먼저 파일 목록을 보고, README.md와 src/, tests/의 필요한 파일을 읽는다.
- 코드를 직접 읽고 확인한 것만 보고한다. 추측은 쓰지 않는다.
- 어긋난 곳마다 README의 문장, 코드의 파일:줄, 실제 동작을 적는다.
- 문체나 개선 제안은 쓰지 않는다. 어긋난 곳이 없으면 "없음"이라고 쓴다.
- 한국어로 짧게 쓴다.`;
}
DocReviewer.agentName = "doc-reviewer";
// 한 번의 요청은 길어도 3분 안에 끝낸다.
DocReviewer.durability = { maxAttempts: 1, timeoutMs: 180_000 };
