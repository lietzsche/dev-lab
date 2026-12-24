package com.shopops.ontology.lessons;

import org.apache.jena.rdf.model.Model;

import com.shopops.ontology.support.Lab;

/**
 * O1-10: 경로 연산자 · ASK/CONSTRUCT · 추론 그래프 질의
 */
public final class O110PathAskConstruct {

    public static final String ORDER_TEAM_PATH = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?order ?team
        where {
            ?order shop:usesService/shop:ownedBy ?team .
        }
        order by ?order
        """;
    public static final String TEAM_SERVICE_REVERSE = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?team ?service
        where {
            ?team ^shop:ownedBy ?service .
        }
        order by ?team ?service
        """;
    public static final String DEPENDS_STAR = """
        PREFIX shop: <https://shopops.example/ns#>
        select distinct ?target
        where {
            shop:paymentApi shop:dependsOn* ?target .
        }
        order by ?target
        """;
    public static final String DEPENDS_PLUS = """
        PREFIX shop: <https://shopops.example/ns#>
        select distinct ?target
        where {
            shop:paymentApi shop:dependsOn+ ?target .
        }
        order by ?target
        """;
    public static final String RUNBOOK_OR_TIER = """
        PREFIX shop: <https://shopops.example/ns#>
        select ?service ?value
        where {
            ?service shop:hasRunbook|shop:hasTier ?value .
        }
        order by ?service ?value
        """;

    private O110PathAskConstruct() {
    }

    public static void run() {
        System.out.println("O1-10 경로 연산자 · ASK/CONSTRUCT · 추론 그래프 질의 시작");

        Model model = Lab.loadShopOps();

        // 스텝 1: / · ^ · * · | 경로 연산자
        Lab.show(model, ORDER_TEAM_PATH);
        Lab.show(model, TEAM_SERVICE_REVERSE);
        Lab.show(model, DEPENDS_STAR);
        Lab.show(model, DEPENDS_PLUS);
        Lab.show(model, RUNBOOK_OR_TIER);

        // 스텝 2: ASK(boolean) · CONSTRUCT(Model)
        // 스텝 3: 원본 모델 vs RDFS 추론 모델 질의 비교
        // 스텝 4: 문자열 이어 붙이기 실패 → ParameterizedSparqlString 복구
    }
}
