"""Module entry point for ``python -m ontology_lab``."""

from ontology_lab.lessons import o0_1_json_to_graph


def main() -> None:
    """Run the current lesson module."""
    o0_1_json_to_graph.run()


if __name__ == "__main__":
    main()
