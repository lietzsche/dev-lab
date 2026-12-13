package com.shopops.ontology.lessons;

import org.apache.jena.datatypes.xsd.XSDDatatype;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.riot.RDFDataMgr;
import org.apache.jena.riot.RDFFormat;

/**
 * O1-3: 그래프를 텍스트로 읽고 쓰기 (Turtle 직렬화 & 왕복 파싱)
 */
public final class O13TurtleSerialization {

    public static final String NS = "https://shopops.example/ns#";

    private O13TurtleSerialization() {
    }

    public static void run() {
        System.out.println("O1-3 그래프를 텍스트로 읽고 쓰기 (Turtle) 시작");

        Model model = ModelFactory.createDefaultModel();
        model.setNsPrefix("shop", NS);

        Resource paymentApi = model.createResource(NS + "service/payment-api");
        Resource paymentTeam = model.createResource(NS + "team/payment-team");
        Resource order101 = model.createResource(NS + "order/101");

        Property ownedBy = model.createProperty(NS + "ownedBy");
        Property hasName = model.createProperty(NS + "hasName");
        Property hasTier = model.createProperty(NS + "hasTier");
        Property hasPrice = model.createProperty(NS + "hasPrice");
        Property usesService = model.createProperty(NS + "usesService");

        paymentApi.addProperty(ownedBy, paymentTeam);
        paymentApi.addProperty(hasName, model.createLiteral("결제", "ko"));
        paymentApi.addProperty(hasTier, model.createTypedLiteral("1", XSDDatatype.XSDinteger));
        order101.addProperty(usesService, paymentApi);
        order101.addProperty(hasPrice, model.createTypedLiteral("50000", XSDDatatype.XSDinteger));

        System.out.println("=== Turtle ===");
        RDFDataMgr.write(System.out, model, RDFFormat.TURTLE);

        System.out.println("=== N-Triples ===");
        RDFDataMgr.write(System.out, model, RDFFormat.NTRIPLES);
    }
}
