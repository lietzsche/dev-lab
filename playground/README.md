# PaperDesk

논문·글 후보를 정리하는 작은 CLI. 데이터는 `data/papers.json`에서 읽는다.

```bash
npm ci
npm run -s paperdesk -- list
npm run -s paperdesk -- list --since 2026-12-01
npm run -s paperdesk -- list --source arxiv
npm run -s paperdesk -- list --tag agent --source arxiv
npm run -s paperdesk -- search agent
npm run -s paperdesk -- tags
npm test
```

- `list`: 최신순으로 보여 준다. `--since`는 그 날짜를 포함해 이후 항목만 보여 준다. `--source`는 출처가, `--tag`는 태그가 정확히 일치하는 항목만 보여 준다(대소문자 무시, 빈 값은 오류). 옵션들은 함께 쓸 수 있다.
- `search`: 제목과 초록에서 대소문자 구분 없이 찾는다.
- `tags`: 태그별 개수를 많은 순으로 보여 준다.
