package com.shopops.ontology;

import com.shopops.ontology.lessons.O11JenaAndGlobalId;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class O11JenaAndGlobalIdTest {

    @Test
    void modelIgnoresDuplicateTriplesLikeASet() {
        Model model = ModelFactory.createDefaultModel();
        Resource order101 = model.createResource(O11JenaAndGlobalId.NS + "order/101");
        Resource paymentApi = model.createResource(O11JenaAndGlobalId.NS + "service/payment-api");
        Property usesService = model.createProperty(O11JenaAndGlobalId.NS + "usesService");

        order101.addProperty(usesService, paymentApi);
        order101.addProperty(usesService, paymentApi);

        assertEquals(1, model.size());
    }

    @Test
    void namespaceTypoBreaksTwoHopLinkWhileUnifiedNamespaceAndPrefixRecoverIt() {
        Model brokenModel = ModelFactory.createDefaultModel();
        Resource brokenOrder = brokenModel.createResource(O11JenaAndGlobalId.NS + "order/101");
        Resource serviceWithHash = brokenModel.createResource(O11JenaAndGlobalId.NS + "service/payment-api");
        Resource serviceWithSlashTypo = brokenModel.createResource("https://shopops.example/ns/service/payment-api");
        Resource team = brokenModel.createResource(O11JenaAndGlobalId.NS + "team/payment-team");
        Property usesService = brokenModel.createProperty(O11JenaAndGlobalId.NS + "usesService");
        Property ownedBy = brokenModel.createProperty(O11JenaAndGlobalId.NS + "ownedBy");

        brokenOrder.addProperty(usesService, serviceWithHash);
        serviceWithSlashTypo.addProperty(ownedBy, team);

        assertEquals(
                List.of(),
                O11JenaAndGlobalId.findOwnerTeamsForOrder(brokenModel, brokenOrder, usesService, ownedBy)
        );

        Model healthyModel = ModelFactory.createDefaultModel();
        healthyModel.setNsPrefix("shop", O11JenaAndGlobalId.NS);
        Resource healthyOrder = healthyModel.createResource(O11JenaAndGlobalId.NS + "order/101");
        Resource healthyService = healthyModel.createResource(O11JenaAndGlobalId.NS + "service/payment-api");
        Resource healthyTeam = healthyModel.createResource(O11JenaAndGlobalId.NS + "team/payment-team");
        Property healthyUsesService = healthyModel.createProperty(O11JenaAndGlobalId.NS + "usesService");
        Property healthyOwnedBy = healthyModel.createProperty(O11JenaAndGlobalId.NS + "ownedBy");

        healthyOrder.addProperty(healthyUsesService, healthyService);
        healthyService.addProperty(healthyOwnedBy, healthyTeam);

        assertEquals(
                List.of("shop:team/payment-team"),
                O11JenaAndGlobalId.findOwnerTeamsForOrder(
                        healthyModel, healthyOrder, healthyUsesService, healthyOwnedBy
                )
        );
    }
}
