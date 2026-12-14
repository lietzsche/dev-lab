package com.shopops.ontology.lessons;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.jena.rdf.model.AnonId;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.riot.RDFDataMgr;
import org.apache.jena.riot.RDFFormat;
import org.apache.jena.riot.RDFParser;

/**
 * O1-4: 이름 없는 임시 노드(Blank Node)의 함정과 고정 ID
 */
public final class O14BlankNodeAndFixedId {

    public static final String NS = "https://shopops.example/ns#";
    public static final String RUNBOOK_URI = NS + "runbook/payment-api";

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


        AnonId beforeId = anonRunbook.getId();
        Path tempFile = null;
        try {
            tempFile = Files.createTempFile("shopops-bnode-", ".ttl");
            try {
                try(OutputStream out = Files.newOutputStream(tempFile)) {
                    RDFDataMgr.write(out, model, RDFFormat.TURTLE);
                }
                Model reloaded = ModelFactory.createDefaultModel();
                RDFParser.source(tempFile).parse(reloaded);

                Resource reloadedApi = reloaded.getResource(NS + "service/payment-api");
                AnonId afterId = reloadedApi.getPropertyResourceValue(hasRunbook).getId();

                int foundByOldId = reloaded.listStatements(reloaded.createResource(beforeId), null, (RDFNode) null).toList().size();

                System.out.println("before id equals after id: " + beforeId.equals(afterId));
                System.out.println("found by old id: " + foundByOldId);
            } finally {
                Files.deleteIfExists(tempFile);
            }
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }


        Path tempFileForFixed = null;
        try {
            tempFileForFixed = Files.createTempFile("shopops-fixed-", ".ttl");
            try {
                Model fixedIdModel = buildFixedIdModel();
                Model reloadedFixedIdModel = roundTripViaFile(fixedIdModel, tempFileForFixed);
                Resource reloadedRunbook = reloadedFixedIdModel.getResource(RUNBOOK_URI);
                System.out.println("reloaded runbook is anon: " + reloadedRunbook.isAnon());
                System.out.println("reloaded list statements size: " + reloadedFixedIdModel.listStatements(reloadedRunbook, null, (RDFNode) null).toList().size());
                System.out.println("reloaded runbook title: " + reloadedRunbook.getProperty(reloadedFixedIdModel.createProperty(NS + "title")).getString());
            } finally {
                Files.deleteIfExists(tempFileForFixed);
            }
        } catch (IOException e) {
            System.err.println("io error: " + e.getMessage());
        }
    }

    public static Model buildFixedIdModel() {
        Model model = ModelFactory.createDefaultModel();
        model.setNsPrefix("shop", NS);
        Resource paymentApi = model.createResource(NS + "service/payment-api");
        Resource fixedRunbook = model.createResource(RUNBOOK_URI);
        fixedRunbook.addProperty(model.createProperty(NS + "title"), model.createLiteral("결정 장애 매뉴얼"));
        fixedRunbook.addProperty(model.createProperty(NS + "url"), model.createResource("https://wiki.shopops.example/payment"));
        paymentApi.addProperty(model.createProperty(NS + "hasRunbook"), fixedRunbook);
        return model;
    }

    public static Model roundTripViaFile(Model source, Path file) throws IOException {
        try (OutputStream out = Files.newOutputStream(file)) {
            RDFDataMgr.write(out, source, RDFFormat.TURTLE);
        }
        Model reloaded = ModelFactory.createDefaultModel();
        RDFParser.source(file).parse(reloaded);
        return reloaded;
    }
}
