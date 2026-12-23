Set-StrictMode -Version Latest
$ErrorActionPreference = "Stop"

$projectRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
Push-Location $projectRoot

try {
    $requiredFiles = @(
        "README.md",
        "CURRICULUM.md",
        "PROGRESS.md",
        "AGENTS.md",
        "PYTHON_CHEATSHEET.md",
        "STUDY_ROADMAP.md",
        "pyproject.toml",
        "scripts/setup.sh",
        "scripts/setup.ps1",
        "scripts/check.sh",
        "scripts/check.ps1",
        "java-lab/pom.xml",
        "java-lab/mvnw",
        "java-lab/mvnw.cmd",
        "java-lab/.mvn/wrapper/maven-wrapper.properties",
        "src/ontology_lab/__main__.py",
        "examples/o1_1_rdb_vs_triple.py",
        "examples/o2_3_owa_vs_cwa.py",
        "examples/o5_1_mini_ontobricks_pipeline.py",
        "tests/test_examples.py"
    )

    Write-Host "==> required files"
    foreach ($file in $requiredFiles) {
        if (-not (Test-Path $file) -or (Get-Item $file).Length -eq 0) {
            throw "필수 파일이 없거나 비어 있습니다: $file"
        }
        Write-Host "  [OK] $file"
    }

    Write-Host "==> curriculum/progress IDs"
    $curriculumLines = Get-Content -Encoding UTF8 "CURRICULUM.md"
    $progressLines = Get-Content -Encoding UTF8 "PROGRESS.md"

    $headingIds = @(
        $curriculumLines |
            ForEach-Object { if ($_ -match '^### \[(O[0-9]-[0-9]+)\]') { $Matches[1] } } |
            Sort-Object -Unique
    )
    $tableIds = @(
        $curriculumLines |
            ForEach-Object { if ($_ -match '^\| \*\*(O[0-9]-[0-9]+)\*\* \|') { $Matches[1] } } |
            Sort-Object -Unique
    )
    $progressIds = @(
        $progressLines |
            ForEach-Object { if ($_ -match '^\| \*\*(O[0-9]-[0-9]+)\*\* \|') { $Matches[1] } } |
            Sort-Object -Unique
    )

    if ($headingIds.Count -ne 35) {
        throw "커리큘럼 소단원은 35개여야 합니다. 현재: $($headingIds.Count)"
    }
    if (($headingIds -join ",") -ne ($tableIds -join ",") -or ($headingIds -join ",") -ne ($progressIds -join ",")) {
        throw "CURRICULUM.md와 PROGRESS.md의 단원 ID가 일치하지 않습니다."
    }

    $validStateCount = @(
        $progressLines |
            Where-Object { $_ -match '^\| \*\*O[0-9]-[0-9]+\*\* \|.*\| (\uB300\uAE30|\uC9C4\uD589 \uC911|\uC644\uB8CC) \|.*\|$' }
    ).Count
    $inProgressCount = @(
        $progressLines | Where-Object { $_ -match '\| \uC9C4\uD589 \uC911 \|' }
    ).Count
    if ($validStateCount -ne 35 -or $inProgressCount -gt 1) {
        throw "진도 상태가 유효하지 않거나 진행 중인 단원이 둘 이상입니다."
    }
    Write-Host "  [OK] 35 IDs and valid progress states"

    Write-Host "==> roadmap checkpoints"
    foreach ($doc in @("README.md", "CURRICULUM.md", "PROGRESS.md")) {
        $text = Get-Content -Raw -Encoding UTF8 $doc
        if ($text -notmatch 'O0~O1' -or $text -notmatch 'O2~O3' -or $text -notmatch 'O4~O5') {
            throw "체크포인트 표기가 누락되었습니다: $doc"
        }
    }
    if ((Get-Content -Raw -Encoding UTF8 "STUDY_ROADMAP.md") -notmatch 'learn/ax-ontology') {
        throw "STUDY_ROADMAP.md에 learn/ax-ontology가 등록되지 않았습니다."
    }
    Write-Host "  [OK] checkpoints and roadmap registration are consistent"

    Write-Host "==> machine-specific path check"
    $forbidden = '(/mnt/[a-z]/|/home/[^/]+/|(^|\s)[A-Za-z]:[/\\])'
    # git이 추적하거나 추적할 수 있는 파일만 검사한다 (.gitignore 대상인
    # .venv, target, .claude-me, 편집기 확장이 만든 파일 등은 제외).
    $filesToScan = @(
        git ls-files --cached --others --exclude-standard |
            Where-Object {
                (Test-Path -LiteralPath $_ -PathType Leaf) -and
                ((Split-Path $_ -Leaf) -notin @("check.sh", "check.ps1"))
            }
    )
    $hits = @()
    foreach ($f in $filesToScan) {
        $matchesFound = Select-String -LiteralPath $f -Pattern $forbidden -Encoding UTF8
        if ($matchesFound) {
            $hits += $matchesFound
        }
    }
    if ($hits.Count -gt 0) {
        $hits | ForEach-Object { Write-Host "$($_.Path):$($_.LineNumber): $($_.Line)" }
        throw "특정 머신의 절대 경로가 포함돼 있습니다."
    }
    Write-Host "  [OK] no machine-specific paths"

    Write-Host "==> python examples and unittest"
    $venvPython = Join-Path $projectRoot ".venv/Scripts/python.exe"
    $pythonBin = if (Test-Path $venvPython) { $venvPython } else { "python" }

    $prevPythonPath = $env:PYTHONPATH
    $env:PYTHONPATH = "src;."
    try {
        & $pythonBin -m ontology_lab | Out-Null
        if ($LASTEXITCODE -ne 0) { throw "ontology_lab 실행 실패" }
        & $pythonBin examples/o1_1_rdb_vs_triple.py | Out-Null
        if ($LASTEXITCODE -ne 0) { throw "o1_1_rdb_vs_triple.py 실행 실패" }
        & $pythonBin examples/o2_3_owa_vs_cwa.py | Out-Null
        if ($LASTEXITCODE -ne 0) { throw "o2_3_owa_vs_cwa.py 실행 실패" }
        & $pythonBin examples/o5_1_mini_ontobricks_pipeline.py | Out-Null
        if ($LASTEXITCODE -ne 0) { throw "o5_1_mini_ontobricks_pipeline.py 실행 실패" }
        & $pythonBin -m unittest discover -s tests -v
        if ($LASTEXITCODE -ne 0) { throw "unittest 실패" }
    }
    finally {
        $env:PYTHONPATH = $prevPythonPath
    }

    $venvRuff = Join-Path $projectRoot ".venv/Scripts/ruff.exe"
    if (Test-Path $venvRuff) {
        Write-Host "==> ruff"
        & $venvRuff format --check src examples tests
        if ($LASTEXITCODE -ne 0) { throw "ruff format 검사 실패" }
        & $venvRuff check src examples tests
        if ($LASTEXITCODE -ne 0) { throw "ruff check 실패" }
    }
    # PowerShell 5.1에서 네이티브 명령의 stderr 리디렉션은 Stop 모드에서 예외가 되므로,
    # mypy 설치 여부는 실행 파일 존재로 판단한다.
    if (Test-Path (Join-Path $projectRoot ".venv/Scripts/mypy.exe")) {
        Write-Host "==> mypy"
        & $venvPython -m mypy
        if ($LASTEXITCODE -ne 0) { throw "mypy 실패" }
    }

    Write-Host "==> java-lab maven test (Maven Wrapper)"
    if ($env:JAVA_HOME -and (Test-Path (Join-Path $env:JAVA_HOME "bin/java.exe"))) {
        $javaExe = Join-Path $env:JAVA_HOME "bin/java.exe"
    } else {
        $javaExe = (Get-Command java.exe -ErrorAction SilentlyContinue).Source
    }
    if (-not $javaExe) {
        throw "JDK 25 LTS가 필요합니다."
    }
    $javaVersion = cmd /c "`"$javaExe`" -version 2>&1" | Select-Object -First 1
    if ($javaVersion -notmatch 'version "?([0-9]+)') {
        throw "Java 버전을 확인할 수 없습니다."
    }
    if ([int]$Matches[1] -lt 25) {
        throw "JDK 25 LTS가 필요합니다. 현재: $($Matches[1])"
    }
    Push-Location "java-lab"
    try {
        & .\mvnw.cmd -q -B test
        if ($LASTEXITCODE -ne 0) { throw "java-lab maven test 실패" }
    }
    finally {
        Pop-Location
    }
    Write-Host "  [OK] java-lab tests passed"

    git diff --check
    if ($LASTEXITCODE -ne 0) { throw "git diff --check 실패" }

    Write-Host "[SUCCESS] AX Ontology & OntoBricks Lab checks passed"
}
finally {
    Pop-Location
}
