package com.shopops.ontology;

import com.shopops.ontology.lessons.O14BlankNodeAndFixedId;
import org.apache.jena.rdf.model.AnonId;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class O14BlankNodeAndFixedIdTest {

    @Test
    void blankNodeChangesInternalIdAfterFileRoundTripAndBreaksDirectLookup(@TempDir Path tempDir) throws IOException {
        Model model = ModelFactory.createDefaultModel();
        model.setNsPrefix("shop", O14BlankNodeAndFixedId.NS);

        Resource paymentApi = model.createResource(O14BlankNodeAndFixedId.NS + "service/payment-api");
        Resource anonRunbook = model.createResource();
        Property hasRunbook = model.createProperty(O14BlankNodeAndFixedId.NS + "hasRunbook");
        anonRunbook.addProperty(model.createProperty(O14BlankNodeAndFixedId.NS + "title"), "결정 장애 매뉴얼");
        paymentApi.addProperty(hasRunbook, anonRunbook);

        assertFalse(paymentApi.isAnon());
        assertTrue(anonRunbook.isAnon());
        assertNull(anonRunbook.getURI());

        AnonId beforeId = anonRunbook.getId();
        Model reloaded = O14BlankNodeAndFixedId.roundTripViaFile(model, tempDir.resolve("anon.ttl"));

        Resource reloadedApi = reloaded.getResource(O14BlankNodeAndFixedId.NS + "service/payment-api");
        AnonId afterId = reloadedApi.getPropertyResourceValue(hasRunbook).getId();

        assertNotEquals(beforeId, afterId);
        int foundByOldId = reloaded
                .listStatements(reloaded.createResource(beforeId), null, (RDFNode) null)
                .toList()
                .size();
        assertEquals(0, foundByOldId);
    }

    @Test
    void deterministicFixedIriSurvivesFileRoundTripAndAllowsDirectLookup(@TempDir Path tempDir) throws IOException {
        Model fixedModel = O14BlankNodeAndFixedId.buildFixedIdModel();
        Model reloaded = O14BlankNodeAndFixedId.roundTripViaFile(fixedModel, tempDir.resolve("fixed.ttl"));

        Resource reloadedRunbook = reloaded.getResource(O14BlankNodeAndFixedId.RUNBOOK_URI);
        Property titleProp = reloaded.createProperty(O14BlankNodeAndFixedId.NS + "title");

        assertFalse(reloadedRunbook.isAnon());
        assertEquals(O14BlankNodeAndFixedId.RUNBOOK_URI, reloadedRunbook.getURI());
        assertEquals(
                2,
                reloaded.listStatements(reloadedRunbook, null, (RDFNode) null).toList().size()
        );
        assertEquals("결정 장애 매뉴얼", reloadedRunbook.getProperty(titleProp).getString());
        assertTrue(fixedModel.isIsomorphicWith(reloaded));
    }
}
