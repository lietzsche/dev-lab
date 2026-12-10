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
        "scripts/check.sh",
        "scripts/check.ps1",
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
            ForEach-Object { if ($_ -match '^### \[(O[0-9]-[0-9])\]') { $Matches[1] } } |
            Sort-Object -Unique
    )
    $tableIds = @(
        $curriculumLines |
            ForEach-Object { if ($_ -match '^\| \*\*(O[0-9]-[0-9])\*\* \|') { $Matches[1] } } |
            Sort-Object -Unique
    )
    $progressIds = @(
        $progressLines |
            ForEach-Object { if ($_ -match '^\| \*\*(O[0-9]-[0-9])\*\* \|') { $Matches[1] } } |
            Sort-Object -Unique
    )

    if ($headingIds.Count -ne 25) {
        throw "커리큘럼 소단원은 25개여야 합니다. 현재: $($headingIds.Count)"
    }
    if (($headingIds -join ",") -ne ($tableIds -join ",") -or ($headingIds -join ",") -ne ($progressIds -join ",")) {
        throw "CURRICULUM.md와 PROGRESS.md의 단원 ID가 일치하지 않습니다."
    }

    $validStateCount = @(
        $progressLines |
            Where-Object { $_ -match '^\| \*\*O[0-9]-[0-9]\*\* \|.*\| (\uB300\uAE30|\uC9C4\uD589 \uC911|\uC644\uB8CC) \|.*\|$' }
    ).Count
    $inProgressCount = @(
        $progressLines | Where-Object { $_ -match '\| \uC9C4\uD589 \uC911 \|' }
    ).Count
    if ($validStateCount -ne 25 -or $inProgressCount -gt 1) {
        throw "진도 상태가 유효하지 않거나 진행 중인 단원이 둘 이상입니다."
    }
    Write-Host "  [OK] 25 IDs and valid progress states"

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
    $filesToScan = Get-ChildItem -Recurse -File | Where-Object {
        $_.FullName -notmatch '([\\/]\.git[\\/]|[\\/]\.venv[\\/]|[\\/]__pycache__[\\/]|[\\/]target[\\/])' -and
        $_.Name -notin @("check.sh", "check.ps1")
    }
    $hits = @()
    foreach ($f in $filesToScan) {
        $matchesFound = Select-String -Path $f.FullName -Pattern $forbidden -Encoding UTF8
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

    if ((Test-Path "java-lab/pom.xml") -and (Get-Command mvn -ErrorAction SilentlyContinue)) {
        Write-Host "==> java-lab maven test"
        & mvn -f java-lab/pom.xml -q test
        if ($LASTEXITCODE -ne 0) { throw "java-lab maven test 실패" }
        Write-Host "  [OK] java-lab tests passed"
    }

    git diff --check
    if ($LASTEXITCODE -ne 0) { throw "git diff --check 실패" }

    Write-Host "[SUCCESS] AX Ontology & OntoBricks Lab checks passed"
}
finally {
    Pop-Location
}
