package com.shopops.ontology.lessons;

import org.apache.jena.rdf.model.Model;

import com.shopops.ontology.support.Lab;

/**
 * O1-7: SPARQL은 어떻게 답을 찾나: 트리플 패턴 매칭과 결과 표
 */
public final class O17SparqlPatternMatching {

    public static final String BY_SUBJECT = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?p ?o
        where { shop:order101 ?p ?o . }
        """;
    public static final String BY_PREDICATE = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?s ?o
        where { ?s shop:ownedBy ?o . }
        """;
    public static final String BY_OBJECT = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?s ?p
        where { ?s ?p shop:teamPay . }
        """;

    public static final String SEGMENT_DUP = """
        PREFIX shop: <https://shopops.example/ns#>
        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
        select ?customer
        where {
            ?customer a ?type .
            ?type rdfs:subClassOf shop:Customer .
        }
        """;
    public static final String SEGMENT_DISTINCT = """
        PREFIX shop: <https://shopops.example/ns#>
        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
        select distinct ?customer
        where {
            ?customer a ?type .
            ?type rdfs:subClassOf shop:Customer .
        }
        """;

    public static final String ONLY = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?order ?date
        where { ?order shop:orderDate ?date }
        """;
    public static final String ORDER_BY = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?order ?date
        where { ?order shop:orderDate ?date }
        order by desc(?date)
        """;
    public static final String ORDER_BY_LIMIT = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?order ?date
        where { ?order shop:orderDate ?date }
        order by desc(?date)
        limit 2
        """;
    public static final String ORDER_BY_LIMIT_OFFSET = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?order ?date
        where { ?order shop:orderDate ?date }
        order by desc(?date)
        limit 2
        offset 2
        """;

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

        Lab.show(model, BY_SUBJECT);
        Lab.show(model, BY_PREDICATE);
        Lab.show(model, BY_OBJECT);

        String STEP3 = """
            PREFIX shop: <https://shopops.example/ns#>
            select *
            where {
                # ?order a shop:Order .
                # ?order shop:usesService ?service .
                # ?service shop:hasRunbook ?runbook .
                # ?order shop:contains ?product .
                ?order a shop:Order ;
                    shop:usesService ?service ;
                    shop:contains ?product .
                ?service shop:hasRunbook ?runbook .
            }
            """;
        Lab.show(model, STEP3);

        Lab.show(model, SEGMENT_DUP);
        Lab.show(model, SEGMENT_DISTINCT);

        Lab.show(model, ONLY);
        Lab.show(model, ORDER_BY);
        Lab.show(model, ORDER_BY_LIMIT);
        Lab.show(model, ORDER_BY_LIMIT_OFFSET);
    }
}
