"""O0-1: Python 컬렉션 4종(list·tuple·set·dict)과 튜플 언패킹 복습."""

from __future__ import annotations


def run() -> None:
    """JS/TS·Java와 비교하며 Python 컬렉션 4종과 튜플 언패킹을 관찰한다."""
    print()
    print("O0-1 Python 컬렉션 4종과 튜플 언패킹 시작")

    # 1. list: 순서 O, 변경 O (JS Array / Java ArrayList)
    items: list[str] = ["노트북", "마우스"]
    items.append("키보드")
    print(f"\n[1] list:  {items} (type={type(items).__name__})")

    # 2. tuple: 순서 O, 변경 X (TS 고정 튜플)
    one_fact: tuple[str, str, str] = ("김민수", "주문했다", "주문-101")
    print(f"[2] tuple: {one_fact} (type={type(one_fact).__name__})")

    # 3. set: 중복 X, 순서 X (JS Set / Java HashSet) -> 빈 set은 반드시 set()!
    tags: set[str] = set()
    tags.add("결제")
    tags.add("VIP")
    tags.add("결제")  # 중복은 자동으로 무시됨
    tags.add("빠른배송")
    print(f"[3] set:   {sorted(tags)} (len={len(tags)}, type={type(tags).__name__})")

    # 4. dict: 키-값 맵 (JS {} / Java HashMap) -> 빈 dict는 {}!
    order: dict[str, object] = {}
    order["order_id"] = "주문-101"
    order["price"] = 1200000
    order["status"] = "결제완료"
    print(f"[4] dict:  {order} (type={type(order).__name__})")
    print(f"    없는 키 get(): {order.get('coupon')}")
    print(f"    상태 키 get(): {order.get('status')}")

    # 5. 튜플 언패킹 (JS: for (const [s, r, o] of facts))
    facts: set[tuple[str, str, str]] = {
        one_fact,
        ("주문-101", "포함한다", "노트북"),
    }
    facts.add(("주문-101", "결제 서비스", "결제API"))
    print("\n[5] 튜플 언패킹:")
    for subject, relation, obj in sorted(facts):
        print(f"    주어={subject}, 관계={relation}, 목적어={obj}")

    print(f"\n[6] 사용된 관계 목록: {sorted(collect_relations(facts))}")


def collect_relations(facts: set[tuple[str, str, str]]) -> set[str]:
    """사실 집합에서 관계(relation) 이름만 중복 없이 모아 반환한다."""
    result: set[str] = set()
    for _, relation, _ in facts:
        result.add(relation)
    return result


if __name__ == "__main__":
    run()
