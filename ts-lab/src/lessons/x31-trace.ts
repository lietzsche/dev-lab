// X3-1 스텝 2: 마지막 에이전트 실행 기록을 모델 호출별로 보여 준다(무료).
// 표 구조는 Flue 2.3.1의 로컬 저장 형식이라 버전이 바뀌면 달라질 수 있다.
import { DatabaseSync } from "node:sqlite";

const DB = "node_modules/.cache/flue/run.db";

interface StoredRecord {
  type: string;
  toolCallId?: string;
  toolName?: string;
  name?: string;
  arguments?: unknown;
  isError?: boolean;
  content?: { type: string; text?: string }[];
  usage?: { input: number; output: number; cacheRead: number };
  stopReason?: string;
}

function loadLastRun(): StoredRecord[] {
  const db = new DatabaseSync(DB, { readOnly: true });
  try {
    const last = db
      .prepare(
        "SELECT session_key FROM flue_agent_submissions ORDER BY sequence DESC LIMIT 1",
      )
      .get() as { session_key: string } | undefined;
    if (!last) throw new Error("실행 기록이 없습니다. 에이전트를 먼저 실행하세요.");
    const [agent, id] = JSON.parse(
      last.session_key.slice(last.session_key.indexOf("[")),
    ) as [string, string];
    const rows = db
      .prepare(
        "SELECT data FROM flue_conversation_stream_batches WHERE path = ? ORDER BY seq",
      )
      .all(`agents/${agent}/${id}`) as { data: string }[];
    return rows.flatMap((row) => JSON.parse(row.data) as StoredRecord[]);
  } finally {
    db.close();
  }
}

function argumentsText(value: unknown): string {
  return typeof value === "string" ? value : JSON.stringify(value ?? {});
}

let call = 0;
let requests: string[] = [];
for (const record of loadLastRun()) {
  switch (record.type) {
    case "user_message":
      console.log(`[나] ${record.content?.[0]?.text ?? ""}`);
      break;
    case "assistant_tool_call":
      requests.push(`${record.name} ${argumentsText(record.arguments)}`);
      break;
    case "assistant_message_completed": {
      const { input = 0, cacheRead = 0, output = 0 } = record.usage ?? {};
      console.log(
        `\n=== 모델 호출 ${++call}: 새 입력 ${input} + 캐시 ${cacheRead}, 출력 ${output}`,
      );
      for (const request of requests) console.log(`  모델의 부탁 → ${request}`);
      if (requests.length === 0) console.log("  부탁 없음 → 최종 답, 반복 끝");
      requests = [];
      break;
    }
    case "tool_outcome": {
      const raw = record.content?.map((part) => part.text ?? "").join("") ?? "";
      // 성공한 결과는 JSON 문자열로 저장되어 있어 풀어서 보여 준다.
      const text = raw.startsWith('"') ? (JSON.parse(raw) as string) : raw;
      const label = record.isError ? "오류" : "결과";
      const firstLine = text.split("\n")[0]?.slice(0, 50) ?? "";
      console.log(`  하네스의 ${label} ← ${text.length}자: ${firstLine}`);
      break;
    }
  }
}
