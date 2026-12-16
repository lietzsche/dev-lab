package com.shopops.ontology;

import com.shopops.ontology.lessons.O21MultiClassification;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.riot.Lang;
import org.apache.jena.riot.RDFParser;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class O21MultiClassificationTest {

    @Test
    void separateTboxAndAboxSupportMultiClassification() {
        Model tbox = O21MultiClassification.loadTurtleResource("/ontology/shopops_tbox.ttl");
        Model abox = O21MultiClassification.loadTurtleResource("/ontology/shopops_abox.ttl");
        Model combined = ModelFactory.createUnion(tbox, abox);

        assertTrue(O21MultiClassification.countSubClassAxioms(tbox) >= 5);
        assertTrue(abox.size() >= 6);
        assertEquals(tbox.size() + abox.size(), combined.size());

        assertEquals(
                List.of("shop:EnterpriseCustomer", "shop:VipCustomer"),
                O21MultiClassification.findDirectTypes(combined, O21MultiClassification.NS + "minsu")
        );
        assertEquals(
                List.of("shop:CriticalAsset", "shop:Service"),
                O21MultiClassification.findDirectTypes(combined, O21MultiClassification.NS + "paymentApi")
        );
    }

    @Test
    void replacingMixedModelWipesTboxWhileSeparatedReplacementPreservesSchema() {
        Model tbox = O21MultiClassification.loadTurtleResource("/ontology/shopops_tbox.ttl");
        Model abox = O21MultiClassification.loadTurtleResource("/ontology/shopops_abox.ttl");
        long expectedSubClassCount = O21MultiClassification.countSubClassAxioms(tbox);

        String newAboxTurtle = """
                @prefix shop: <https://shopops.example/ns#> .
                shop:younghee a shop:VipCustomer .
                """;

        Model mixed = ModelFactory.createDefaultModel();
        mixed.add(tbox);
        mixed.add(abox);
        mixed.removeAll();
        RDFParser.fromString(newAboxTurtle, Lang.TURTLE).parse(mixed);

        assertEquals(0, O21MultiClassification.countSubClassAxioms(mixed));

        Model separated = O21MultiClassification.replaceAboxKeepingTbox(tbox, newAboxTurtle);
        assertEquals(expectedSubClassCount, O21MultiClassification.countSubClassAxioms(separated));
        assertEquals(
                List.of("shop:VipCustomer"),
                O21MultiClassification.findDirectTypes(separated, O21MultiClassification.NS + "younghee")
        );
        assertEquals(
                List.of(),
                O21MultiClassification.findDirectTypes(separated, O21MultiClassification.NS + "minsu")
        );
    }
}
