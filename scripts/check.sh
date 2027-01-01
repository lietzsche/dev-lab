#!/usr/bin/env bash
# AX Agent Tools Lab 통합 검사 (소스를 고치지 않는다)

set -euo pipefail

project_root="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
cd "${project_root}"

expected_units=26

printf '%s\n' '==> required files'
required_files=(
    README.md
    CURRICULUM.md
    PROGRESS.md
    AGENTS.md
    CLAUDE.md
    STUDY_ROADMAP.md
    TOOLS_CHEATSHEET.md
    .env.example
    scripts/setup.sh
    scripts/check.sh
    scripts/check.ps1
)
for file in "${required_files[@]}"; do
    test -s "${file}"
    printf '  [OK] %s\n' "${file}"
done

printf '%s\n' '==> bash syntax'
for script in scripts/setup.sh scripts/check.sh; do
    bash -n "${script}"
    printf '  [OK] %s\n' "${script}"
done

printf '%s\n' '==> curriculum/progress IDs'
id_re='X[0-9]-[0-9][0-9]*'
curriculum_heading_ids="$(sed -n "s/^### \[\(${id_re}\)\].*/\1/p" CURRICULUM.md | sort -u)"
curriculum_table_ids="$(sed -n "s/^| \*\*\(${id_re}\)\*\* |.*/\1/p" CURRICULUM.md | sort -u)"
progress_ids="$(sed -n "s/^| \*\*\(${id_re}\)\*\* |.*/\1/p" PROGRESS.md | sort -u)"

if [ "$(printf '%s\n' "${curriculum_heading_ids}" | sed '/^$/d' | wc -l)" -ne "${expected_units}" ]; then
    printf '오류: 커리큘럼 소단원은 %s개여야 합니다.\n' "${expected_units}" >&2
    exit 1
fi
if [ "${curriculum_heading_ids}" != "${curriculum_table_ids}" ] || [ "${curriculum_heading_ids}" != "${progress_ids}" ]; then
    printf '%s\n' '오류: CURRICULUM과 PROGRESS의 단원 ID가 일치하지 않습니다.' >&2
    exit 1
fi

valid_state_count="$(grep -cE '^\| \*\*X[0-9]-[0-9]+\*\* \|.*\| (대기|진행 중|완료|건너뜀) \|.*\|$' PROGRESS.md)"
in_progress_count="$(grep -cE '^\| \*\*X[0-9]-[0-9]+\*\* \|.*\| 진행 중 \|' PROGRESS.md || true)"
skipped_required="$(grep -E '^\| \*\*X[0-9]-[0-9]+\*\* \|.*\| 건너뜀 \|' PROGRESS.md | grep -v '\*\*X5-3\*\*' || true)"
if [ "${valid_state_count}" -ne "${expected_units}" ] || [ "${in_progress_count}" -gt 1 ]; then
    printf '%s\n' '오류: 진도 상태가 유효하지 않거나 진행 중인 단원이 둘 이상입니다.' >&2
    exit 1
fi
if [ -n "${skipped_required}" ]; then
    printf '%s\n' '오류: 선택 단원(X5-3)만 건너뜀으로 둘 수 있습니다.' >&2
    exit 1
fi
printf '  [OK] %s IDs and valid progress states\n' "${expected_units}"

printf '%s\n' '==> roadmap registration'
grep -q 'learn/ax-agent-tools' STUDY_ROADMAP.md
printf '%s\n' '  [OK] STUDY_ROADMAP.md lists learn/ax-agent-tools'

printf '%s\n' '==> secrets'
if git ls-files --error-unmatch .env >/dev/null 2>&1; then
    printf '%s\n' '오류: .env가 Git에 추적되고 있습니다.' >&2
    exit 1
fi
# 추적 파일 + 아직 추적하지 않은(무시되지 않은) 파일에서 키 모양 문자열을 찾는다.
secret_pattern='(sk-[A-Za-z0-9_-]{20,}|AKIA[0-9A-Z]{16}|gh[pousr]_[A-Za-z0-9]{30,}|github_pat_[A-Za-z0-9_]{30,}|xox[abpr]-[A-Za-z0-9-]{10,}|AIza[0-9A-Za-z_-]{35})'
if git grep --untracked -n -I -E "${secret_pattern}" -- ':!scripts/check.sh' ':!scripts/check.ps1'; then
    printf '%s\n' '오류: API 키로 보이는 문자열이 있습니다. .env로 옮기세요.' >&2
    exit 1
fi
printf '%s\n' '  [OK] no key-like strings, .env untracked'

printf '%s\n' '==> machine-specific path check'
forbidden_pattern='(/mnt/[a-z]/|/home/[^/]+/|/Users/[^/]+/|(^|[[:space:]])[A-Za-z]:[/\\])'
if git grep --untracked -n -I -E "${forbidden_pattern}" -- ':!scripts/check.sh' ':!scripts/check.ps1'; then
    printf '%s\n' '오류: 특정 머신의 절대 경로가 포함돼 있습니다.' >&2
    exit 1
fi
printf '%s\n' '  [OK] no machine-specific paths'

# 실습 폴더는 해당 단원에서 생긴다. 있는 것만 테스트한다.
for node_dir in playground ts-lab capstone; do
    if [ -f "${node_dir}/package.json" ]; then
        printf '==> %s tests (npm)\n' "${node_dir}"
        if [ ! -d "${node_dir}/node_modules" ]; then
            printf '오류: %s/node_modules가 없습니다. (cd %s && npm ci) 후 다시 실행하세요.\n' "${node_dir}" "${node_dir}" >&2
            exit 1
        fi
        (cd "${node_dir}" && npm test --silent)
        printf '  [OK] %s\n' "${node_dir}"
    fi
done
if [ -d py-lab ]; then
    printf '%s\n' '==> py-lab tests (pytest)'
    if [ ! -x py-lab/.venv/bin/python ]; then
        printf '%s\n' '오류: py-lab/.venv가 없습니다. 튜터 안내대로 가상환경을 만든 뒤 다시 실행하세요.' >&2
        exit 1
    fi
    (cd py-lab && .venv/bin/python -m pytest -q)
    printf '%s\n' '  [OK] py-lab'
fi

git diff --check
printf '%s\n' '[SUCCESS] AX Agent Tools Lab checks passed'
