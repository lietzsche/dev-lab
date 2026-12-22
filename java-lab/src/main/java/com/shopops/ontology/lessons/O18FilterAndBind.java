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

    public static final String LABEL_ALL = """
        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
        select ?x ?name
        where {
            ?x rdfs:label ?name .
        }
        """;
    public static final String LABEL_KO = """
        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
        select ?x ?name
        where {
            ?x rdfs:label ?name .
            FILTER(lang(?name) = "ko")
        }
        """;
    public static final String LABEL_API = """
        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
        select ?x ?name
        where {
            ?x rdfs:label ?name .
            FILTER(CONTAINS(?name, "API"))
        }
        """;
    public static final String IRI_RAW = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?x ?team
        where {
            ?x shop:ownedBy ?team .
            FILTER(CONTAINS(?x, "Api"))
        }
        """;
    public static final String IRI_STR = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?x ?team
        where {
            ?x shop:ownedBy ?team .
            FILTER(CONTAINS(STR(?x), "Api"))
        }
        """;

    public static final String GRADE = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?order ?amount ?grade
        where {
            ?order shop:amount ?amount .
            BIND(IF(?amount >= 100000, "고액", "일반") AS ?grade)
        }
        """;
    public static final String GRADE_HIGH = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?order ?amount ?grade
        where {
            ?order shop:amount ?amount .
            BIND(IF(?amount >= 100000, "고액", "일반") AS ?grade)
            FILTER(?grade = "고액")
        }
        """;

    public static final String LOW_RAW = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?order ?amount
        where {
            ?order shop:amount ?amount .
            FILTER(?amount < 100000)
        }
        """;
    public static final String TYPE_CHECK = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?order ?amount ?type
        where {
            ?order shop:amount ?amount .
            BIND(datatype(?amount) AS ?type)
        }
        """;
    public static final String LOW_CAST = """
        PREFIX shop: <https://shopops.example/ns#>
        PREFIX xsd: <http://www.w3.org/2001/XMLSchema#>
        select ?order ?amount
        where {
            ?order shop:amount ?amount .
            FILTER(xsd:integer(?amount) < 100000)
        }
        """;

    private O18FilterAndBind() {
    }

    public static void run() {
        System.out.println("O1-8 조건 걸기: FILTER와 값의 타입, BIND 시작");

        Model model = Lab.loadShopOps();

        // Lab.show(model, AMOUNT);
        // Lab.show(model, DATE);
        // Lab.show(model, BOTH);

        // Lab.show(model, LABEL_ALL);
        // Lab.show(model, LABEL_KO);
        // Lab.show(model, LABEL_API);
        // Lab.show(model, IRI_RAW);
        // Lab.show(model, IRI_STR);

        Lab.show(model, GRADE);
        // Lab.show(model, GRADE_HIGH);

        Lab.show(model, LOW_RAW);
        Lab.show(model, TYPE_CHECK);
        // Lab.show(model, LOW_CAST);
    }
}
