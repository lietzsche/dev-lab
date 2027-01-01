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
      paper.abstract.includes(needle),
  );
}

export function filterSince(papers: Paper[], since: string): Paper[] {
  const from = new Date(since).getTime();
  return papers.filter((paper) => new Date(paper.date).getTime() > from);
}

export function countTags(papers: Paper[]): Map<string, number> {
  const counts = new Map<string, number>();
  for (const tag of papers.flatMap((paper) => paper.tags)) {
    counts.set(tag, (counts.get(tag) ?? 0) + 1);
  }
  return counts;
}
