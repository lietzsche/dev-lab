package com.shopops.ontology.lessons;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.exception.UncheckedException;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.riot.Lang;
import org.apache.jena.riot.RDFParser;
import org.apache.jena.vocabulary.RDF;
import org.apache.jena.vocabulary.RDFS;

/**
 * O2-1: Java/TS 상속과 다른 "다중 분류" 계층
 */
public final class O21MultiClassification {

    public static final String NS = "https://shopops.example/ns#";

    private O21MultiClassification() {
    }

    public static void run() {
        System.out.println("O2-1 Java/TS 상속과 다른 다중 분류 계층 시작");
        Model tbox = loadTurtleResource("/ontology/shopops_tbox.ttl");
        System.out.println("tbox size: " + tbox.size());
        List<String> subClasses = tbox
                                    .listStatements(null, RDFS.subClassOf, (RDFNode) null)
                                        .toList().stream()
                                            .map(stat -> tbox.shortForm(stat.getSubject().getURI()) + "sub class of " + tbox.shortForm(stat.getResource().getURI()))
                                            .collect(Collectors.toList());
        System.out.println("tbox sub classes: " + subClasses);

        Model abox = loadTurtleResource("/ontology/shopops_abox.ttl");
        Model combined = ModelFactory.createUnion(tbox, abox);
        System.out.println("tbox size: " + tbox.size());
        System.out.println("abox size: " + abox.size());
        System.out.println("combined size: " + combined.size());
        List<String> findedByMinsu = findDirectTypes(combined, NS + "minsu");
        System.out.println("findedByMinsu: " + findedByMinsu);
        List<String> findedByPaymentApi = findDirectTypes(combined, NS + "paymentApi");
        System.out.println("findedByPaymentApi: " + findedByPaymentApi);
    }

    public static Model loadTurtleResource(String resourcePath) {
        Model model = ModelFactory.createDefaultModel();
        try(InputStream in = O21MultiClassification.class.getResourceAsStream(resourcePath)) {
            if (in == null) {
                throw new IllegalArgumentException("리소스를 찾을 수 없습니다: " + resourcePath);
            }
            RDFParser.source(in).lang(Lang.TURTLE).parse(model);
        } catch (IOException e) {
            throw new UncheckedException(e);
        }
        return model;
    }

    public static List<String> findDirectTypes(Model model, String entityUri) {
        Resource entity = model.getResource(entityUri);
        return model.listStatements(entity, RDF.type, (RDFNode) null)
                .toList().stream()
                .map(stat -> model.shortForm(stat.getObject().asResource().getURI()))
                .sorted()
                .toList();
    }
}
