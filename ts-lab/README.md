# ts-lab

Vercel AI SDK(F0~F2)와 Flue(F5·F6) 실습 폴더다. `data/papers.json`의 논문은 실습용으로 지어낸 것이다.

```bash
npm ci
npm test                                          # 모델을 부르지 않음
npm run -s lesson -- src/lessons/<파일>.ts        # 관찰용 스크립트 (유료 호출은 단원 안내 참고)

# Flue 에이전트 (F5). 유료 호출 여러 번
npm run -s agent -- src/agents/doc-reviewer.ts -m "검수해 줘"
npm run -s lesson -- src/lessons/f53-trace.ts     # 마지막 실행 기록 보기(무료)
```

- `src/gateway.ts`: Cloudflare AI Gateway를 거치는 DeepSeek 모델(AI SDK용)
- `src/flue-gateway.ts`: 같은 게이트웨이를 Flue에 연결
- `src/papers.ts`: PaperDesk fixture 읽기
- `src/agents/doc-reviewer.ts`, `src/tools/repo-files.ts`: 읽기 전용 Flue 검수 에이전트(`playground/` 대상)
- `src/lessons/`: 단원별 관찰용 스크립트. 단원 `Fa-b`는 `fab-<주제>.ts`

Flue는 Node 22.19 이상이 필요해서, 전역 설치 없이 이 폴더에 `node` 패키지(22.24.0)를 고정했다. `npm run`으로 실행하면 이 Node가 쓰인다.
