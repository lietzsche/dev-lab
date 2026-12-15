package com.shopops.ontology.lessons;


import java.util.ArrayList;
import java.util.List;

import org.apache.jena.query.QueryExecution;
import org.apache.jena.query.QuerySolution;
import org.apache.jena.query.ResultSet;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;

/**
 * O1-5: SQL SELECT/JOIN과 비교하는 첫 그래프 질의(SPARQL 기본)
 */
public final class O15SparqlBasics {

    public static final String NS = "https://shopops.example/ns#";
    public static final String ORDER_TEAM_SPARQL = """
        PREFIX shop: <https://shopops.example/ns#>
        SELECT ?order ?team
        WHERE {
            ?order shop:usesService ?service .
            ?service shop:ownedBy ?team .
        }
        ORDER BY ?order
    """;
    public static final String TYPO_JOIN_SPARQL = """
        PREFIX shop: <https://shopops.example/ns#>
        SELECT ?order ?team
        WHERE {
            ?order shop:usesService ?service .
            ?servce shop:ownedBy ?team .
        }
        ORDER BY ?order ?team
    """;

    private O15SparqlBasics() {
    }

    public static void run() {
        System.out.println("O1-5 SQL SELECT/JOIN과 비교하는 첫 그래프 질의(SPARQL 기본) 시작");

        Model model = buildSampleModel();

        String sparql = """
                PREFIX shop: <https://shopops.example/ns#>
                SELECT ?order ?service
                WHERE {
                    ?order shop:usesService ?service .
                }
                ORDER BY ?service
                """;

        System.out.println(runOrderTeamQuery(model, sparql, "order", "service"));
        System.out.println("ORDER_TEAM_SPARQL: " + runOrderTeamQuery(model, ORDER_TEAM_SPARQL, "order", "team"));
        System.out.println("ORDER_TEAM_SPARQL size: " + runOrderTeamQuery(model, ORDER_TEAM_SPARQL, "order", "team").size());
        System.out.println("TYPO_JOIN_SPARQL: " + runOrderTeamQuery(model, TYPO_JOIN_SPARQL, "order", "team"));
        System.out.println("TYPO_JOIN_SPARQL size: " + runOrderTeamQuery(model, TYPO_JOIN_SPARQL, "order", "team").size());
    }

    public static List<String> runOrderTeamQuery(Model model, String sparql, String firstVar, String secondVar) {
        List<String> rows = new ArrayList<>();

        try (QueryExecution qe = QueryExecution.model(model).query(sparql).build()) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution row = rs.next();
                String order = model.shortForm(row.getResource(firstVar).getURI());
                String svc = model.shortForm(row.getResource(secondVar).getURI());
                rows.add(order + " -> " + svc);
            }
        }

        return rows;
    }

    public static Model buildSampleModel() {
        Model model = ModelFactory.createDefaultModel();
        model.setNsPrefix("shop", NS);

        Resource order101 = model.createResource(NS + "order/101");
        Resource order102 = model.createResource(NS + "order/102");

        Resource paymentApi = model.createResource(NS + "service/payment-api");
        Resource shippingApi = model.createResource(NS + "service/shipping-api");

        Resource paymentTeam = model.createResource(NS + "team/payment-team");
        Resource logisticsTeam = model.createResource(NS + "team/logistics-team");

        Property usesService = model.createProperty(NS + "usesService");
        Property ownedBy = model.createProperty(NS + "ownedBy");

        order101.addProperty(usesService, paymentApi);
        order102.addProperty(usesService, shippingApi);
        paymentApi.addProperty(ownedBy, paymentTeam);
        shippingApi.addProperty(ownedBy, logisticsTeam);

        return model;
    }
}
