# Windows PowerShell 개발 환경 준비
#   1) JDK 확인 → Maven Wrapper로 Maven·Jena 의존성 내려받기 (O0~O4, Java 구간)
#   2) Python 가상환경(.venv) 생성 및 editable install (O5~O6, Python 구간)
# 실행: powershell -ExecutionPolicy Bypass -File scripts/setup.ps1

Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$venvDir = Join-Path $projectRoot ".venv"
$pythonBin = if ($env:PYTHON_BIN) { $env:PYTHON_BIN } else { "python" }

Write-Host "==> [1/2] Java (java-lab)"
if (-not (Get-Command java -ErrorAction SilentlyContinue)) {
    throw "JDK 17 이상이 필요합니다. (예: winget install EclipseAdoptium.Temurin.17.JDK)"
}
# java -version은 stderr로 출력하므로 cmd를 거쳐 한 줄만 표시한다.
cmd /c "java -version 2>&1" | Select-Object -First 1 | Write-Host

# 전역 mvn 설치 없이 Wrapper가 Maven을 사용자 홈의 .m2\wrapper 아래에 내려받는다.
Push-Location (Join-Path $projectRoot "java-lab")
try {
    & .\mvnw.cmd -q -B test-compile
    if ($LASTEXITCODE -ne 0) { throw "Maven Wrapper 의존성 준비 실패" }
}
finally {
    Pop-Location
}
Write-Host "  [OK] Maven Wrapper / Apache Jena 의존성 준비 완료"

Write-Host "==> [2/2] Python (.venv)"
& $pythonBin -m venv $venvDir
if ($LASTEXITCODE -ne 0) { throw "가상환경 생성 실패" }
$venvPython = Join-Path $venvDir "Scripts/python.exe"
& $venvPython -m pip install -q -e "$projectRoot[quality,test]"
if ($LASTEXITCODE -ne 0) { throw "pip install 실패" }
Write-Host "  [OK] .venv 준비 완료"

Write-Host ""
Write-Host "Development environment is ready."
Write-Host "Java 실행:   cd java-lab; .\mvnw.cmd -q compile exec:java"
Write-Host "Java 테스트: cd java-lab; .\mvnw.cmd -q test"
Write-Host "Python 활성화: .\.venv\Scripts\Activate.ps1"
Write-Host "Optional semantic libraries (O5+): python -m pip install -e '.[semantic]'"
Write-Host "Optional serving/MCP libraries (O6+): python -m pip install -e '.[serving]'"
