#!/usr/bin/env bash
# Claude가 답을 끝내려 할 때 테스트를 돌린다.
# 실패하면 종료 코드 2로 막고, stderr에 쓴 이유를 Claude에게 돌려준다.
cd "${CLAUDE_PROJECT_DIR:-.}" || exit 2

if output="$(npm test 2>&1)"; then
    exit 0
fi

{
    echo "테스트가 실패해서 끝낼 수 없다. 원인을 고친 뒤 다시 끝내라."
    grep -E '^not ok|error' <<<"${output}" | head -n 10
} >&2
exit 2
