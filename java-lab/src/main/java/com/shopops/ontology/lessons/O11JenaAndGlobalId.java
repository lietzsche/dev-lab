package com.shopops.ontology.lessons;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;

/**
 * O1-1: Apache Jena 첫 걸음과 전역 ID(IRI)
 */
public final class O11JenaAndGlobalId {

    private O11JenaAndGlobalId() {
    }

    public static void run() {
        System.out.println("O1-1 Apache Jena 첫 걸음과 전역 ID(IRI) 시작");
        String ns = "https://shopops.example/ns#";
        Model model = ModelFactory.createDefaultModel();
        Resource order101 = model.createResource(ns + "order/101");
        Resource paymentApi = model.createResource(ns + "service/payment-api");
        Resource paymentTeam = model.createResource(ns + "team/payment-team");
        Property usesService = model.createProperty(ns + "usesService");
        Property ownedBy = model.createProperty(ns + "ownedBy");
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
    }
}
