# ts-lab

코드로 모델을 부르는 PaperDesk 실습 폴더(X2~). `data/papers.json`의 논문은 실습용으로 지어낸 것이다.

```bash
npm ci
npm test                                       # 모델을 부르지 않음
npm run -s lesson -- src/lessons/x21-fetch.ts  # 유료 호출 1번

# Flue 에이전트(X3-1). 유료 호출 여러 번
npm run -s agent -- src/agents/doc-reviewer.ts -m "검수해 줘"
npm run -s lesson -- src/lessons/x31-trace.ts  # 마지막 실행 기록 보기(무료)
```

Flue는 Node 22.19 이상이 필요해서, 전역 설치 없이 이 폴더에 `node` 패키지(22.24.0)를 고정했다. `npm run`으로 실행하면 이 Node가 쓰인다.
