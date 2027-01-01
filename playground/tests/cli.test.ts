import assert from "node:assert/strict";
import { spawnSync } from "node:child_process";
import { test } from "node:test";
import { fileURLToPath } from "node:url";

const root = fileURLToPath(new URL("..", import.meta.url));

/** CLI를 별도 프로세스로 실행해 종료 코드와 출력을 돌려준다. */
function run(...args: string[]) {
  return spawnSync(
    process.execPath,
    ["--import", "tsx", "src/cli.ts", ...args],
    { cwd: root, encoding: "utf8" },
  );
}

test("search 결과를 --tag로 좁힌다 (대소문자 무시)", () => {
  const result = run("search", "prompt", "--tag", "COST");
  assert.equal(result.status, 0, result.stderr);
  assert.deepEqual(result.stdout.match(/p-\d+/g), ["p-002"]);
});

test("search에 없는 태그를 주면 결과가 없다고 알린다", () => {
  const result = run("search", "prompt", "--tag", "없는태그");
  assert.equal(result.status, 0, result.stderr);
  assert.match(result.stdout, /결과가 없습니다/);
});

const invalid: [string, string[], RegExp][] = [
  ["빈 태그", ["search", "prompt", "--tag", ""], /태그를 입력/],
  ["공백 태그", ["search", "prompt", "--tag", "   "], /태그를 입력/],
  [
    "--since",
    ["search", "prompt", "--since", "2026-12-01"],
    /쓸 수 없는 옵션입니다: --since/,
  ],
  [
    "--source",
    ["search", "prompt", "--source", "arxiv"],
    /쓸 수 없는 옵션입니다: --source/,
  ],
  ["검색어 없는 --tag", ["search", "--tag", "cost"], /검색어가 필요/],
];

for (const [name, args, message] of invalid) {
  test(`search 잘못된 입력은 오류다: ${name}`, () => {
    const result = run(...args);
    assert.equal(result.status, 1);
    assert.equal(result.stdout, "");
    assert.match(result.stderr, message);
  });
}
