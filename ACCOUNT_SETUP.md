# 이 저장소에서만 개인 Claude 계정 쓰기 (Windows)

회사 노트북처럼 **전역 로그인이 다른 계정**인 PC에서,
이 저장소를 열 때만 개인 계정으로 Claude Code를 쓰는 방법이다.
처음 한 번만 설정하면, 이후에는 **폴더만 열면** 된다.

개인 계정 하나만 쓰는 PC에서는 이 문서가 필요 없다.

---

## 1. 처음 한 번만: VS Code 설정

### 1-1. 저장소 열기

VS Code에서 이 저장소 폴더를 연다.

### 1-2. 이 폴더 전용 프로필 만들기

1. 왼쪽 아래 톱니바퀴 → **프로필(Profiles)**
2. **새 프로필(New Profile)**
3. 이름: `개인 공부` (아무 이름이나 가능)
4. **복사 원본(Copy from)**: `Default`
   - 확장(Claude Code, Java 등)을 그대로 가져온다
5. **만들기(Create)**
6. 이 폴더가 열린 상태에서 새 프로필로 전환한다
   - 이때 이 폴더와 프로필이 연결된다

### 1-3. 프로필 설정에 계정 폴더 지정

1. `Ctrl+Shift+P`
2. `Preferences: Open User Settings (JSON)` 실행
   - 창 왼쪽 아래 프로필 이름이 `개인 공부`인지 확인
3. 아래를 추가하고 저장한다

```jsonc
"claudeCode.environmentVariables": [
  {
    "name": "CLAUDE_CONFIG_DIR",
    "value": "C:/Users/<내 이름>/.claude-me"
  }
]
```

- `<내 이름>`은 Windows 사용자 폴더 이름으로 바꾼다
  (탐색기 주소창에 `%USERPROFILE%` 입력 시 보이는 폴더)
- 경로 구분자는 `/`를 쓴다 (`\`는 `\\`로 두 번 써야 함)

**경로 주의 사항**

- **반드시 내 사용자 폴더 아래**에 둔다
  - `C:/.claude-me`(C 드라이브 맨 위)는 안 된다.
    같은 PC의 다른 사용자 계정도 읽을 수 있다
- **이 경로를 바꾸지 않는다**
  - 3번 터미널 스크립트도 같은 폴더를 쓴다.
    다르면 로그인 폴더가 둘이 되어 로그인을 두 번 해야 한다
- **저장소 안에 두지 않는다**
  - 로그인 정보가 들어 있는 폴더라
    실수로 커밋·압축·공유될 위험이 있다

### 1-4. 다시 로드하고 로그인

1. `Ctrl+Shift+P` → `Developer: Reload Window`
2. Claude Code 패널에서 새 대화를 연다
3. 로그인 화면이 나오면 **개인 계정**으로 로그인

### 1-5. 확인

- Claude Code 패널에서 `/status` → 개인 계정인지
- `C:/Users/<내 이름>/.claude-me` 폴더가 생겼는지

둘 다 맞으면 설정 끝.

---

## 2. 평소 사용

- VS Code로 이 저장소 폴더를 열기만 하면 된다
- 자동으로 `개인 공부` 프로필 → 개인 계정
- 다른 폴더는 기본 프로필 → 회사 계정 그대로

---

## 3. 터미널에서 `claude`를 쓸 때

그냥 `claude`를 치면 회사 계정이다.
아래 스크립트로 실행한다. 저장소 폴더에서 실행한다.

### PowerShell

VS Code와 같은 폴더(`C:/Users/<내 이름>/.claude-me`)를
쓰므로 VS Code에서 로그인했다면 따로 로그인할 필요 없다.

```powershell
powershell -ExecutionPolicy Bypass `
  -File scripts/claude-me.ps1
```

계정 확인:

```powershell
powershell -ExecutionPolicy Bypass `
  -File scripts/claude-me.ps1 auth status
```

### WSL

WSL은 리눅스 쪽 홈(`~/.claude-me`)을 쓴다.
Windows와 로그인이 따로라 **처음 한 번 `/login`** 이 필요하다.
WSL 안에 `claude`가 설치돼 있어야 한다.

```bash
cd <WSL에서 본 저장소 경로>
./scripts/claude-me.sh
```

- Windows의 C 드라이브는 WSL에서 `/mnt` 아래
  `c` 폴더로 보인다

계정 확인:

```bash
./scripts/claude-me.sh auth status
```

---

## 4. 문제가 생기면

**회사 계정으로 붙는다**

- 왼쪽 아래 프로필이 `개인 공부`인지 확인
- 아니면 톱니바퀴 → 프로필 → `개인 공부`로 전환
- 1-3 설정이 `개인 공부` 프로필에 들어갔는지 확인

**`.claude-me` 폴더가 안 생긴다**

- 1-3의 경로 오타 확인 (`<내 이름>`을 바꿨는지)
- `Developer: Reload Window` 후 **새 대화**를 열었는지 확인
  (이미 열려 있던 대화는 예전 계정 그대로다)

**VS Code와 PowerShell 터미널 계정이 다르다**

- 1-3 경로가 `C:/Users/<내 이름>/.claude-me`인지 확인
  (스크립트는 항상 이 경로를 쓴다)

**주의**

- `.claude-me` 안에 개인 계정 로그인 정보가 있다
- 회사 PC를 반납·초기화하기 전에 이 폴더를 지운다
  (WSL은 `~/.claude-me`도 지운다)
