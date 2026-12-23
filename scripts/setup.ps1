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
if ($env:JAVA_HOME -and (Test-Path (Join-Path $env:JAVA_HOME "bin/java.exe"))) {
    $javaExe = Join-Path $env:JAVA_HOME "bin/java.exe"
} else {
    $javaExe = (Get-Command java.exe -ErrorAction SilentlyContinue).Source
}
if (-not $javaExe) {
    throw "JDK 25 LTS가 필요합니다. (예: winget install EclipseAdoptium.Temurin.25.JDK)"
}
$javaVersion = cmd /c "`"$javaExe`" -version 2>&1" | Select-Object -First 1
$javaVersion | Write-Host
if ($javaVersion -notmatch 'version "?([0-9]+)') {
    throw "Java 버전을 확인할 수 없습니다."
}
if ([int]$Matches[1] -lt 25) {
    throw "JDK 25 LTS가 필요합니다. 현재: $($Matches[1])"
}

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
