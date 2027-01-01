# AX Agent Tools Lab 통합 검사 (Windows PowerShell). check.sh와 같은 규칙을 검사한다.
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $PSScriptRoot
Set-Location $root
$expected = 26

function Fail($msg) { Write-Error $msg; exit 1 }

Write-Host '==> required files'
$required = @('README.md','CURRICULUM.md','PROGRESS.md','AGENTS.md','CLAUDE.md',
  'STUDY_ROADMAP.md','TOOLS_CHEATSHEET.md','.env.example',
  'scripts/setup.sh','scripts/check.sh','scripts/check.ps1')
foreach ($f in $required) {
  if (-not (Test-Path $f) -or (Get-Item $f).Length -eq 0) { Fail "없음: $f" }
  Write-Host "  [OK] $f"
}

Write-Host '==> curriculum/progress IDs'
$cur = Get-Content CURRICULUM.md -Encoding UTF8
$pro = Get-Content PROGRESS.md -Encoding UTF8
$heading = $cur | Select-String '^### \[(X\d-\d+)\]' | ForEach-Object { $_.Matches[0].Groups[1].Value } | Sort-Object -Unique
$table = $cur | Select-String '^\| \*\*(X\d-\d+)\*\* \|' | ForEach-Object { $_.Matches[0].Groups[1].Value } | Sort-Object -Unique
$prog = $pro | Select-String '^\| \*\*(X\d-\d+)\*\* \|' | ForEach-Object { $_.Matches[0].Groups[1].Value } | Sort-Object -Unique
if ($heading.Count -ne $expected) { Fail "커리큘럼 소단원은 $expected 개여야 합니다." }
if ((Compare-Object $heading $table) -or (Compare-Object $heading $prog)) { Fail 'CURRICULUM과 PROGRESS의 단원 ID가 다릅니다.' }
$valid = ($pro | Select-String '^\| \*\*X\d-\d+\*\* \|.*\| (대기|진행 중|완료|건너뜀) \|.*\|$').Count
$inProgress = ($pro | Select-String '^\| \*\*X\d-\d+\*\* \|.*\| 진행 중 \|').Count
$skipped = $pro | Select-String '^\| \*\*X\d-\d+\*\* \|.*\| 건너뜀 \|' | Where-Object { $_.Line -notmatch '\*\*X5-3\*\*' }
if ($valid -ne $expected -or $inProgress -gt 1) { Fail '진도 상태가 유효하지 않거나 진행 중인 단원이 둘 이상입니다.' }
if ($skipped) { Fail '선택 단원(X5-3)만 건너뜀으로 둘 수 있습니다.' }
Write-Host "  [OK] $expected IDs and valid progress states"

Write-Host '==> roadmap registration'
if (-not (Select-String -Path STUDY_ROADMAP.md -Pattern 'learn/ax-agent-tools' -Quiet)) { Fail 'STUDY_ROADMAP.md에 과목이 없습니다.' }

Write-Host '==> secrets and machine paths'
git ls-files --error-unmatch .env 2>$null | Out-Null
if ($LASTEXITCODE -eq 0) { Fail '.env가 Git에 추적되고 있습니다.' }
$secret = '(sk-[A-Za-z0-9_-]{20,}|AKIA[0-9A-Z]{16}|gh[pousr]_[A-Za-z0-9]{30,}|github_pat_[A-Za-z0-9_]{30,}|xox[abpr]-[A-Za-z0-9-]{10,}|AIza[0-9A-Za-z_-]{35})'
git grep --untracked -n -I -E $secret -- ':!scripts/check.sh' ':!scripts/check.ps1'
if ($LASTEXITCODE -eq 0) { Fail 'API 키로 보이는 문자열이 있습니다. .env로 옮기세요.' }
$paths = '(/mnt/[a-z]/|/home/[^/]+/|/Users/[^/]+/|(^|[[:space:]])[A-Za-z]:[/\\])'
git grep --untracked -n -I -E $paths -- ':!scripts/check.sh' ':!scripts/check.ps1'
if ($LASTEXITCODE -eq 0) { Fail '특정 머신의 절대 경로가 포함돼 있습니다.' }
Write-Host '  [OK] no key-like strings, no machine paths'

foreach ($d in @('playground','ts-lab','capstone')) {
  if (Test-Path "$d/package.json") {
    Write-Host "==> $d tests (npm)"
    if (-not (Test-Path "$d/node_modules")) { Fail "$d/node_modules가 없습니다. npm ci 후 다시 실행하세요." }
    Push-Location $d; npm test --silent; $code = $LASTEXITCODE; Pop-Location
    if ($code -ne 0) { Fail "$d 테스트 실패" }
  }
}
if (Test-Path 'py-lab') {
  Write-Host '==> py-lab tests (pytest)'
  $py = 'py-lab/.venv/Scripts/python.exe'
  if (-not (Test-Path $py)) { Fail 'py-lab/.venv가 없습니다.' }
  Push-Location py-lab; & ".venv/Scripts/python.exe" -m pytest -q; $code = $LASTEXITCODE; Pop-Location
  if ($code -ne 0) { Fail 'py-lab 테스트 실패' }
}

git diff --check
if ($LASTEXITCODE -ne 0) { Fail 'git diff --check 실패' }
Write-Host '[SUCCESS] AX Agent Tools Lab checks passed'
