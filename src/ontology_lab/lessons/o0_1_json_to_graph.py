"""O0-1: 내가 아는 JSON·DB 테이블과 온톨로지(3요소 문장)의 첫 만남."""

from __future__ import annotations

import json


def run() -> None:
    """JSON 객체와 3요소 문장(Triple) 목록을 나란히 출력해 비교한다."""
    print()
    print("O0-1 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 시작")

    # 1. 우리가 평소에 자주 쓰는 주문 JSON (중첩된 딕셔너리)
    order_json = {
        "order_id": "주문-101",
        "customer": "김민수",
        "product": "노트북",
        "payment_service": "결제서비스",
    }
    ORDERED = "주문했다"
    CONTAINS = "포함한다"
    HANDLED_BY = "처리한다"
    OWNED_BY = "담당한다"
    print("\n[1] 익숙한 JSON 형태:")
    print(json.dumps(order_json, ensure_ascii=False, indent=2))

    # 2. 같은 내용을 (주어, 관계, 목적어) 3칸짜리 문장으로 풀어서 저장
    facts: set[tuple[str, str, str]] = {
        ("김민수", ORDERED, "주문-101"),
        ("주문-101", CONTAINS, "노트북"),
        ("주문-101", HANDLED_BY, "결제서비스"),
        ("결제서비스", OWNED_BY, "결제팀"),
    }
    print(f"\n[2] 3요소 문장(Triple) 형태 (총 {len(facts)}개):")
    for subject, relation, obj in sorted(facts):
        print(f"  ({subject}) --[{relation}]--> ({obj})")

    # 3. 간단한 조회: "주문-101"이 "포함한다" 관계로 가리키는 대상 찾기
    products = sorted(
        obj
        for subject, relation, obj in facts
        if subject == "주문-101" and relation == CONTAINS
    )
    print(f"\n[3] 주문-101에 포함된 상품: {products}")
    services = find_targets(facts, "주문-101", HANDLED_BY)
    teams = sorted(o for s, r, o in facts if s in services and r == OWNED_BY)
    print(f"\n[4] 주문-101 관련 담당팀: {teams}")
    typo_teams = find_targets(facts, "결제서비스", "담당함")
    print(f"\n[5] 관계 이름 오타('담당함') 결과: {typo_teams}")

def find_targets(facts, subject, relation):
    return [o for s, r, o in facts if s == subject and r == relation]


if __name__ == "__main__":
    run()
