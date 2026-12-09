"""Unit tests for O0-1: Python collections and tuple unpacking."""

from __future__ import annotations

import io
import unittest
from contextlib import redirect_stdout

from ontology_lab.lessons import o0_1_python_collections


class O01PythonCollectionsTest(unittest.TestCase):
    def test_collect_relations_extracts_unique_middle_elements(self) -> None:
        facts = {
            ("김민수", "주문했다", "주문-101"),
            ("주문-101", "포함한다", "노트북"),
            ("주문-101", "포함한다", "마우스"),
            ("주문-101", "결제 서비스", "결제API"),
        }

        relations = o0_1_python_collections.collect_relations(facts)

        self.assertIsInstance(relations, set)
        self.assertEqual({"주문했다", "포함한다", "결제 서비스"}, relations)

    def test_collect_relations_handles_empty_set(self) -> None:
        self.assertEqual(set(), o0_1_python_collections.collect_relations(set()))

    def test_run_prints_collections_and_unpacked_relations(self) -> None:
        buffer = io.StringIO()
        with redirect_stdout(buffer):
            o0_1_python_collections.run()

        output = buffer.getvalue()
        self.assertIn("[3] set:   ['VIP', '결제', '빠른배송'] (len=3, type=set)", output)
        self.assertIn("없는 키 get(): None", output)
        self.assertIn("상태 키 get(): 결제완료", output)
        self.assertIn("[6] 사용된 관계 목록: ['결제 서비스', '주문했다', '포함한다']", output)


if __name__ == "__main__":
    unittest.main()
