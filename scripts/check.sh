#!/usr/bin/env bash

set -euo pipefail

project_root="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
cd "${project_root}"

required_files=(
    README.md
    CURRICULUM.md
    PROGRESS.md
    AGENTS.md
    PYTHON_CHEATSHEET.md
    STUDY_ROADMAP.md
    pyproject.toml
    scripts/setup.sh
    scripts/setup.ps1
    scripts/check.sh
    scripts/check.ps1
    java-lab/pom.xml
    java-lab/mvnw
    java-lab/mvnw.cmd
    java-lab/.mvn/wrapper/maven-wrapper.properties
    src/ontology_lab/__main__.py
    examples/o1_1_rdb_vs_triple.py
    examples/o2_3_owa_vs_cwa.py
    examples/o5_1_mini_ontobricks_pipeline.py
    tests/test_examples.py
)

printf '%s\n' '==> required files'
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
curriculum_heading_ids="$(sed -n 's/^### \[\(O[0-9]-[0-9][0-9]*\)\].*/\1/p' CURRICULUM.md | sort -u)"
curriculum_table_ids="$(sed -n 's/^| \*\*\(O[0-9]-[0-9][0-9]*\)\*\* |.*/\1/p' CURRICULUM.md | sort -u)"
progress_ids="$(sed -n 's/^| \*\*\(O[0-9]-[0-9][0-9]*\)\*\* |.*/\1/p' PROGRESS.md | sort -u)"

if [ "$(printf '%s\n' "${curriculum_heading_ids}" | sed '/^$/d' | wc -l)" -ne 35 ]; then
    printf '%s\n' '오류: 커리큘럼 소단원은 35개여야 합니다.' >&2
    exit 1
fi
if [ "${curriculum_heading_ids}" != "${curriculum_table_ids}" ] || [ "${curriculum_heading_ids}" != "${progress_ids}" ]; then
    printf '%s\n' '오류: CURRICULUM과 PROGRESS의 단원 ID가 일치하지 않습니다.' >&2
    exit 1
fi

valid_state_count="$(grep -cE '^\| \*\*O[0-9]-[0-9]+\*\* \|.*\| (대기|진행 중|완료) \|.*\|$' PROGRESS.md)"
in_progress_count="$(grep -c '| 진행 중 |' PROGRESS.md || true)"
if [ "${valid_state_count}" -ne 35 ] || [ "${in_progress_count}" -gt 1 ]; then
    printf '%s\n' '오류: 진도 상태가 유효하지 않거나 진행 중인 단원이 둘 이상입니다.' >&2
    exit 1
fi
printf '%s\n' '  [OK] 35 IDs and valid progress states'

printf '%s\n' '==> roadmap checkpoints'
for document in README.md CURRICULUM.md PROGRESS.md; do
    grep -q 'O0~O1' "${document}"
    grep -q 'O2~O3' "${document}"
    grep -q 'O4~O5' "${document}"
done
grep -q 'learn/ax-ontology' STUDY_ROADMAP.md
printf '%s\n' '  [OK] checkpoints and roadmap registration are consistent'

printf '%s\n' '==> machine-specific path check'
forbidden_pattern='(/mnt/[a-z]/|/home/[^/]+/|(^|[[:space:]])[A-Za-z]:[/\\])'
if git grep -n -E "${forbidden_pattern}" -- ':!scripts/check.sh' ':!scripts/check.ps1'; then
    printf '%s\n' '오류: 특정 머신의 절대 경로가 포함돼 있습니다.' >&2
    exit 1
fi
printf '%s\n' '  [OK] no machine-specific paths'

printf '%s\n' '==> python examples and unittest'
if [ -x "${project_root}/.venv/bin/python" ]; then
    python_bin="${project_root}/.venv/bin/python"
else
    python_bin="${PYTHON_BIN:-python3}"
fi

PYTHONPATH="src:." "${python_bin}" -m ontology_lab >/dev/null
PYTHONPATH="src:." "${python_bin}" examples/o1_1_rdb_vs_triple.py >/dev/null
PYTHONPATH="src:." "${python_bin}" examples/o2_3_owa_vs_cwa.py >/dev/null
PYTHONPATH="src:." "${python_bin}" examples/o5_1_mini_ontobricks_pipeline.py >/dev/null
PYTHONPATH="src:." "${python_bin}" -m unittest discover -s tests -v

if [ -x "${project_root}/.venv/bin/ruff" ]; then
    printf '%s\n' '==> ruff'
    "${project_root}/.venv/bin/ruff" format --check src examples tests
    "${project_root}/.venv/bin/ruff" check src examples tests
fi
if [ -x "${project_root}/.venv/bin/python" ] && "${project_root}/.venv/bin/python" -m mypy --version >/dev/null 2>&1; then
    printf '%s\n' '==> mypy'
    "${project_root}/.venv/bin/python" -m mypy
fi

printf '%s\n' '==> java-lab maven test (Maven Wrapper)'
if [ -n "${JAVA_HOME:-}" ] && [ -x "${JAVA_HOME}/bin/java" ]; then
    java_bin="${JAVA_HOME}/bin/java"
elif command -v java >/dev/null 2>&1; then
    java_bin="$(command -v java)"
else
    printf '%s\n' '오류: JDK 25 LTS가 필요합니다.' >&2
    exit 1
fi
java_version="$("${java_bin}" -version 2>&1 | head -n 1)"
java_major="$(printf '%s\n' "${java_version}" | sed -n 's/.*version "\([0-9]*\).*/\1/p')"
if [ -z "${java_major}" ] || [ "${java_major}" -lt 25 ]; then
    printf '%s\n' '오류: JDK 25 LTS가 필요합니다.' >&2
    exit 1
fi
(cd java-lab && sh ./mvnw -q -B test)
printf '%s\n' '  [OK] java-lab tests passed'

git diff --check
printf '%s\n' '[SUCCESS] AX Ontology & OntoBricks Lab checks passed'
