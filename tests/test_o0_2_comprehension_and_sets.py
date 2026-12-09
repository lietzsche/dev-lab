"""Unit tests for O0-2: comprehension, sorted(), and set operations."""

from __future__ import annotations

import io
import unittest
from contextlib import redirect_stdout

from ontology_lab.lessons import o0_2_comprehension_and_sets


class O02ComprehensionAndSetsTest(unittest.TestCase):
    def test_find_objects_filters_and_returns_sorted_list(self) -> None:
        facts = {
            ("주문-101", "포함한다", "노트북"),
            ("주문-101", "포함한다", "마우스"),
            ("주문-101", "결제서비스", "결제API"),
            ("주문-102", "포함한다", "키보드"),
        }

        result = o0_2_comprehension_and_sets.find_objects(
            facts, "주문-101", "포함한다"
        )

        self.assertIsInstance(result, list)
        self.assertEqual(["노트북", "마우스"], result)
        self.assertEqual(
            [],
            o0_2_comprehension_and_sets.find_objects(facts, "주문-999", "포함한다"),
        )

    def test_find_added_facts_returns_sorted_difference(self) -> None:
        before = {"주문-101->결제API", "결제API->정산DB"}
        after = {
            "주문-101->결제API",
            "결제API->정산DB",
            "주문-101->정산DB",
            "주문-101->알림팀",
        }

        added = o0_2_comprehension_and_sets.find_added_facts(before, after)

        self.assertIsInstance(added, list)
        self.assertEqual(["주문-101->알림팀", "주문-101->정산DB"], added)
        self.assertEqual(
            [], o0_2_comprehension_and_sets.find_added_facts(before, before)
        )

    def test_run_prints_comprehension_sorted_and_set_diff(self) -> None:
        buffer = io.StringIO()
        with redirect_stdout(buffer):
            o0_2_comprehension_and_sets.run()

        output = buffer.getvalue()
        self.assertIn("[2] 주문-102's 포함한다: ['모니터', '키보드']", output)
        self.assertIn("(원본 type=set, 결과 type=list)", output)
        self.assertIn("[5] 주문-101 상품 조회: ['노트북', '마우스']", output)
        self.assertIn(
            "[6] 새로 추가된 사실: ['주문-101->알림팀', '주문-101->정산DB']",
            output,
        )


if __name__ == "__main__":
    unittest.main()
