"""O0-2: Python Comprehension · sorted() · 집합 연산(-, &, |) 복습."""

from __future__ import annotations


def run() -> None:
    """JS/TS·Java와 비교하며 comprehension, sorted(), 집합 연산을 관찰한다."""
    print()
    print("O0-2 Python Comprehension · sorted() · 집합 연산 시작")

    facts: set[tuple[str, str, str]] = {
        ("주문-101", "포함한다", "노트북"),
        ("주문-101", "포함한다", "마우스"),
        ("주문-101", "결제서비스", "결제API"),
        ("주문-102", "포함한다", "키보드"),
        ("주문-102", "포함한다", "모니터"),
    }

    # 1. 일반 for + if 문 (if를 다음 줄에 들여쓴다)
    items_loop: list[str] = []
    for s, r, o in facts:
        if s == "주문-101" and r == "포함한다":
            items_loop.append(o)
    print(f"\n[1] 일반 for+if:   {sorted(items_loop)}")

    # 2. List Comprehension (JS: facts.filter(...).map(...))
    items_comp: list[str] = [
        o for s, r, o in facts if s == "주문-101" and r == "포함한다"
    ]
    print(f"[2] Comprehension: {sorted(items_comp)}")
    print(f"[2] 주문-102's 포함한다: {sorted([o for s, r, o in facts if s == "주문-102" and r == "포함한다"])}")

    # 3. sorted(): 원본은 그대로 두고, 정렬된 새 list를 반환한다
    tags: set[str] = {"결제", "VIP", "빠른배송"}
    sorted_tags = sorted(tags)
    print(
        f"\n[3] sorted(tags):  {sorted_tags} "
        f"(원본 type={type(tags).__name__}, 결과 type={type(sorted_tags).__name__})"
    )

    # 4. 집합 연산 (-, &, |) — 추론 전(before) vs 추론 후(after) diff 단골 문법
    before: set[str] = {"주문-101->결제API", "결제API->정산DB"}
    after: set[str] = {"주문-101->결제API", "결제API->정산DB", "주문-101->정산DB", "주문-101->알림팀"}

    added = after - before  # 차집합: 새로 추가된 사실만
    common = after & before  # 교집합: 양쪽 모두 있는 사실
    merged = before | {"결제API->알림팀"}  # 합집합: 두 집합 합치기

    print("\n[4] 집합 연산 (추론 전후 diff):")
    print(f"    차집합 (after - before): {sorted(added)}")
    print(f"    교집합 (after & before): {sorted(common)}")
    print(f"    합집합 (before | extra): {sorted(merged)}")

    print(f"\n[5] 주문-101 상품 조회: {find_objects(facts, '주문-101', '포함한다')}")
    print(f"\n[6] 새로 추가된 사실: {find_added_facts(before, after)}")

def find_objects(
    facts: set[tuple[str, str, str]], subjects: str, relations: str
) -> list[str]:
    """주어진 주어와 관계에 연결된 목적어들을 정렬된 list로 반환한다"""
    return sorted([o for s, r, o in facts if s == subjects and r == relations])


def find_added_facts(before: set[str], after: set[str]) -> list[str]:
    """추론 후(after)에 새로 추가된 사실만 정렬된 list로 반환한다"""
    return sorted(after - before)


if __name__ == "__main__":
    run()
