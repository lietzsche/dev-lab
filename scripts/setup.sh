#!/usr/bin/env bash
# AX Agent Frameworks Lab 환경 확인
#   - 전역 설치는 하지 않는다. 없는 도구는 어느 단원에서 필요한지만 알려 준다.
#   - .env가 없으면 .env.example을 복사한다 (값은 학습자가 직접 채운다).

set -euo pipefail

project_root="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
cd "${project_root}"

missing_required=0

check_tool() {
    # $1: 명령, $2: 필요 여부(required|optional), $3: 쓰는 단원
    local name="$1" need="$2" where="$3" version
    if command -v "${name}" >/dev/null 2>&1; then
        version="$("${name}" --version 2>/dev/null | head -n 1 || true)"
        printf '  [OK]   %-13s %s\n' "${name}" "${version}"
    elif [ "${need}" = required ]; then
        printf '  [필수] %-13s 없음 — %s\n' "${name}" "${where}"
        missing_required=1
    else
        printf '  [선택] %-13s 없음 — %s\n' "${name}" "${where}"
    fi
}

printf '%s\n' '==> [1/3] 도구 확인'
check_tool git required '모든 단원'
check_tool node required 'C1, F0~F6 (Node 22 이상. Flue는 ts-lab 안의 Node 22.24를 씀)'
check_tool npm required 'C1, F0~F6'
check_tool python3 required 'F7·F8 (Python 3.11 이상)'
check_tool gh optional 'F6-8 GitHub Actions·Secrets'
check_tool docker optional 'F8-12 등 격리·로컬 서버 실습'
check_tool uv optional 'F7 (없으면 python3 -m venv와 pip를 씀)'

if command -v node >/dev/null 2>&1; then
    node_major="$(node -p 'process.versions.node.split(".")[0]')"
    if [ "${node_major}" -lt 22 ]; then
        printf '%s\n' '  [필수] Node 22 이상이 필요합니다.'
        missing_required=1
    fi
fi
if command -v python3 >/dev/null 2>&1; then
    if ! python3 -c 'import sys; raise SystemExit(0 if sys.version_info >= (3, 11) else 1)'; then
        printf '%s\n' '  [필수] Python 3.11 이상이 필요합니다.'
        missing_required=1
    fi
fi

printf '%s\n' '==> [2/3] .env'
if [ -f .env ]; then
    printf '%s\n' '  [OK]   .env 있음 (값은 표시하지 않음)'
else
    cp .env.example .env
    chmod 600 .env
    printf '%s\n' '  [생성] .env.example → .env  (DEEPSEEK_API_KEY를 직접 채우세요)'
fi

printf '%s\n' '==> [3/3] 디스크 여유 (node_modules·Docker 실습 참고)'
df -h . | tail -n 1 | awk '{ printf "  남은 공간: %s\n", $4 }'

echo
if [ "${missing_required}" -ne 0 ]; then
    printf '%s\n' '필수 도구가 빠졌습니다. 위 목록을 보고 설치한 뒤 다시 실행하세요.' >&2
    exit 1
fi
printf '%s\n' '준비 완료. 튜터에게 "공부 시작하자"라고 말하면 C1-1부터 진행합니다. 다른 단원부터 해도 됩니다.'
