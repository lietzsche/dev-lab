package com.shopops.ontology;

import com.shopops.ontology.lessons.O15SparqlBasics;
import org.apache.jena.rdf.model.Model;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class O15SparqlBasicsTest {

    @Test
    void oneHopAndTwoHopSparqlReturnExactMatches() {
        Model model = O15SparqlBasics.buildSampleModel();

        String oneHopSparql = """
                PREFIX shop: <https://shopops.example/ns#>
                SELECT ?order ?service
                WHERE {
                    ?order shop:usesService ?service .
                }
                ORDER BY ?order
                """;

        assertEquals(
                List.of(
                        "shop:order/101 -> shop:service/payment-api",
                        "shop:order/102 -> shop:service/shipping-api"
                ),
                O15SparqlBasics.runOrderTeamQuery(model, oneHopSparql, "order", "service")
        );

        assertEquals(
                List.of(
                        "shop:order/101 -> shop:team/payment-team",
                        "shop:order/102 -> shop:team/logistics-team"
                ),
                O15SparqlBasics.runOrderTeamQuery(model, O15SparqlBasics.ORDER_TEAM_SPARQL, "order", "team")
        );
    }

    @Test
    void sparqlTyposFailSilentlyWithCartesianProductOrEmptyResult() {
        Model model = O15SparqlBasics.buildSampleModel();

        List<String> typoJoinRows = O15SparqlBasics.runOrderTeamQuery(
                model, O15SparqlBasics.TYPO_JOIN_SPARQL, "order", "team"
        );
        assertEquals(4, typoJoinRows.size());
        assertTrue(typoJoinRows.contains("shop:order/101 -> shop:team/logistics-team"));

        String typoPredicateSparql = """
                PREFIX shop: <https://shopops.example/ns#>
                SELECT ?order ?service
                WHERE {
                    ?order shop:usesSerice ?service .
                }
                """;
        assertEquals(
                List.of(),
                O15SparqlBasics.runOrderTeamQuery(model, typoPredicateSparql, "order", "service")
        );
    }
}
