package com.shopops.ontology.lessons;

import org.apache.jena.rdf.model.Model;

import com.shopops.ontology.support.Lab;

/**
 * O1-9: 묶고, 합치고, 없는 것 찾기: 집계 · UNION · 부정
 */
public final class O19AggregateUnionNegation {

    private O19AggregateUnionNegation() {
    }

    public static void run() {
        System.out.println("O1-9 묶고, 합치고, 없는 것 찾기: 집계 · UNION · 부정 시작");

        Model model = Lab.loadShopOps();

        // 스텝 1: 팀별 서비스 수, 고객별 주문 합계 (GROUP BY · COUNT · SUM · HAVING)
        // 스텝 2: UNION · VALUES
        // 스텝 3: FILTER NOT EXISTS · MINUS · OPTIONAL + !BOUND
        // 스텝 4: COUNT(*) vs COUNT(?var), 그룹 밖 변수 오류 재현·복구
    }
}
