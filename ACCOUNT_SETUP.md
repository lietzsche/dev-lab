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
    "value": "<저장소 경로>/.claude-me"
  }
]
```

- `<저장소 경로>`는 이 폴더의 실제 경로로 바꾼다
- 경로 구분자는 `/`를 쓴다 (`\`는 `\\`로 두 번 써야 함)

### 1-4. 다시 로드하고 로그인

1. `Ctrl+Shift+P` → `Developer: Reload Window`
2. Claude Code 패널에서 새 대화를 연다
3. 로그인 화면이 나오면 **개인 계정**으로 로그인

### 1-5. 확인

- Claude Code 패널에서 `/status` → 개인 계정인지
- 저장소 폴더에 `.claude-me` 폴더가 생겼는지

둘 다 맞으면 설정 끝.

---

## 2. 평소 사용

- VS Code로 이 저장소 폴더를 열기만 하면 된다
- 자동으로 `개인 공부` 프로필 → 개인 계정
- 다른 폴더는 기본 프로필 → 회사 계정 그대로

---

## 3. 터미널에서 `claude`를 쓸 때

그냥 `claude`를 치면 회사 계정이다.
저장소에서 아래로 실행한다.

```powershell
powershell -ExecutionPolicy Bypass `
  -File scripts/claude-me.ps1
```

계정 확인:

```powershell
powershell -ExecutionPolicy Bypass `
  -File scripts/claude-me.ps1 auth status
```

---

## 4. 문제가 생기면

**회사 계정으로 붙는다**

- 왼쪽 아래 프로필이 `개인 공부`인지 확인
- 아니면 톱니바퀴 → 프로필 → `개인 공부`로 전환
- 1-3 설정이 `개인 공부` 프로필에 들어갔는지 확인

**`.claude-me` 폴더가 안 생긴다**

- 1-3의 경로 오타 확인
- `Developer: Reload Window` 후 **새 대화**를 열었는지 확인
  (이미 열려 있던 대화는 예전 계정 그대로다)

**주의**

- `.claude-me` 안에 로그인 정보가 있다
- git에는 안 올라가지만(.gitignore),
  폴더를 압축해 남에게 줄 때는 빼야 한다
