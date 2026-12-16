package com.shopops.ontology.lessons;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.lang3.exception.UncheckedException;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.riot.Lang;
import org.apache.jena.riot.RDFParser;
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
}
