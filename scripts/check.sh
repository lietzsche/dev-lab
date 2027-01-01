#!/usr/bin/env bash
# AX Agent Frameworks Lab 통합 검사 (소스를 고치지 않는다)

set -euo pipefail

project_root="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
cd "${project_root}"

# 처음 만든 단원 수. 학습 중 단원을 덧붙일 수는 있지만 줄이지는 않는다.
min_units=136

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
# 단원 ID: C1-<번호> 또는 F<단계>-<번호>, 학습 중 덧붙인 단원은 끝에 소문자 하나(F1-7a)
id_re='[CF][0-9]-[0-9][0-9]*[a-z]\{0,1\}'
curriculum_ids="$(sed -n "s/^### \[\(${id_re}\)\].*/\1/p" CURRICULUM.md | sort)"
progress_ids="$(sed -n "s/^| \*\*\(${id_re}\)\*\* |.*/\1/p" PROGRESS.md | sort)"
unit_count="$(printf '%s\n' "${curriculum_ids}" | sed '/^$/d' | wc -l)"

if [ "${unit_count}" -lt "${min_units}" ]; then
    printf '오류: 커리큘럼 소단원이 %s개 이상이어야 합니다(현재 %s개).\n' "${min_units}" "${unit_count}" >&2
    exit 1
fi
if [ -n "$(printf '%s\n' "${curriculum_ids}" | uniq -d)" ]; then
    printf '%s\n' '오류: CURRICULUM에 같은 단원 ID가 두 번 있습니다.' >&2
    exit 1
fi
if [ "${curriculum_ids}" != "${progress_ids}" ]; then
    printf '%s\n' '오류: CURRICULUM과 PROGRESS의 단원 ID가 일치하지 않습니다.' >&2
    diff <(printf '%s\n' "${curriculum_ids}") <(printf '%s\n' "${progress_ids}") >&2 || true
    exit 1
fi

row_re='^\| \*\*[CF][0-9]-[0-9]+[a-z]?\*\* \|'
valid_state_count="$(grep -cE "${row_re}.*\| (대기|진행 중|완료|건너뜀) \|.*\|$" PROGRESS.md)"
in_progress_count="$(grep -cE "${row_re}.*\| 진행 중 \|" PROGRESS.md || true)"
if [ "${valid_state_count}" -ne "${unit_count}" ] || [ "${in_progress_count}" -gt 1 ]; then
    printf '%s\n' '오류: 진도 상태가 유효하지 않거나 진행 중인 단원이 둘 이상입니다.' >&2
    exit 1
fi
printf '  [OK] %s IDs and valid progress states\n' "${unit_count}"

printf '%s\n' '==> roadmap registration'
grep -q 'learn/ax-agent-frameworks' STUDY_ROADMAP.md
printf '%s\n' '  [OK] STUDY_ROADMAP.md lists learn/ax-agent-frameworks'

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
for node_dir in playground cf-lab ts-lab mastra-lab; do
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
printf '%s\n' '[SUCCESS] AX Agent Frameworks Lab checks passed'
