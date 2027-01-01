import { parseArgs } from "node:util";
import { formatPaper, formatTagCounts } from "./format.ts";
import { rejectUnusedOptions } from "./options.ts";
import {
  countTags,
  filterBySource,
  filterByTag,
  filterSince,
  searchPapers,
  sortByDateDesc,
} from "./papers.ts";
import { loadPapers } from "./store.ts";
import type { Paper } from "./types.ts";

const USAGE = `사용법:
  paperdesk list [--since YYYY-MM-DD] [--source <출처>] [--tag <태그>]
  paperdesk search <검색어> [--tag <태그>]
  paperdesk tags`;

function printPapers(papers: Paper[]): void {
  if (papers.length === 0) {
    console.log("결과가 없습니다.");
    return;
  }
  for (const paper of sortByDateDesc(papers)) console.log(formatPaper(paper));
}

async function main(): Promise<void> {
  const { values, positionals } = parseArgs({
    allowPositionals: true,
    options: {
      since: { type: "string" },
      source: { type: "string" },
      tag: { type: "string" },
    },
  });
  const [command, argument] = positionals;
  const papers = await loadPapers();

  switch (command) {
    case "list": {
      let result = papers;
      if (values.since) result = filterSince(result, values.since);
      if (values.source !== undefined)
        result = filterBySource(result, values.source);
      if (values.tag !== undefined) result = filterByTag(result, values.tag);
      printPapers(result);
      return;
    }
    case "search": {
      if (!argument) throw new Error("검색어가 필요합니다.");
      rejectUnusedOptions("search", values, ["tag"]);
      let result = searchPapers(papers, argument);
      if (values.tag !== undefined) result = filterByTag(result, values.tag);
      printPapers(result);
      return;
    }
    case "tags":
      console.log(formatTagCounts(countTags(papers)));
      return;
    default:
      throw new Error(USAGE);
  }
}

main().catch((error: unknown) => {
  console.error(error instanceof Error ? error.message : error);
  process.exitCode = 1;
});
