import { readFile } from "node:fs/promises";

export interface Paper {
  id: string;
  title: string;
  abstract: string;
  tags: string[];
  /** YYYY-MM-DD */
  date: string;
  source: string;
}

const DATA = new URL("../data/papers.json", import.meta.url);

export async function loadPaper(id: string): Promise<Paper> {
  const papers = JSON.parse(await readFile(DATA, "utf8")) as Paper[];
  const paper = papers.find((candidate) => candidate.id === id);
  if (!paper) throw new Error(`논문을 찾을 수 없습니다: ${id}`);
  return paper;
}
