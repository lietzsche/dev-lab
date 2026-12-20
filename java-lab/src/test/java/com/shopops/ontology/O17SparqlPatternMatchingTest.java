package com.shopops.ontology;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Map;

import org.apache.jena.rdf.model.Model;
import org.junit.jupiter.api.Test;

import com.shopops.ontology.lessons.O17SparqlPatternMatching;
import com.shopops.ontology.support.Lab;

class O17SparqlPatternMatchingTest {

    private static final Model MODEL = Lab.loadShopOps();

    private static List<String> column(String sparql, String var) {
        return Lab.rows(MODEL, sparql).stream()
                .map(row -> row.get(var))
                .toList();
    }

    @Test
    void everyTripleBecomesExactlyOneRow() {
        List<Map<String, String>> rows =
                Lab.rows(MODEL, "SELECT * WHERE { ?s ?p ?o . }");

        assertEquals(MODEL.size(), rows.size());
    }

    @Test
    void variableCanSitInSubjectPredicateOrObjectPosition() {
        assertEquals(8, Lab.rows(MODEL, O17SparqlPatternMatching.BY_SUBJECT).size());
        assertEquals(4, Lab.rows(MODEL, O17SparqlPatternMatching.BY_PREDICATE).size());
        assertEquals(
                List.of("shop:billingApi", "shop:paymentApi"),
                column(O17SparqlPatternMatching.BY_OBJECT, "s").stream().sorted().toList()
        );
    }

    @Test
    void sharedVariablesJoinPatternsAndMultipleMatchesMultiplyRows() {
        String sparql = """
            PREFIX shop: <https://shopops.example/ns#>
            SELECT ?order ?product
            WHERE {
                ?order a shop:Order ;
                    shop:usesService ?service ;
                    shop:contains ?product .
                ?service shop:hasRunbook ?runbook .
            }
            """;

        // order103(shippingApi)은 런북이 없어 탈락, order101은 상품 2개라 2행
        assertEquals(4, Lab.rows(MODEL, sparql).size());
        assertEquals(
                2,
                column(sparql, "order").stream()
                        .filter("shop:order101"::equals)
                        .count()
        );
    }

    @Test
    void multiClassifiedCustomerIsDuplicatedUntilDistinct() {
        assertEquals(
                List.of("shop:minsu", "shop:minsu", "shop:younghee"),
                column(O17SparqlPatternMatching.SEGMENT_DUP, "customer")
                        .stream().sorted().toList()
        );
        assertEquals(
                List.of("shop:minsu", "shop:younghee"),
                column(O17SparqlPatternMatching.SEGMENT_DISTINCT, "customer")
                        .stream().sorted().toList()
        );
    }

    @Test
    void orderByThenLimitAndOffsetPaginateNewestOrders() {
        assertEquals(
                List.of("shop:order104", "shop:order102", "shop:order101", "shop:order103"),
                column(O17SparqlPatternMatching.ORDER_BY, "order")
        );
        assertEquals(
                List.of("shop:order104", "shop:order102"),
                column(O17SparqlPatternMatching.ORDER_BY_LIMIT, "order")
        );
        assertEquals(
                List.of("shop:order101", "shop:order103"),
                column(O17SparqlPatternMatching.ORDER_BY_LIMIT_OFFSET, "order")
        );
    }
}
