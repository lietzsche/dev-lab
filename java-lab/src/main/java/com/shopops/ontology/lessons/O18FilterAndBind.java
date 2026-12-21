package com.shopops.ontology.lessons;

import org.apache.jena.rdf.model.Model;

import com.shopops.ontology.support.Lab;

/**
 * O1-8: 조건 걸기: FILTER와 값의 타입, BIND
 */
public final class O18FilterAndBind {
    public static final String AMOUNT = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?s ?o
        where {
            ?s shop:amount ?o .
            FILTER(?o >= 100000)
        }
        """;
    public static final String DATE = """
        PREFIX shop: <https://shopops.example/ns#>
        PREFIX xsd: <http://www.w3.org/2001/XMLSchema#>
        select ?s ?o
        where {
            ?s shop:orderDate ?o .
            FILTER(?o >= "2026-12-01"^^xsd:date)
        }
        """;
    public static final String BOTH = """
        PREFIX shop: <https://shopops.example/ns#>
        PREFIX xsd: <http://www.w3.org/2001/XMLSchema#>
        select ?s ?amount ?date
        where {
            ?s shop:amount ?amount .
            ?s shop:orderDate ?date .
            FILTER(?amount >= 100000 && ?date >= "2026-12-01"^^xsd:date)
        }
        """;

    private O18FilterAndBind() {
    }

    public static void run() {
        System.out.println("O1-8 조건 걸기: FILTER와 값의 타입, BIND 시작");

        Model model = Lab.loadShopOps();

        Lab.show(model, AMOUNT);
        Lab.show(model, DATE);
        Lab.show(model, BOTH);
    }
}
