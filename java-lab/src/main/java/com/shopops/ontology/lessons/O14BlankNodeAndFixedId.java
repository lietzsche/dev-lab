package com.shopops.ontology.lessons;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.riot.RDFDataMgr;
import org.apache.jena.riot.RDFFormat;

/**
 * O1-4: 이름 없는 임시 노드(Blank Node)의 함정과 고정 ID
 */
public final class O14BlankNodeAndFixedId {

    public static final String NS = "https://shopops.example/ns#";

    private O14BlankNodeAndFixedId() {
    }

    public static void run() {
        System.out.println("O1-4 이름 없는 임시 노드(Blank Node)의 함정과 고정 ID 시작");

        Model model = ModelFactory.createDefaultModel();
        model.setNsPrefix("shop", NS);

        Resource paymentApi = model.createResource(NS + "service/payment-api");
        Resource anonRunbook = model.createResource();
        anonRunbook.addProperty(model.createProperty(NS + "title"), model.createLiteral("결정 장애 매뉴얼"));
        anonRunbook.addProperty(model.createProperty(NS + "url"), model.createResource("https://wiki.shopops.example/payment"));

        Property hasRunbook = model.createProperty(NS + "hasRunbook");
        paymentApi.addProperty(hasRunbook, anonRunbook);

        System.out.println("payment api is anon: " + paymentApi.isAnon());
        System.out.println("anon runbook is anon: " + anonRunbook.isAnon());
        System.out.println("anon runbook uri: " + anonRunbook.getURI());
        RDFDataMgr.write(System.out, model, RDFFormat.TURTLE);
    }
}
