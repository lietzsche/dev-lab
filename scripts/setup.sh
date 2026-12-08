#!/usr/bin/env bash

set -euo pipefail

project_root="$(cd -- "$(dirname -- "${BASH_SOURCE[0]}")/.." && pwd)"
venv_dir="${project_root}/.venv"
python_bin="${PYTHON_BIN:-python3}"

"${python_bin}" -m venv "${venv_dir}"
"${venv_dir}/bin/python" -m pip install -e "${project_root}[quality,test]"

echo
echo "Development environment is ready."
echo "Activate it with: source .venv/bin/activate"
echo "Optional semantic libraries (O1-2+): python -m pip install -e '.[semantic]'"
echo "Optional serving/MCP libraries (O6+): python -m pip install -e '.[serving]'"
