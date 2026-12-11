package com.shopops.ontology;

import com.shopops.ontology.lessons.O12ResourceVsLiteral;
import org.apache.jena.datatypes.xsd.XSDDatatype;
import org.apache.jena.rdf.model.Literal;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.rdf.model.ResourceRequiredException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class O12ResourceVsLiteralTest {

    @Test
    void mismatchedLiteralTypesDuplicateWhileUnifiedDatatypeDeduplicates() {
        Model brokenModel = ModelFactory.createDefaultModel();
        Resource brokenService = brokenModel.createResource(O12ResourceVsLiteral.NS + "service/payment-api");
        Property hasTier = brokenModel.createProperty(O12ResourceVsLiteral.NS + "hasTier");

        brokenService.addProperty(hasTier, brokenModel.createTypedLiteral("1", XSDDatatype.XSDinteger));
        brokenService.addProperty(hasTier, brokenModel.createLiteral("1"));

        assertEquals(2, brokenModel.size());

        Model cleanModel = ModelFactory.createDefaultModel();
        Resource cleanService = cleanModel.createResource(O12ResourceVsLiteral.NS + "service/payment-api");

        O12ResourceVsLiteral.addTier(cleanModel, cleanService, 1);
        O12ResourceVsLiteral.addTier(cleanModel, cleanService, 1);

        assertEquals(1, cleanModel.size());
    }

    @Test
    void distinguishesResourceAndLiteralAndRejectsLiteralAsResourceSubject() {
        Model model = ModelFactory.createDefaultModel();
        Resource service = model.createResource(O12ResourceVsLiteral.NS + "service/payment-api");
        Literal nameKo = model.createLiteral("결제 API", "ko");
        Literal price = model.createTypedLiteral("50000", XSDDatatype.XSDinteger);

        RDFNode resourceNode = service;
        RDFNode nameNode = nameKo;
        RDFNode priceNode = price;

        assertTrue(resourceNode.isURIResource());
        assertFalse(resourceNode.isLiteral());

        assertTrue(nameNode.isLiteral());
        assertFalse(nameNode.isURIResource());
        assertEquals("ko", nameNode.asLiteral().getLanguage());

        assertTrue(priceNode.isLiteral());
        assertEquals(50000, priceNode.asLiteral().getInt());
        assertEquals(XSDDatatype.XSDinteger.getURI(), priceNode.asLiteral().getDatatypeURI());

        // Literal은 문장의 목적어만 될 수 있으며 Resource(주어)로 변환할 수 없다.
        assertThrows(ResourceRequiredException.class, priceNode::asResource);
    }
}
