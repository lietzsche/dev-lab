package com.shopops.ontology;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.apache.jena.rdf.model.Model;
import org.junit.jupiter.api.Test;

import com.shopops.ontology.support.Lab;

class LabTest {

    @Test
    void loadShopOpsMergesTboxAboxAndSparqlFixture() {
        Model model = Lab.loadShopOps();

        assertTrue(model.size() > 50, "TBox + ABox + fixture가 합쳐져야 한다");
        assertEquals(Lab.NS, model.getNsPrefixURI("shop"));
    }

    @Test
    void rowsReturnsShortNamesAndLexicalValues() {
        Model model = Lab.loadShopOps();
        String sparql = """
            PREFIX shop: <https://shopops.example/ns#>
            SELECT ?order ?amount
            WHERE { ?order shop:orderedBy shop:jisoo ; shop:amount ?amount . }
            """;

        List<Map<String, String>> rows = Lab.rows(model, sparql);

        assertEquals(List.of(Map.of("order", "shop:order104", "amount", "89000")), rows);
    }
}
