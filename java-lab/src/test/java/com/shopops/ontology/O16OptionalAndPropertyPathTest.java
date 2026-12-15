package com.shopops.ontology;

import com.shopops.ontology.lessons.O16OptionalAndPropertyPath;
import org.apache.jena.rdf.model.Model;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class O16OptionalAndPropertyPathTest {

    @Test
    void requiredPatternDropsMissingRunbookWhileOptionalKeepsAllServices() {
        Model model = O16OptionalAndPropertyPath.buildSampleModel();

        assertEquals(
                List.of("shop:service/payment-api -> shop:team/payment-team -> shop:runbook/payment-api"),
                O16OptionalAndPropertyPath.queryServiceRunbooks(
                        model, O16OptionalAndPropertyPath.REQUIRED_RUNBOOK_SPARQL
                )
        );

        assertEquals(
                List.of(
                        "shop:service/payment-api -> shop:team/payment-team -> shop:runbook/payment-api",
                        "shop:service/shipping-api -> shop:team/logistics-team -> NONE"
                ),
                O16OptionalAndPropertyPath.queryServiceRunbooks(
                        model, O16OptionalAndPropertyPath.OPTIONAL_RUNBOOK_SPARQL
                )
        );
    }

    @Test
    void propertyPathPlusTraversesAllTransitiveDependsOnHopsOnly() {
        Model model = O16OptionalAndPropertyPath.buildSampleModel();

        assertEquals(
                List.of(
                        "shop:pipeline/order-pipeline",
                        "shop:service/billing-api",
                        "shop:service/payment-api"
                ),
                O16OptionalAndPropertyPath.findAllDependoncies(model, O16OptionalAndPropertyPath.NS + "order/101")
        );

        assertEquals(
                List.of(
                        "shop:pipeline/order-pipeline",
                        "shop:service/billing-api"
                ),
                O16OptionalAndPropertyPath.findAllDependoncies(
                        model, O16OptionalAndPropertyPath.NS + "service/payment-api"
                )
        );
    }
}
