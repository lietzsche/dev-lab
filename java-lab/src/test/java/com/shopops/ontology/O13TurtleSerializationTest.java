package com.shopops.ontology;

import com.shopops.ontology.lessons.O13TurtleSerialization;
import org.apache.jena.datatypes.xsd.XSDDatatype;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.riot.Lang;
import org.apache.jena.riot.RDFDataMgr;
import org.apache.jena.riot.RDFFormat;
import org.apache.jena.riot.RDFParser;
import org.apache.jena.riot.RiotException;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class O13TurtleSerializationTest {

    @Test
    void roundTripTurtleAndNTriplesPreserveGraphIsomorphism() {
        Model original = ModelFactory.createDefaultModel();
        original.setNsPrefix("shop", O13TurtleSerialization.NS);

        Resource paymentApi = original.createResource(O13TurtleSerialization.NS + "service/payment-api");
        Resource paymentTeam = original.createResource(O13TurtleSerialization.NS + "team/payment-team");
        Resource order101 = original.createResource(O13TurtleSerialization.NS + "order/101");

        Property ownedBy = original.createProperty(O13TurtleSerialization.NS + "ownedBy");
        Property hasName = original.createProperty(O13TurtleSerialization.NS + "hasName");
        Property hasTier = original.createProperty(O13TurtleSerialization.NS + "hasTier");
        Property hasPrice = original.createProperty(O13TurtleSerialization.NS + "hasPrice");
        Property usesService = original.createProperty(O13TurtleSerialization.NS + "usesService");

        paymentApi.addProperty(ownedBy, paymentTeam);
        paymentApi.addProperty(hasName, original.createLiteral("결제", "ko"));
        paymentApi.addProperty(hasTier, original.createTypedLiteral("1", XSDDatatype.XSDinteger));
        order101.addProperty(usesService, paymentApi);
        order101.addProperty(hasPrice, original.createTypedLiteral("50000", XSDDatatype.XSDinteger));

        ByteArrayOutputStream turtleOut = new ByteArrayOutputStream();
        RDFDataMgr.write(turtleOut, original, RDFFormat.TURTLE);
        String turtleText = turtleOut.toString(StandardCharsets.UTF_8);

        Model turtleReloaded = ModelFactory.createDefaultModel();
        RDFParser.fromString(turtleText, Lang.TURTLE).strict(true).parse(turtleReloaded);

        ByteArrayOutputStream nTriplesOut = new ByteArrayOutputStream();
        RDFDataMgr.write(nTriplesOut, original, RDFFormat.NTRIPLES);
        String nTriplesText = nTriplesOut.toString(StandardCharsets.UTF_8);

        Model nTriplesReloaded = ModelFactory.createDefaultModel();
        RDFParser.fromString(nTriplesText, Lang.NTRIPLES).strict(true).parse(nTriplesReloaded);

        assertTrue(turtleText.contains("shop:hasTier"));
        assertTrue(nTriplesText.contains("http://www.w3.org/2001/XMLSchema#integer"));
        assertTrue(original.isIsomorphicWith(turtleReloaded));
        assertTrue(original.isIsomorphicWith(nTriplesReloaded));
        assertTrue(turtleReloaded.isIsomorphicWith(nTriplesReloaded));
        assertEquals(original.size(), turtleReloaded.size());
        assertEquals(original.size(), nTriplesReloaded.size());
    }

    @Test
    void brokenTurtleThrowsRiotExceptionAndFixedTurtleParsesInStrictMode() {
        String missingPrefixTurtle = """
                <https://shopops.example/ns#service/payment-api>
                    shop:hasTier 1 .
                """;
        assertThrows(RiotException.class, () -> {
            Model failed = ModelFactory.createDefaultModel();
            RDFParser.fromString(missingPrefixTurtle, Lang.TURTLE).parse(failed);
        });

        String missingDotTurtle = """
                @prefix shop: <https://shopops.example/ns#> .
                <https://shopops.example/ns#service/payment-api>
                    shop:hasTier 1
                """;
        assertThrows(RiotException.class, () -> {
            Model failed = ModelFactory.createDefaultModel();
            RDFParser.fromString(missingDotTurtle, Lang.TURTLE).strict(true).parse(failed);
        });

        String fixedAtPrefixTurtle = """
                @prefix shop: <https://shopops.example/ns#> .
                <https://shopops.example/ns#service/payment-api>
                    shop:hasTier 1 .
                """;
        Model fixedFromAtPrefix = ModelFactory.createDefaultModel();
        RDFParser.fromString(fixedAtPrefixTurtle, Lang.TURTLE).strict(true).parse(fixedFromAtPrefix);

        String fixedSparqlPrefixTurtle = """
                PREFIX shop: <https://shopops.example/ns#>
                <https://shopops.example/ns#service/payment-api>
                    shop:hasTier 1 .
                """;
        Model fixedFromSparqlPrefix = ModelFactory.createDefaultModel();
        RDFParser.fromString(fixedSparqlPrefixTurtle, Lang.TURTLE).strict(true).parse(fixedFromSparqlPrefix);

        assertEquals(1, fixedFromAtPrefix.size());
        assertEquals(1, fixedFromSparqlPrefix.size());
        assertTrue(fixedFromAtPrefix.isIsomorphicWith(fixedFromSparqlPrefix));
    }
}
