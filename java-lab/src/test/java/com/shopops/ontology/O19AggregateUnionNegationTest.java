package com.shopops.ontology;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.jena.query.QueryParseException;
import org.apache.jena.rdf.model.Model;
import org.junit.jupiter.api.Test;

import com.shopops.ontology.lessons.O19AggregateUnionNegation;
import com.shopops.ontology.support.Lab;

class O19AggregateUnionNegationTest {

    private static final Model MODEL = Lab.loadShopOps();

    private static List<String> sortedColumn(String sparql, String var) {
        return Lab.rows(MODEL, sparql).stream()
                .map(row -> row.get(var))
                .sorted()
                .toList();
    }

    private static Map<String, String> columnByKey(String sparql, String key, String value) {
        Map<String, String> result = new HashMap<>();
        for (Map<String, String> row : Lab.rows(MODEL, sparql)) {
            result.put(row.get(key), row.get(value));
        }
        return result;
    }

    @Test
    void groupByCountsServicesPerTeamAndHavingKeepsOnlyTeamPay() {
        assertEquals(3, Lab.rows(MODEL, O19AggregateUnionNegation.SERVICE_COUNT).size());
        assertEquals("2", columnByKey(
                O19AggregateUnionNegation.SERVICE_COUNT, "team", "count").get("shop:teamPay"));

        List<Map<String, String>> havingRows =
                Lab.rows(MODEL, O19AggregateUnionNegation.SERVICE_COUNT_HAVING);
        assertEquals(1, havingRows.size());
        assertEquals("shop:teamPay", havingRows.get(0).get("team"));
    }

    @Test
    void sumLeavesTheGroupBlankWhenAnAmountIsAString() {
        Map<String, String> totals = columnByKey(
                O19AggregateUnionNegation.CUSTOMER_TOTAL, "customer", "total");
        assertEquals(3, totals.size());
        // minsu has order103 with amount "25000" (string) -> SUM error -> column unbound
        assertTrue(totals.containsKey("shop:minsu"));
        assertNull(totals.get("shop:minsu"));
        assertEquals("320000", totals.get("shop:younghee"));
        assertEquals("89000", totals.get("shop:jisoo"));
    }

    @Test
    void unionCombinesServiceAndPipelineAndValuesLimitsCustomers() {
        assertEquals(
                List.of("shop:billingApi", "shop:ordersPipe",
                        "shop:paymentApi", "shop:shippingApi"),
                sortedColumn(O19AggregateUnionNegation.ASSET_UNION, "asset")
        );
        assertEquals(
                List.of("shop:jisoo", "shop:jisoo", "shop:minsu", "shop:minsu"),
                sortedColumn(O19AggregateUnionNegation.CUSTOMER_VALUES, "customer")
        );
    }

    @Test
    void threeNegativeQueriesAgreeOnServicesWithoutARunbook() {
        List<String> expected = List.of("shop:billingApi", "shop:shippingApi");
        assertEquals(expected,
                sortedColumn(O19AggregateUnionNegation.NO_RUNBOOK_NOT_EXISTS, "service"));
        assertEquals(expected,
                sortedColumn(O19AggregateUnionNegation.NO_RUNBOOK_MINUS, "service"));
        assertEquals(expected,
                sortedColumn(O19AggregateUnionNegation.NO_RUNBOOK_OPTIONAL, "service"));

        // OPTIONAL + !BOUND keeps the unbound ?runbook key out of the row map
        assertTrue(Lab.rows(MODEL, O19AggregateUnionNegation.NO_RUNBOOK_OPTIONAL)
                .stream().noneMatch(row -> row.containsKey("runbook")));
    }

    @Test
    void countStarCountsEmptyRowsWhileCountVarSkipsThem() {
        Map<String, String> wrong = columnByKey(
                O19AggregateUnionNegation.RUNBOOK_COUNT_WRONG, "service", "count");
        assertEquals(3, wrong.size());
        assertTrue(wrong.values().stream().allMatch("1"::equals));

        Map<String, String> fixed = columnByKey(
                O19AggregateUnionNegation.RUNBOOK_COUNT_GROUP_MIX_FIXED, "service", "count");
        assertEquals("1", fixed.get("shop:paymentApi"));
        assertEquals("0", fixed.get("shop:billingApi"));
        assertEquals("0", fixed.get("shop:shippingApi"));
    }

    @Test
    void selectingAVariableOutsideTheGroupKeyIsAParseError() {
        String broken = """
            PREFIX shop: <https://shopops.example/ns#>
            SELECT ?service ?team (COUNT(?runbook) AS ?count)
            WHERE {
                ?service a shop:Service ;
                         shop:ownedBy ?team .
                OPTIONAL { ?service shop:hasRunbook ?runbook . }
            }
            GROUP BY ?service
            """;
        QueryParseException error = assertThrows(QueryParseException.class,
                () -> Lab.rows(MODEL, broken));
        assertTrue(error.getMessage().contains("Non-group key variable"));
    }
}
