# Fuseki로 SPARQL 직접 쳐 보기 (Windows, 선택)

**Fuseki**는 Apache Jena의 SPARQL 서버다.
DBeaver처럼 브라우저에서 쿼리를 치고 결과를 표로 본다.

- 학습 진도는 Java 코드로 진행한다
- Fuseki는 쿼리를 바꿔 보고 싶을 때 쓰는 **선택 도구**
- 각 SPARQL 스텝에 "Fuseki로 해 보기"가 함께 안내된다

준비물: Docker Desktop 실행 중

---

## 1. 올리기

저장소 루트에서:

```powershell
docker compose up -d
```

- 처음 한 번은 이미지를 만드느라 1~2분 걸린다
- 두 서버가 뜬다

| 주소 | 내용 |
| :--- | :--- |
| `localhost:3030` | 원본 데이터 |
| `localhost:3031` | RDFS 추론 결과 |

- 둘 다 같은 `.ttl` 파일들을 읽는다
  (`java-lab/src/main/resources/ontology/*.ttl`)
- `3031`은 `shopops_tbox.ttl` 규칙으로
  `subClassOf`·`domain`·`range` 추론까지 한 결과

---

## 2. 쿼리 치기

1. 브라우저에서 `http://localhost:3030` 열기
   (추론 결과는 `3031`)
2. 데이터셋 `shopops` → **query** 탭
3. 쿼리를 붙여 넣고 실행 (▶)

```sparql
PREFIX shop: <https://shopops.example/ns#>
SELECT ?x ?type
WHERE { ?x a ?type . }
ORDER BY ?x
```

같은 쿼리를 `3030`과 `3031`에서 각각 실행하면
추론으로 새로 생긴 타입을 비교할 수 있다.

---

## 3. `.ttl` 파일을 바꾼 뒤

서버는 시작할 때만 파일을 읽는다.

```powershell
docker compose restart
```

---

## 4. 내리기

```powershell
docker compose down
```

---

## 5. 문제가 생기면

**데이터가 안 보인다**

```powershell
docker compose logs fuseki
```

- `load: /data/...ttl` 줄에 파일이 다 있는지 확인
- `.ttl` 문법 오류면 여기에 에러가 나온다

**포트가 이미 쓰이는 중이라고 나온다**

- 3030·3031을 쓰는 다른 프로그램을 끈다

**주의**

- 데이터는 메모리에만 있다.
  화면에서 고친 내용은 재시작하면 사라진다
- 원본 `.ttl` 파일은 바뀌지 않는다 (읽기 전용 연결)
- 서버는 이 PC에서만 접속된다 (`127.0.0.1`)
