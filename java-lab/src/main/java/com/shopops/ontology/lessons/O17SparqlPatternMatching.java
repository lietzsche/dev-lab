package com.shopops.ontology.lessons;

import org.apache.jena.rdf.model.Model;

import com.shopops.ontology.support.Lab;

/**
 * O1-7: SPARQL은 어떻게 답을 찾나: 트리플 패턴 매칭과 결과 표
 */
public final class O17SparqlPatternMatching {

    private O17SparqlPatternMatching() {
    }

    public static void run() {
        System.out.println("O1-7 SPARQL은 어떻게 답을 찾나: 트리플 패턴 매칭과 결과 표 시작");
        Model model = Lab.loadShopOps();
        String sparql = """
            select *
            where { ?s ?p ?o . }
            # limit 10
            """;
        Lab.show(model, sparql);
        System.out.println("model size: " + model.size());

        String BY_SUBJECT = """
            PREFIX shop: <https://shopops.example/ns#>
            select ?p ?o
            where { shop:order101 ?p ?o . }
            """;
        String BY_PREDICATE = """
            PREFIX shop: <https://shopops.example/ns#>
            select ?s ?o
            where { ?s shop:ownedBy ?o . }
            """;
        String BY_OBEJCT = """
            PREFIX shop: <https://shopops.example/ns#>
            select ?s ?p
            where { ?s ?p shop:teamPay . }
            """;
        Lab.show(model, BY_SUBJECT);
        Lab.show(model, BY_PREDICATE);
        Lab.show(model, BY_OBEJCT);
    }
}
