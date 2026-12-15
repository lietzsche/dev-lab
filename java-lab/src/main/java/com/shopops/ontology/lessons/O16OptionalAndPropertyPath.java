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
 * O1-6: 누락을 막는 OPTIONAL과 다중 홉 경로(+)
 */
public final class O16OptionalAndPropertyPath {

    public static final String NS = "https://shopops.example/ns#";
    public static final String  REQUIRED_RUNBOOK_SPARQL = """
        PREFIX shop: <https://shopops.example/ns#>
        SELECT ?service ?team ?runbook
        WHERE {
            ?service shop:ownedBy ?team .
            ?service shop:hasRunbook ?runbook .
        }
        ORDER BY ?service
        """;
    public static final String  OPTIONAL_RUNBOOK_SPARQL = """
        PREFIX shop: <https://shopops.example/ns#>
        SELECT ?service ?team ?runbook
        WHERE {
            ?service shop:ownedBy ?team .
            OPTIONAL { ?service shop:hasRunbook ?runbook . }
        }
        ORDER BY ?service
        """;

    private O16OptionalAndPropertyPath() {
    }

    public static void run() {
        System.out.println("O1-6 누락을 막는 OPTIONAL과 다중 홉 경로(+) 시작");
        Model model = buildSampleModel();
        List<String> requiredResult = queryServiceRunbooks(model, REQUIRED_RUNBOOK_SPARQL);
        System.out.println("required result: " + requiredResult);
        List<String> optionalResult = queryServiceRunbooks(model, OPTIONAL_RUNBOOK_SPARQL);
        System.out.println("optional result: " + optionalResult);
        List<String> threeResult = findAllDependoncies(model, NS + "order/101");
        System.out.println("threeResult: " + threeResult);
        List<String> twoResult = findAllDependoncies(model, NS + "service/payment-api");
        System.out.println("twoResult: " + twoResult);
    }

    public static Model buildSampleModel() {
        Model model = ModelFactory.createDefaultModel();
        model.setNsPrefix("shop", NS);

        Resource paymentApi = model.createResource(NS + "service/payment-api");
        Resource shippingApi = model.createResource(NS + "service/shipping-api");
        Resource paymentTeam = model.createResource(NS + "team/payment-team");
        Resource logisticsTeam = model.createResource(NS + "team/logistics-team");
        Resource runbookPaymentApi = model.createResource(NS + "runbook/payment-api");

        Resource order101 = model.createResource(NS + "order/101");
        Resource billingApi = model.createResource(NS + "service/billing-api");
        Resource orderPipeline = model.createResource(NS + "pipeline/order-pipeline");

        Property ownedBy = model.createProperty(NS + "ownedBy");
        Property hasRunbook = model.createProperty(NS + "hasRunbook");

        Property dependsOn = model.createProperty(NS + "dependsOn");

        paymentApi.addProperty(ownedBy, paymentTeam);
        paymentApi.addProperty(hasRunbook, runbookPaymentApi);
        shippingApi.addProperty(ownedBy, logisticsTeam);

        order101.addProperty(dependsOn, paymentApi);
        paymentApi.addProperty(dependsOn, billingApi);
        billingApi.addProperty(dependsOn, orderPipeline);

        return model;
    }

    public static List<String> queryServiceRunbooks(Model model, String sparql) {
        List<String> rows = new ArrayList<>();

        try(QueryExecution qe = QueryExecution.model(model).query(sparql).build()) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution row = rs.next();
                String svc = model.shortForm(row.getResource("service").getURI());
                String team = model.shortForm(row.getResource("team").getURI());
                String runbook = model.shortForm(row.getResource("runbook") != null ? row.getResource("runbook").getURI() : "NONE");
                rows.add(svc + " -> " + team + " -> " + runbook);
            }
        }

        return rows;
    }

    public static List<String> findAllDependoncies(Model model, String startUri) {
        String sparql = """
            PREFIX shop: <https://shopops.example/ns#>
            SELECT DISTINCT ?target
            WHERE {
                <%s> shop:dependsOn+ ?target .
            }
            ORDER BY ?target
            """.formatted(startUri);

        List<String> targets = new ArrayList<>();
        try(QueryExecution qe = QueryExecution.model(model).query(sparql).build()) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution row = rs.next();
                targets.add(model.shortForm(row.getResource("target").getURI()));
            }
        }

        return targets;
    }
}
