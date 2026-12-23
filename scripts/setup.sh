#!/usr/bin/env bash
# Linux / macOS / WSL 개발 환경 준비
#   1) JDK 확인 → Maven Wrapper로 Maven·Jena 의존성 내려받기 (O0~O4, Java 구간)
#   2) Python 가상환경(.venv) 생성 및 editable install (O5~O6, Python 구간)

set -euo pipefail

project_root="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
venv_dir="${project_root}/.venv"
python_bin="${PYTHON_BIN:-python3}"

printf '%s\n' '==> [1/2] Java (java-lab)'
if [ -n "${JAVA_HOME:-}" ] && [ -x "${JAVA_HOME}/bin/java" ]; then
    java_bin="${JAVA_HOME}/bin/java"
elif command -v java >/dev/null 2>&1; then
    java_bin="$(command -v java)"
else
    printf '%s\n' '오류: JDK 25 LTS가 필요합니다.' >&2
    exit 1
fi
java_version="$("${java_bin}" -version 2>&1 | head -n 1)"
printf '%s\n' "${java_version}"
java_major="$(printf '%s\n' "${java_version}" | sed -n 's/.*version "\([0-9]*\).*/\1/p')"
if [ -z "${java_major}" ] || [ "${java_major}" -lt 25 ]; then
    printf '%s\n' '오류: JDK 25 LTS가 필요합니다.' >&2
    exit 1
fi
# 전역 mvn 설치 없이 Wrapper가 Maven을 ~/.m2/wrapper 아래에 내려받는다.
(cd "${project_root}/java-lab" && sh ./mvnw -q -B test-compile)
printf '%s\n' '  [OK] Maven Wrapper · Apache Jena 의존성 준비 완료'

printf '%s\n' '==> [2/2] Python (.venv)'
"${python_bin}" -m venv "${venv_dir}"
"${venv_dir}/bin/python" -m pip install -q -e "${project_root}[quality,test]"
printf '%s\n' '  [OK] .venv 준비 완료'

echo
echo "Development environment is ready."
echo "Java 실행:   cd java-lab && ./mvnw -q compile exec:java"
echo "Java 테스트: cd java-lab && ./mvnw -q test"
echo "Python 활성화: source .venv/bin/activate"
echo "Optional semantic libraries (O5+): python -m pip install -e '.[semantic]'"
echo "Optional serving/MCP libraries (O6+): python -m pip install -e '.[serving]'"
