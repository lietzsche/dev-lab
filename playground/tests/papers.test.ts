import assert from "node:assert/strict";
import { test } from "node:test";
import {
  countTags,
  filterSince,
  searchPapers,
  sortByDateDesc,
} from "../src/papers.ts";
import type { Paper } from "../src/types.ts";

function paper(overrides: Partial<Paper>): Paper {
  return {
    id: "t-1",
    title: "Sample",
    abstract: "sample abstract",
    tags: [],
    date: "2026-01-01",
    source: "test",
    ...overrides,
  };
}

test("최신 날짜가 먼저 온다", () => {
  const result = sortByDateDesc([
    paper({ id: "old", date: "2026-01-01" }),
    paper({ id: "new", date: "2026-03-01" }),
  ]);
  assert.deepEqual(result.map((p) => p.id), ["new", "old"]);
});

test("제목에서 검색어를 찾는다", () => {
  const result = searchPapers(
    [paper({ id: "a", title: "Agent Tools" }), paper({ id: "b" })],
    "agent",
  );
  assert.deepEqual(result.map((p) => p.id), ["a"]);
});

test("기준일보다 오래된 논문은 제외한다", () => {
  const result = filterSince(
    [
      paper({ id: "old", date: "2026-01-01" }),
      paper({ id: "new", date: "2026-03-01" }),
    ],
    "2026-02-01",
  );
  assert.deepEqual(result.map((p) => p.id), ["new"]);
});

test("태그별 개수를 센다", () => {
  const counts = countTags([
    paper({ tags: ["agent", "cost"] }),
    paper({ tags: ["agent"] }),
  ]);
  assert.equal(counts.get("agent"), 2);
  assert.equal(counts.get("cost"), 1);
});
