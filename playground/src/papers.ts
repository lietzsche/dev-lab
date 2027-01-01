import type { Paper } from "./types.ts";

export function sortByDateDesc(papers: Paper[]): Paper[] {
  return [...papers].sort(
    (a, b) => b.date.localeCompare(a.date) || a.id.localeCompare(b.id),
  );
}

export function searchPapers(papers: Paper[], keyword: string): Paper[] {
  const needle = keyword.toLowerCase();
  return papers.filter(
    (paper) =>
      paper.title.toLowerCase().includes(needle) ||
      paper.abstract.toLowerCase().includes(needle),
  );
}

export function filterSince(papers: Paper[], since: string): Paper[] {
  const from = new Date(since).getTime();
  return papers.filter((paper) => new Date(paper.date).getTime() > from);
}

/** 출처가 일치하는 논문만 남긴다(대소문자 무시, 빈 값이면 오류). */
export function filterBySource(papers: Paper[], source: string): Paper[] {
  const wanted = source.trim().toLowerCase();
  if (!wanted) throw new Error("출처를 입력해 주세요.");
  return papers.filter((paper) => paper.source.toLowerCase() === wanted);
}

/** 태그가 정확히 일치하는 논문만 남긴다(대소문자 무시, 빈 값이면 오류). */
export function filterByTag(papers: Paper[], tag: string): Paper[] {
  const wanted = tag.trim().toLowerCase();
  if (!wanted) throw new Error("태그를 입력해 주세요.");
  return papers.filter((paper) =>
    paper.tags.some((t) => t.toLowerCase() === wanted),
  );
}

export function countTags(papers: Paper[]): Map<string, number> {
  const counts = new Map<string, number>();
  for (const tag of papers.flatMap((paper) => paper.tags)) {
    counts.set(tag, (counts.get(tag) ?? 0) + 1);
  }
  return counts;
}
