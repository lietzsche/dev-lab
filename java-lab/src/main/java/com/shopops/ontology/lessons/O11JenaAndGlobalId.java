package com.shopops.ontology.lessons;

import java.util.List;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;

/**
 * O1-1: Apache Jena 첫 걸음과 전역 ID(IRI)
 */
public final class O11JenaAndGlobalId {

    public static final String NS = "https://shopops.example/ns#";

    private O11JenaAndGlobalId() {
    }

    public static void run() {
        System.out.println("O1-1 Apache Jena 첫 걸음과 전역 ID(IRI) 시작");
        Model model = ModelFactory.createDefaultModel();
        model.setNsPrefix("shop", NS);
        Resource order101 = model.createResource(NS + "order/101");
        Resource paymentApi = model.createResource(NS + "service/payment-api");
        Resource paymentTeam = model.createResource(NS + "team/payment-team");
        Property usesService = model.createProperty(NS + "usesService");
        Property ownedBy = model.createProperty(NS + "ownedBy");
        order101.addProperty(usesService, paymentApi);
        paymentApi.addProperty(ownedBy, paymentTeam);
        System.out.println("model size: " + model.size());
        model.listStatements().forEachRemaining(System.out::println);

        order101.addProperty(usesService, paymentApi);
        System.out.println("after add old property model size: " + model.size());
        model.listStatements(order101, usesService, (RDFNode) null)
                                                            .toList().stream()
                                                                        .map(s -> s.getObject())
                                                                        .forEach(o -> System.out.println(o));
        model.listStatements(paymentApi, ownedBy, (RDFNode) null)
                                                            .toList().stream()
                                                                        .map(s -> s.getObject())
                                                                        .forEach(o -> System.out.println(o));

        Model brokenModel = ModelFactory.createDefaultModel();
        Resource brokenOrder101 = brokenModel.createResource(NS + "order/101");
        Resource brokenPaymentTeam = brokenModel.createResource(NS + "team/payment-team");
        Resource brokenPaymentApi = brokenModel.createResource(NS + "service/payment-api");
        Property brokenUsesService = brokenModel.createProperty(NS + "usesService");
        Property brokenOwnedBy = brokenModel.createProperty(NS + "ownedBy");
        brokenOrder101.addProperty(brokenUsesService, brokenPaymentApi);
        brokenModel.createResource("https://shopops.example/ns/service/payment-api").addProperty(brokenOwnedBy, brokenPaymentTeam);
        List<String> brokenCase = findOwnerTeamsForOrder(brokenModel, brokenOrder101, brokenUsesService, brokenOwnedBy);
        List<String> goodCase = findOwnerTeamsForOrder(model, order101, usesService, ownedBy);
        System.out.println("brokenCase: " + brokenCase);
        System.out.println("goodCase: " + goodCase);
    }

    public static List<String> findOwnerTeamsForOrder(Model model, Resource order, Property firstProperty, Property secondProperty) {
        return model
                .listStatements(order, firstProperty, (RDFNode) null)
                .toList().stream()
                            .map(stat -> stat.getObject().asResource())
                            .flatMap(resource -> model.listStatements(resource, secondProperty, (RDFNode) null)
                                                                                                        .toList()
                                                                                                        .stream())
                            .map(stat -> model.shortForm(stat.getObject().asResource().getURI()))
                            .sorted()
                            .toList();
    }
}
