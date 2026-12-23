package com.shopops.ontology.lessons;

import org.apache.jena.rdf.model.Model;

import com.shopops.ontology.support.Lab;

/**
 * O1-9: 묶고, 합치고, 없는 것 찾기: 집계 · UNION · 부정
 */
public final class O19AggregateUnionNegation {

    public static final String SERVICE_COUNT = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?team (count(?service) AS ?count)
        where {
            ?service shop:ownedBy ?team .
        }
        group by ?team
        order by desc(?count)
        """;

    public static final String CUSTOMER_TOTAL = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?customer (sum(?amount) as ?total)
        where {
            ?order shop:orderedBy ?customer ;
                    shop:amount ?amount .
        }
        group by ?customer
        """;
    public static final String SERVICE_COUNT_HAVING = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?team (count(?service) AS ?count)
        where {
            ?service shop:ownedBy ?team .
        }
        group by ?team
        having (count(?service) >= 2)
        order by desc(?count)
        """;

    public static final String ASSET_UNION = """
        PREFIX shop: <https://shopops.example/ns#>
        select distinct ?asset
        where {
             { ?asset a shop:Service . }
             UNION
             { ?asset a shop:DataPipeline . }
        }
        order by ?asset
        """;
    public static final String CUSTOMER_VALUES = """
        PREFIX shop: <https://shopops.example/ns#>
        PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#>
        select ?customer ?name
        where {
            values ?customer { shop:minsu shop:jisoo }
            ?customer rdfs:label ?name .
        }
        """;

    public static final String NO_RUNBOOK_NOT_EXISTS = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?service
        where {
            ?service a shop:Service .
            filter not exists { ?service shop:hasRunbook ?r . }
        }
        """;
    public static final String NO_RUNBOOK_MINUS = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?service
        where {
            ?service a shop:Service .
            minus { ?service shop:hasRunbook ?r }
        }
        """;
    public static final String NO_RUNBOOK_OPTIONAL = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?service ?runbook
        where {
            ?service a shop:Service .
            optional { ?service shop:hasRunbook ?runbook . }
            filter(!bound(?runbook))
        }
        """;

    public static final String RUNBOOK_COUNT_WRONG = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?service (count(*) as ?count)
        where {
            ?service a shop:Service .
            optional { ?service shop:hasRunbook ?runbook . }
        }
        group by ?service
        order by ?service
        """;
    public static final String RUNBOOK_COUNT_GROUP_MIX_ERROR = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?service ?team (count(?runbook) as ?count)
        where {
            ?service a shop:Service ;
                    shop:ownedBy ?team .
            optional { ?service shop:hasRunbook ?runbook . }
        }
        group by ?service
        """;
    public static final String RUNBOOK_COUNT_GROUP_MIX_FIXED = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?service ?team (count(?runbook) as ?count)
        where {
            ?service a shop:Service ;
                    shop:ownedBy ?team
            optional { ?service shop:hasRunbook ?runbook . }
        }
        group by ?service ?team
        """;

    private O19AggregateUnionNegation() {
    }

    public static void run() {
        System.out.println("O1-9 묶고, 합치고, 없는 것 찾기: 집계 · UNION · 부정 시작");

        Model model = Lab.loadShopOps();

        // 스텝 1: 팀별 서비스 수, 고객별 주문 합계 (GROUP BY · COUNT · SUM · HAVING)
        Lab.show(model, SERVICE_COUNT);
        Lab.show(model, CUSTOMER_TOTAL);
        Lab.show(model, SERVICE_COUNT_HAVING);

        // 스텝 2: UNION · VALUES
        Lab.show(model, ASSET_UNION);
        Lab.show(model, CUSTOMER_VALUES);

        // 스텝 3: FILTER NOT EXISTS · MINUS · OPTIONAL + !BOUND
        Lab.show(model, NO_RUNBOOK_NOT_EXISTS);
        Lab.show(model, NO_RUNBOOK_MINUS);
        Lab.show(model, NO_RUNBOOK_OPTIONAL);

        // 스텝 4: COUNT(*) vs COUNT(?var), 그룹 밖 변수 오류 재현·복구
        Lab.show(model, RUNBOOK_COUNT_WRONG);
        // Lab.show(model, RUNBOOK_COUNT_GROUP_MIX_ERROR);
        Lab.show(model, RUNBOOK_COUNT_GROUP_MIX_FIXED);
    }
}
