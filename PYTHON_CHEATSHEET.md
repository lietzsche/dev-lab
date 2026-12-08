# 온톨로지 실습용 Python 최소 문법 치트시트 (vs JS/TS · Java)

`learn/ax-ontology` 전 과정(`O0`~`O6`)에서 반복해서 쓰는 Python 문법 7가지만 모은 빠른 참고표다.

## 1. 컬렉션 4종

| 자료구조 | 빈 객체 생성 | 요소 추가 | 특징 | JS/TS · Java 비유 |
| :--- | :--- | :--- | :--- | :--- |
| `list` | `[]` | `items.append(x)` | 순서 O, 변경 O | JS `Array`, Java `ArrayList` |
| `tuple` | `("a", "b", "c")` | *(변경 불가)* | 순서 O, 변경 X | TS `[string, string, string]` |
| `set` | **`set()`** (`{}` 아님!) | **`s.add(x)`** | 중복 X, 순서 X | JS `new Set()`, Java `HashSet` |
| `dict` | **`{}`** | `d["k"] = v` | 키-값 매핑 | JS `{}`, Java `HashMap` |

- `{}`는 빈 `dict`다. 빈 `set`은 반드시 `set()`으로 만든다.
- `set(...)` 생성자는 iterable 1개만 받으므로 여러 값을 바로 적을 때는 `{"a", "b"}` 중괄호를 쓴다.

## 2. 튜플 언패킹

```python
for s, r, o in facts:
    print(s, r, o)
```

## 3. Comprehension vs 일반 `for` 문 & `sorted()`

```python
# 한 줄 변환 (JS .filter().map()과 유사)
names = [o for s, r, o in facts if s == "주문-101"]

# 정렬된 새 list 반환 (원본 불변)
sorted_names = sorted(o for s, r, o in facts if s == "주문-101")

# 일반 for 문에서는 if를 다음 줄에 들여쓴다
for s, r, o in facts:
    if s == "주문-101":
        print(o)
```

## 4. 집합 연산 (`set`) — 추론 전후 diff 단골 문법

```python
before = {"A", "B"}
after = {"A", "B", "C"}

added = after - before   # {'C'}  차집합 (새로 추가된 사실)
both = after & before    # {'A', 'B'} 교집합
total = after | {"D"}    # {'A', 'B', 'C', 'D'} 합집합
```

## 5. `json` 직렬화·역직렬화

```python
import json

data = {"order_id": "주문-101", "price": 1000}
text = json.dumps(data, ensure_ascii=False, indent=2)  # dict -> JSON str
parsed = json.loads(text)                              # JSON str -> dict
```

## 6. 함수 타입 힌트 & `dataclass`

```python
from dataclasses import dataclass

@dataclass(frozen=True)
class Order:
    order_id: str
    price: int

def find_targets(facts: set[tuple[str, str, str]], subject: str) -> list[str]:
    return sorted(o for s, r, o in facts if s == subject)
```

## 7. `with` 컨텍스트 매니저 (Java `try-with-resources`)

```python
with open("data.json", encoding="utf-8") as f:
    text = f.read()
```
