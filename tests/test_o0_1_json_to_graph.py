"""Public behavior tests for O0-1 JSON/DB vs Triple lesson."""

from __future__ import annotations

import io
import unittest
from contextlib import redirect_stdout

from ontology_lab.lessons.o0_1_json_to_graph import find_targets, run


class O01JsonToGraphTest(unittest.TestCase):
    def test_find_targets_returns_matching_objects_without_mutating_facts(self) -> None:
        facts = {
            ("김민수", "주문했다", "주문-101"),
            ("주문-101", "포함한다", "노트북"),
            ("결제서비스", "담당한다", "결제팀"),
        }
        before = set(facts)

        self.assertEqual(["노트북"], find_targets(facts, "주문-101", "포함한다"))
        self.assertEqual(["결제팀"], find_targets(facts, "결제서비스", "담당한다"))
        self.assertEqual(before, facts)

    def test_find_targets_silently_returns_empty_list_on_typo_relation(self) -> None:
        facts = {("결제서비스", "담당한다", "결제팀")}
        self.assertEqual([], find_targets(facts, "결제서비스", "담당함"))

    def test_run_prints_json_triples_two_hop_team_and_typo_result(self) -> None:
        buffer = io.StringIO()
        with redirect_stdout(buffer):
            run()

        output = buffer.getvalue()
        self.assertIn("3요소 문장(Triple) 형태 (총 4개):", output)
        self.assertIn("주문-101에 포함된 상품: ['노트북']", output)
        self.assertIn("주문-101 관련 담당팀: ['결제팀']", output)
        self.assertIn("관계 이름 오타('담당함') 결과: []", output)


if __name__ == "__main__":
    unittest.main()
