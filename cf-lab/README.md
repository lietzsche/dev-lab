# cf-lab

Cloudflare Agents SDK로 만드는 무료 비서(C1) 실습 폴더다. 로컬 실행에는 Cloudflare 로그인이 필요 없다.

```bash
npm ci
npm test         # 타입 검사 + 로컬 런타임 테스트 (무료)
npm run dev      # 로컬 개발 서버. Ctrl+C로 끈다
```

- `cloudflare.config.ts`: Worker 이름, Durable Object 클래스와 바인딩
- `src/index.ts`: Worker. 주소를 보고 Agent에게 넘긴다
- `src/agents/`: 단원에서 만드는 Agent
- `.cloudflare/`: 생성된 타입과 로컬 저장 데이터(커밋하지 않음)

`cf` CLI는 Node 22.19 이상이 필요해서, 전역 설치 없이 이 폴더에 `node` 패키지(22.24.0)를 고정했다. `npm run`으로 실행하면 이 Node가 쓰인다.
