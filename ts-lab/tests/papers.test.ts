import assert from "node:assert/strict";
import { test } from "node:test";
import { loadPaper } from "../src/papers.ts";

test("id로 논문을 찾는다", async () => {
  assert.equal((await loadPaper("p-001")).source, "arxiv");
});

test("없는 id는 오류다", async () => {
  await assert.rejects(loadPaper("p-999"), /p-999/);
});
