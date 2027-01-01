import assert from "node:assert/strict";
import { test } from "node:test";
import { rejectUnusedOptions } from "../src/options.ts";

test("허용된 옵션이나 값이 없는 옵션은 통과한다", () => {
  rejectUnusedOptions("search", {}, ["tag"]);
  rejectUnusedOptions("search", { tag: "agent", since: undefined }, ["tag"]);
});

test("쓰지 않는 옵션은 빈 값이어도 오류다", () => {
  assert.throws(
    () => rejectUnusedOptions("search", { tag: "agent", source: "" }, ["tag"]),
    { message: "search 명령에서 쓸 수 없는 옵션입니다: --source" },
  );
});

test("쓰지 않는 옵션이 여럿이면 모두 알려 준다", () => {
  assert.throws(
    () =>
      rejectUnusedOptions(
        "search",
        { since: "2026-01-01", source: "arxiv" },
        ["tag"],
      ),
    { message: "search 명령에서 쓸 수 없는 옵션입니다: --since, --source" },
  );
});
