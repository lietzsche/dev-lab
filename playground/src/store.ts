import { readFile } from "node:fs/promises";
import type { Paper } from "./types.ts";

const DEFAULT_PATH = new URL("../data/papers.json", import.meta.url);

export async function loadPapers(
  path: string | URL = DEFAULT_PATH,
): Promise<Paper[]> {
  return JSON.parse(await readFile(path, "utf8")) as Paper[];
}
