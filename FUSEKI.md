# Fuseki로 SPARQL 직접 쳐 보기 (Windows, 선택)

**Fuseki**는 Apache Jena의 SPARQL 서버다.
DBeaver처럼 브라우저에서 쿼리를 치고 결과를 표로 본다.

- 학습 진도는 Java 코드로 진행한다
- Fuseki는 쿼리를 이것저것 바꿔 보고 싶을 때 쓰는 **선택 도구**
- 각 SPARQL 스텝에 "Fuseki로 해 보기"가 함께 안내된다

---

## 1. 처음 한 번만: 설치

JDK 17은 이미 있으니 압축만 풀면 된다.
저장소 밖(사용자 폴더 아래 `tools`)에 둔다.

```powershell
$v = "5.6.0"
$dir = "$HOME\tools"
New-Item -ItemType Directory -Force $dir
$url = "https://archive.apache.org/dist/jena/" +
  "binaries/apache-jena-fuseki-$v.zip"
Invoke-WebRequest $url -OutFile "$dir\fuseki.zip"
Expand-Archive "$dir\fuseki.zip" $dir
Remove-Item "$dir\fuseki.zip"
```

- 버전 `5.6.0`은 `java-lab`의 Jena 버전과 같다
- 설치 위치: `$HOME\tools\apache-jena-fuseki-5.6.0`

---

## 2. 실행

### 파일 하나 올려서 실행

저장소 폴더에서 실행한다.

```powershell
$fuseki = "$HOME\tools\apache-jena-fuseki-5.6.0"
$ttl = Resolve-Path `
  "java-lab\src\main\resources\ontology\shopops_abox.ttl"
java -jar "$fuseki\fuseki-server.jar" `
  --file=$ttl /shopops
```

- `$ttl`의 파일 이름만 스텝 안내에 맞게 바꾼다
- `/shopops`는 데이터셋 이름 (주소에 쓰임)

### 파일 여러 개 올릴 때

빈 데이터셋으로 띄우고 화면에서 올린다.

```powershell
java -jar "$fuseki\fuseki-server.jar" `
  --mem --update /shopops
```

브라우저 → 데이터셋 `shopops` → **add data** →
`.ttl` 파일들을 선택해 업로드

### 종료

실행한 터미널에서 `Ctrl+C`

---

## 3. 쿼리 치기

1. 브라우저에서 `http://localhost:3030` 열기
2. 데이터셋 `shopops` → **query** 탭
3. 쿼리를 붙여 넣고 실행 (▶)

```sparql
PREFIX shop: <https://shopops.example/ns#>
SELECT ?x ?type
WHERE { ?x a ?type . }
ORDER BY ?x
```

결과는 아래에 표로 나온다.

---

## 4. 주의

**Fuseki는 추론을 하지 않는다**

- 기본 실행은 파일에 적힌 사실만 보여 준다
- O2-2의 `createRDFSModel`처럼 추론된 타입은 안 나온다
- 원본 vs 추론 결과 비교는 Java 코드로 한다

**데이터는 메모리에만 있다**

- 서버를 끄면 업로드한 데이터는 사라진다
- 원본 `.ttl` 파일은 바뀌지 않는다

**포트 3030이 이미 쓰이는 중이라고 나오면**

- 다른 터미널에 Fuseki가 떠 있는지 확인 후 `Ctrl+C`
