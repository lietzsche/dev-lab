import assert from "node:assert/strict";
import { mkdir, mkdtemp, rm, symlink, writeFile } from "node:fs/promises";
import { tmpdir } from "node:os";
import { join } from "node:path";
import { test } from "node:test";
import {
  fauxAssistantMessage,
  fauxProvider,
  fauxToolCall,
} from "@earendil-works/pi-ai/providers/faux";
import { init } from "@flue/runtime";
import { start } from "@flue/runtime/node";
import { DocReviewer } from "../src/agents/doc-reviewer.ts";
import { readOnlyTools } from "../src/tools/repo-files.ts";

async function makeProject() {
  const base = await mkdtemp(join(tmpdir(), "doc-reviewer-"));
  const root = join(base, "project");
  await mkdir(join(root, "src"), { recursive: true });
  await mkdir(join(root, "node_modules"));
  await writeFile(join(base, "secret.txt"), "비밀");
  await writeFile(join(root, ".env"), "KEY=비밀");
  await writeFile(join(root, "node_modules", "a.js"), "");
  await writeFile(join(root, "README.md"), "첫 줄\n둘째 줄");
  await writeFile(join(root, "src", "cli.ts"), "");
  await symlink(join(base, "secret.txt"), join(root, "link.txt"));
  return { base, tools: readOnlyTools(root) };
}

test("파일 목록에서 숨김 파일과 node_modules를 뺀다", async (t) => {
  const { base, tools } = await makeProject();
  t.after(() => rm(base, { recursive: true }));
  const result = await tools[0].run({ data: {} } as never);
  assert.deepEqual(result, { output: "README.md\nsrc/cli.ts" });
});

test("파일을 줄 번호와 함께 읽는다", async (t) => {
  const { base, tools } = await makeProject();
  t.after(() => rm(base, { recursive: true }));
  const result = await tools[1].run({ data: { path: "README.md" } } as never);
  assert.deepEqual(result, { output: "1: 첫 줄\n2: 둘째 줄" });
});

test("프로젝트 밖과 숨김 파일은 읽지 못한다", async (t) => {
  const { base, tools } = await makeProject();
  t.after(() => rm(base, { recursive: true }));
  for (const path of ["../secret.txt", ".env", "link.txt"]) {
    await assert.rejects(
      async () => tools[1].run({ data: { path } } as never),
      /읽을 수 없는 경로/,
      path,
    );
  }
});

test("하네스가 도구를 실행하고 결과를 다음 모델 호출에 넣는다", async () => {
  const faux = fauxProvider({
    provider: "deepseek",
    models: [{ id: "deepseek-flash" }],
  });
  const seen: string[] = [];
  faux.setResponses([
    fauxAssistantMessage(fauxToolCall("read_file", { path: "README.md" }), {
      stopReason: "toolUse",
    }),
    (context) => {
      seen.push(JSON.stringify(context));
      return fauxAssistantMessage("없음");
    },
  ]);
  await using _flue = await start({
    agents: [DocReviewer],
    providers: [faux.provider],
  });
  const reviewer = init(DocReviewer);
  const reply = await reviewer.read(await reviewer.dispatch("검수해 줘"));

  assert.equal(reply.text, "없음");
  assert.equal(faux.state.callCount, 2);
  assert.match(seen[0]!, /1: # PaperDesk/);
  assert.doesNotMatch(seen[0]!, /"name":"(write|edit|bash)"/);
});
