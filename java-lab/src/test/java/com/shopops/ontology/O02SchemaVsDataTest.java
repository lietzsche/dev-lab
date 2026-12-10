package com.shopops.ontology;

import com.shopops.ontology.lessons.O02SchemaVsData;
import com.shopops.ontology.lessons.O02SchemaVsData.OntologyStore;
import com.shopops.ontology.lessons.O02SchemaVsData.SchemaRelation;
import com.shopops.ontology.lessons.O02SchemaVsData.Triple;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class O02SchemaVsDataTest {

    private static final Set<Triple> TBOX = Set.of(
            new Triple("VVIP고객", SchemaRelation.SUBCLASS_OF, "VIP고객"),
            new Triple("VIP고객", SchemaRelation.SUBCLASS_OF, "고객"),
            new Triple("고객", SchemaRelation.SUBCLASS_OF, "사용자"),
            new Triple("새벽배송주문", SchemaRelation.SUBCLASS_OF, "주문")
    );

    private static final Set<Triple> ABOX = Set.of(
            new Triple("김민수", SchemaRelation.IS_A, "VIP고객"),
            new Triple("박지성", SchemaRelation.IS_A, "VVIP고객"),
            new Triple("주문-101", SchemaRelation.IS_A, "새벽배송주문")
    );

    @Test
    void findAllTypesTraversesMultipleSubclassHopsAndKeepsDirectType() {
        assertEquals(
                List.of("VIP고객", "고객", "사용자"),
                O02SchemaVsData.findAllTypes(TBOX, ABOX, "김민수")
        );
        assertEquals(
                List.of("VIP고객", "VVIP고객", "고객", "사용자"),
                O02SchemaVsData.findAllTypes(TBOX, ABOX, "박지성")
        );
        assertEquals(
                List.of("새벽배송주문", "주문"),
                O02SchemaVsData.findAllTypes(TBOX, ABOX, "주문-101")
        );
    }

    @Test
    void mixedStoreLosesSchemaOnClearWhileSeparatedStorePreservesTbox() {
        Set<Triple> mixed = new HashSet<>();
        mixed.addAll(TBOX);
        mixed.addAll(ABOX);
        mixed.clear();
        mixed.add(new Triple("이영희", SchemaRelation.IS_A, "VVIP고객"));

        assertEquals(
                List.of("VVIP고객"),
                O02SchemaVsData.findAllTypes(mixed, mixed, "이영희")
        );

        OntologyStore store = new OntologyStore(TBOX, ABOX);
        store.replaceData(Set.of(new Triple("이영희", SchemaRelation.IS_A, "VVIP고객")));

        assertEquals(
                List.of("VIP고객", "VVIP고객", "고객", "사용자"),
                store.findAllTypes("이영희")
        );
        assertEquals(List.of(), store.findAllTypes("박지성"));
        assertThrows(UnsupportedOperationException.class, () -> store.tbox.clear());
    }
}
