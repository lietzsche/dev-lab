# 이 저장소에서만 개인 계정으로 Claude Code를 실행한다.
# 로그인 정보는 사용자 폴더의 .claude-me 에 저장된다
# (VS Code 프로필 설정과 같은 폴더: ACCOUNT_SETUP.md 참고).
#
# 사용법 (저장소 어디서든):
#   powershell -ExecutionPolicy Bypass -File scripts/claude-me.ps1
#   powershell -ExecutionPolicy Bypass -File scripts/claude-me.ps1 auth status
#   powershell -ExecutionPolicy Bypass -File scripts/claude-me.ps1 -Code
#     (-Code: VS Code를 이 저장소로 연다. VS Code를 완전히 끈 상태에서 실행)
param(
    [switch]$Code,
    [Parameter(ValueFromRemainingArguments = $true)]
    [string[]]$ClaudeArgs
)
$ErrorActionPreference = "Stop"

$repoRoot = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
$env:CLAUDE_CONFIG_DIR = Join-Path $HOME ".claude-me"

Push-Location $repoRoot
try {
    if ($Code) {
        code $repoRoot
    } elseif ($ClaudeArgs) {
        claude @ClaudeArgs
    } else {
        claude
    }
} finally {
    Pop-Location
}
