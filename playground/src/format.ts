import type { Paper } from "./types.ts";

export function formatPaper(paper: Paper): string {
  return `${paper.id}  ${paper.date}  ${paper.title}  [${paper.tags.join(", ")}]`;
}

export function formatTagCounts(counts: Map<string, number>): string {
  return [...counts]
    .sort(([a, x], [b, y]) => y - x || a.localeCompare(b))
    .map(([tag, count]) => `${tag}: ${count}`)
    .join("\n");
}
