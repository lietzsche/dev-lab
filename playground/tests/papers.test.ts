import assert from "node:assert/strict";
import { test } from "node:test";
import {
  countTags,
  filterBySource,
  filterByTag,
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

test("초록의 대문자 단어도 대소문자 구분 없이 찾는다", () => {
  const result = searchPapers(
    [paper({ id: "a", abstract: "How JSON breaks" }), paper({ id: "b" })],
    "json",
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

const mixed = [
  paper({ id: "a", source: "arxiv", tags: ["agent", "cost"] }),
  paper({ id: "b", source: "blog", tags: ["cost"] }),
  paper({ id: "c", source: "arxiv-lite", tags: ["agents"] }),
];

test("출처가 같은 논문만 남긴다 (대소문자 무시)", () => {
  assert.deepEqual(filterBySource(mixed, "ArXiv").map((p) => p.id), ["a"]);
});

test("없는 출처면 빈 결과를 준다", () => {
  assert.deepEqual(filterBySource(mixed, "newsletter"), []);
});

test("빈 출처나 공백 출처는 오류다", () => {
  assert.throws(() => filterBySource(mixed, ""), /출처를 입력/);
  assert.throws(() => filterBySource(mixed, "   "), /출처를 입력/);
});

test("태그를 가진 논문만 남긴다 (정확히 일치, 대소문자 무시)", () => {
  assert.deepEqual(filterByTag(mixed, "Agent").map((p) => p.id), ["a"]);
});

test("없는 태그면 빈 결과를 준다", () => {
  assert.deepEqual(filterByTag(mixed, "security"), []);
});

test("빈 태그나 공백 태그는 오류다", () => {
  assert.throws(() => filterByTag(mixed, ""), /태그를 입력/);
  assert.throws(() => filterByTag(mixed, "   "), /태그를 입력/);
});
