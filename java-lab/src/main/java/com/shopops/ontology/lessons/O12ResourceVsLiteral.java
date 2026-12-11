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
    public static final XSDDatatype TIER_DATATYPE = XSDDatatype.XSDinteger;


    private O12ResourceVsLiteral() {
    }

    public static void run() {
        System.out.println("O1-2 개체(Resource)와 값(Literal) 구분하기 시작");
        Model model = ModelFactory.createDefaultModel();
        Property hasTier = model.createProperty(NS + "hasTier");
        model.setNsPrefix("shop", NS);
        Resource order101 = model.createResource(NS + "order/101");
        Resource paymentApi = model.createResource(NS + "service/payment-api");
        Resource paymentTeam = model.createResource(NS + "team/payment-team");
        Property usesService = model.createProperty(NS + "usesService");
        Property ownedBy = model.createProperty(NS + "ownedBy");
        order101.addProperty(usesService, paymentApi);
        paymentApi.addProperty(ownedBy, paymentTeam);

        Literal serviceName = model.createLiteral("결제 API", "ko");
        Literal price = model.createTypedLiteral("50000", TIER_DATATYPE);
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

        long start = model.size();
        paymentApi.addProperty(hasTier, model.createTypedLiteral("1", TIER_DATATYPE));
        paymentApi.addProperty(hasTier, model.createLiteral("1"));
        long end = model.size();
        System.out.println("fail tier size: " + (end - start));
        Model cleanModel = ModelFactory.createDefaultModel();
        Resource cleanPaymentApi = cleanModel.createResource(NS + "service/payment-api");
        addTier(cleanModel, cleanPaymentApi, 1);
        addTier(cleanModel, cleanPaymentApi, 1);
        System.out.println("success tier size: " + cleanModel.size());
    }

    public static void addTier(Model model, Resource resource, int tier) {
        Property hasTier = model.createProperty(NS + "hasTier");
        resource.addProperty(hasTier, model.createTypedLiteral(String.valueOf(tier), TIER_DATATYPE));
    }
}
