/** 명령이 쓰지 않는 옵션에 값이 있으면 오류를 던진다. */
export function rejectUnusedOptions(
  command: string,
  values: Record<string, unknown>,
  allowed: string[],
): void {
  const unused = Object.keys(values).filter(
    (name) => values[name] !== undefined && !allowed.includes(name),
  );
  if (unused.length === 0) return;
  const names = unused.map((name) => `--${name}`).join(", ");
  throw new Error(`${command} 명령에서 쓸 수 없는 옵션입니다: ${names}`);
}
