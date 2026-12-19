#!/usr/bin/env bash
# 이 저장소에서만 개인 계정으로 Claude Code를 실행한다.
# 로그인 정보는 저장소 루트의 .claude-me/ 에 저장된다 (.gitignore 대상).
#
# 사용법 (저장소 어디서든):
#   ./scripts/claude-me.sh              # claude 실행
#   ./scripts/claude-me.sh auth status  # 인자는 claude에 그대로 전달
#   ./scripts/claude-me.sh --code       # VS Code로 열기 (VS Code를 끈 상태에서)
set -euo pipefail

repo_root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
export CLAUDE_CONFIG_DIR="${repo_root}/.claude-me"
cd "${repo_root}"

if [ "${1:-}" = "--code" ]; then
    exec code "${repo_root}"
fi
exec claude "$@"
