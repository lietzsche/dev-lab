# 실행 가능한 스타터 예제

모든 예제는 추가 패키지 설치 없이 Python 3.12+ 표준 라이브러리만으로 실행할 수 있다.

| 파일 | 연결 단원 | 직접 관찰하는 핵심 개념 |
| :--- | :--- | :--- |
| `o1_1_rdb_vs_triple.py` | `O0-1` · `O5-1` 프리뷰 | SQLite 테이블 vs SPO Triple 그래프, 다중 홉 영향도, predicate 오타 실패 |
| `o2_3_owa_vs_cwa.py` | `O2-2` · `O2-3` 프리뷰 | CWA 검증 vs OWA 해석, `rdfs:domain` 추론 함정과 `DisjointWith` 충돌 |
| `o5_1_mini_ontobricks_pipeline.py` | `O5-3` 프리뷰 | OntoBricks 4단계(Design → Map → Reason/Validate → Serve) 미니 Context Factory |

실행 예시:

```bash
python3 examples/o1_1_rdb_vs_triple.py
python3 examples/o2_3_owa_vs_cwa.py
python3 examples/o5_1_mini_ontobricks_pipeline.py
```
