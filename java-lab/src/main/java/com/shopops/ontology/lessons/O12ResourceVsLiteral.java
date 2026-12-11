package com.shopops.ontology.lessons;

import org.apache.jena.datatypes.xsd.XSDDatatype;
import org.apache.jena.rdf.model.Literal;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;

/**
 * O1-2: 개체(Resource)와 값(Literal · 데이터 타입) 구분하기
 */
public final class O12ResourceVsLiteral {

    public static final String NS = "https://shopops.example/ns#";

    private O12ResourceVsLiteral() {
    }

    public static void run() {
        System.out.println("O1-2 개체(Resource)와 값(Literal) 구분하기 시작");
        Model model = ModelFactory.createDefaultModel();
        model.setNsPrefix("shop", NS);
        Resource order101 = model.createResource(NS + "order/101");
        Resource paymentApi = model.createResource(NS + "service/payment-api");
        Resource paymentTeam = model.createResource(NS + "team/payment-team");
        Property usesService = model.createProperty(NS + "usesService");
        Property ownedBy = model.createProperty(NS + "ownedBy");
        order101.addProperty(usesService, paymentApi);
        paymentApi.addProperty(ownedBy, paymentTeam);

        Literal serviceName = model.createLiteral("결제 API", "ko");
        Literal price = model.createTypedLiteral("50000", XSDDatatype.XSDinteger);
        Property hasName = model.createProperty(NS + "hasName");
        Property hasPrice = model.createProperty(NS + "hasPrice");
        paymentApi.addProperty(hasName, serviceName);
        order101.addProperty(hasPrice, price);

        System.out.println("model size: " + model.size());
        model.listStatements().forEachRemaining(System.out::println);

        model.listStatements().forEachRemaining(stat -> {
            RDFNode node = stat.getObject();
            if(node.isURIResource()) {
                System.out.println("[개체] " + model.shortForm(node.asResource().getURI()));
            } else if (node.isLiteral()) {
                Literal literal = node.asLiteral();
                System.out.println("[값] " + literal.getLexicalForm() + " (lang=" + literal.getLanguage() + ", type=" + literal.getDatatypeURI() + ")");
            }
        });
    }
}
