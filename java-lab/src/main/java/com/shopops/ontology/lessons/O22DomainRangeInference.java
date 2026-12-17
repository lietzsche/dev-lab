package com.shopops.ontology.lessons;

import java.io.IOException;
import java.io.InputStream;

import org.apache.commons.lang3.exception.UncheckedException;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.riot.Lang;
import org.apache.jena.riot.RDFParser;
import org.apache.jena.vocabulary.RDFS;

/**
 * O2-2: 검증이 아니라 추론: domain과 range의 반전
 */
public final class O22DomainRangeInference {

    public static final String NS = "https://shopops.example/ns#";

    private O22DomainRangeInference() {
    }

    public static void run() {
        System.out.println("O2-2 검증이 아니라 추론: domain과 range의 반전 시작");
        Model tbox = ModelFactory.createDefaultModel();
        String path = "/ontology/shopops_tbox.ttl";
        try (InputStream in = O22DomainRangeInference.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalArgumentException("리소스를 찾을 수 없습니다: " + path);
            }
            RDFParser.source(in).lang(Lang.TURTLE).parse(tbox);
        } catch (IOException e) {
            throw new UncheckedException(e);
        }
        System.out.println("tbox size: " + tbox.size());
        int tboxDomainCount = tbox.listStatements(null, RDFS.domain, (RDFNode) null).toList().size();
        System.out.println("tbox domain count: " + tboxDomainCount);
        int tboxRangeCount = tbox.listStatements(null, RDFS.range, (RDFNode) null).toList().size();
        System.out.println("tbox range count: " + tboxRangeCount);
    }
}
