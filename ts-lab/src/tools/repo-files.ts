import { readdir, readFile, realpath } from "node:fs/promises";
import { join, relative, sep } from "node:path";
import { defineTool } from "@flue/runtime";
import * as v from "valibot";

const HIDDEN = new Set(["node_modules", "package-lock.json"]);

function isVisible(path: string): boolean {
  return path
    .split(sep)
    .every((part) => !part.startsWith(".") && !HIDDEN.has(part));
}

/** root 아래에서 보여 줘도 되는 파일의 상대 경로만 모은다. */
async function listFiles(root: string): Promise<string[]> {
  const entries = await readdir(root, { withFileTypes: true });
  const nested = await Promise.all(
    entries
      .filter((entry) => isVisible(entry.name))
      .map(async (entry) => {
        if (entry.isFile()) return [entry.name];
        if (!entry.isDirectory()) return [];
        const children = await listFiles(join(root, entry.name));
        return children.map((child) => join(entry.name, child));
      }),
  );
  return nested.flat().sort();
}

/** root 밖이거나 숨긴 파일이면 읽지 않고 오류를 던진다. */
async function readVisibleFile(root: string, path: string): Promise<string> {
  const base = await realpath(root);
  const target = await realpath(join(base, path));
  const inside = relative(base, target);
  if (!isVisible(inside)) throw new Error(`읽을 수 없는 경로입니다: ${path}`);
  return readFile(target, "utf8");
}

/** 에이전트에게 줄 읽기 전용 도구 두 개. 쓰기·명령 실행 도구는 없다. */
export function readOnlyTools(root: string) {
  return [
    defineTool({
      name: "list_files",
      description: "검수할 프로젝트의 파일 경로를 모두 보여 준다.",
      input: v.object({}),
      async run() {
        return { output: (await listFiles(root)).join("\n") };
      },
    }),
    defineTool({
      name: "read_file",
      description:
        "파일 하나를 줄 번호와 함께 읽는다. 경로는 list_files가 준 값을 쓴다.",
      input: v.object({ path: v.string() }),
      async run({ data }) {
        const text = await readVisibleFile(root, data.path);
        const lines = text.split("\n").map((line, i) => `${i + 1}: ${line}`);
        return { output: lines.join("\n") };
      },
    }),
  ] as const;
}
