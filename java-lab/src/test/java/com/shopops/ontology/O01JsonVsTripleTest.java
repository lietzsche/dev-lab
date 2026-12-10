package com.shopops.ontology;

import com.shopops.ontology.lessons.O01JsonVsTriple;
import com.shopops.ontology.lessons.O01JsonVsTriple.Relation;
import com.shopops.ontology.lessons.O01JsonVsTriple.Triple;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class O01JsonVsTripleTest {

    private static final Set<Triple> SAMPLE_FACTS = Set.of(
            new Triple("김민수", Relation.주문했다, "주문-101"),
            new Triple("주문-101", Relation.포함한다, "노트북"),
            new Triple("주문-101", Relation.포함한다, "마우스"),
            new Triple("주문-101", Relation.결제서비스, "결제API"),
            new Triple("결제API", Relation.담당팀, "결제팀"),
            new Triple("결제API", Relation.의존한다, "주문집계파이프라인"),
            new Triple("주문집계파이프라인", Relation.담당팀, "데이터팀")
    );

    @Test
    void findTargetsReturnsSortedOneHopObjects() {
        assertEquals(
                List.of("노트북", "마우스"),
                O01JsonVsTriple.findTargets(SAMPLE_FACTS, "주문-101", Relation.포함한다)
        );
        assertEquals(
                List.of("결제API"),
                O01JsonVsTriple.findTargets(SAMPLE_FACTS, "주문-101", Relation.결제서비스)
        );
        assertEquals(
                List.of(),
                O01JsonVsTriple.findTargets(SAMPLE_FACTS, "없는주문", Relation.결제서비스)
        );
    }

    @Test
    void findTwoHopTargetsChainsTwoRelationsWithoutDtoChanges() {
        assertEquals(
                List.of("결제팀"),
                O01JsonVsTriple.findTwoHopTargets(
                        SAMPLE_FACTS, "주문-101", Relation.결제서비스, Relation.담당팀
                )
        );
        assertEquals(
                List.of("데이터팀"),
                O01JsonVsTriple.findTwoHopTargets(
                        SAMPLE_FACTS, "결제API", Relation.의존한다, Relation.담당팀
                )
        );
    }
}
