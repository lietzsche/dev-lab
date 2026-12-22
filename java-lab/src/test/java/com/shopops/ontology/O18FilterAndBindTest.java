package com.shopops.ontology;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Map;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.junit.jupiter.api.Test;

import com.shopops.ontology.lessons.O18FilterAndBind;
import com.shopops.ontology.support.Lab;

class O18FilterAndBindTest {

    private static final Model MODEL = Lab.loadShopOps();

    private static List<String> sortedColumn(Model model, String sparql, String var) {
        return Lab.rows(model, sparql).stream()
                .map(row -> row.get(var))
                .sorted()
                .toList();
    }

    private static Map<String, String> rowOf(Model model, String sparql, String order) {
        return Lab.rows(model, sparql).stream()
                .filter(row -> order.equals(row.get("order")))
                .findFirst()
                .orElseThrow();
    }

    @Test
    void numberAndDateFiltersCombineAsIntersection() {
        assertEquals(
                List.of("shop:order101", "shop:order102"),
                sortedColumn(MODEL, O18FilterAndBind.AMOUNT, "s")
        );
        assertEquals(
                List.of("shop:order101", "shop:order102", "shop:order104"),
                sortedColumn(MODEL, O18FilterAndBind.DATE, "s")
        );
        assertEquals(
                List.of("shop:order101", "shop:order102"),
                sortedColumn(MODEL, O18FilterAndBind.BOTH, "s")
        );
    }

    @Test
    void langReadsTheTagWhileContainsReadsOnlyTheText() {
        assertEquals(17, Lab.rows(MODEL, O18FilterAndBind.LABEL_ALL).size());
        assertEquals(14, Lab.rows(MODEL, O18FilterAndBind.LABEL_KO).size());

        List<String> apiNames = sortedColumn(MODEL, O18FilterAndBind.LABEL_API, "name");
        assertEquals(5, apiNames.size());
        assertTrue(apiNames.contains("Payment API"));
        assertTrue(apiNames.contains("결제 API 장애 대응 매뉴얼"));
    }

    @Test
    void iriMustBecomeStringBeforeTextSearch() {
        assertEquals(0, Lab.rows(MODEL, O18FilterAndBind.IRI_RAW).size());
        assertEquals(
                List.of("shop:billingApi", "shop:paymentApi", "shop:shippingApi"),
                sortedColumn(MODEL, O18FilterAndBind.IRI_STR, "x")
        );
    }

    @Test
    void bindErrorKeepsTheRowButLeavesTheColumnEmpty() {
        assertEquals(4, Lab.rows(MODEL, O18FilterAndBind.GRADE).size());
        assertEquals("고액", rowOf(MODEL, O18FilterAndBind.GRADE, "shop:order101").get("grade"));
        assertEquals("일반", rowOf(MODEL, O18FilterAndBind.GRADE, "shop:order104").get("grade"));
        assertFalse(rowOf(MODEL, O18FilterAndBind.GRADE, "shop:order103").containsKey("grade"));

        assertEquals(
                List.of("shop:order101", "shop:order102"),
                sortedColumn(MODEL, O18FilterAndBind.GRADE_HIGH, "order")
        );
    }

    @Test
    void stringAmountSilentlyDisappearsUntilCast() {
        assertEquals(
                List.of("shop:order104"),
                sortedColumn(MODEL, O18FilterAndBind.LOW_RAW, "order")
        );
        assertEquals(
                "xsd:string",
                rowOf(MODEL, O18FilterAndBind.TYPE_CHECK, "shop:order103").get("type")
        );
        assertEquals(
                List.of("shop:order103", "shop:order104"),
                sortedColumn(MODEL, O18FilterAndBind.LOW_CAST, "order")
        );
    }

    @Test
    void fixingTheDataTypeRepairsQueriesWithoutCast() {
        // 공용 fixture는 그대로 두고, 따로 읽은 그래프에서만 "25000" → 25000으로 바꾼다
        Model fixed = Lab.loadShopOps();
        Resource order103 = fixed.createResource(Lab.NS + "order103");
        Property amount = fixed.createProperty(Lab.NS + "amount");
        order103.removeAll(amount).addProperty(amount, fixed.createTypedLiteral(25000));
        // createTypedLiteral(int)는 xsd:int지만 SPARQL에서는 숫자로 비교된다

        assertEquals(
                List.of("shop:order103", "shop:order104"),
                sortedColumn(fixed, O18FilterAndBind.LOW_RAW, "order")
        );
        assertEquals("일반", rowOf(fixed, O18FilterAndBind.GRADE, "shop:order103").get("grade"));
    }
}
