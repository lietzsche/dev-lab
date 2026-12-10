package com.shopops.ontology.lessons;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * O0-1: 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 (Java 직접 구현).
 */
public final class O01JsonVsTriple {

    private O01JsonVsTriple() {
    }

    public static void run() {
        System.out.println();
        System.out.println("O0-1 내가 아는 JSON·DB 테이블과 온톨로지의 첫 만남 시작");
        Set<Triple> facts = Set.of(
                new Triple ("김민수", Relation.주문했다, "주문-101"),
                new Triple ("주문-101", Relation.포함한다, "노트북"),
                new Triple ("주문-101", Relation.결제서비스, "결제API"),
                new Triple ("결제API", Relation.담당팀, "결제팀"),
                new Triple ("결제API", Relation.의존한다, "주문집계파이프라인"),
                new Triple ("주문집계파이프라인", Relation.담당팀, "데이터팀")
        );
        List<String> targets = new ArrayList<>();
        targets =findTargets(facts, "주문-101", Relation.결제서비스);
        System.out.println("1: " + targets);
        targets =findTargets(facts, "결제API", Relation.담당팀);
        System.out.println("2: " + targets);

        targets = findTwoHopTargets(facts, "주문-101", Relation.결제서비스, Relation.담당팀);
        System.out.println("3: " + targets);
        targets = findTwoHopTargets(facts, "결제API", Relation.의존한다, Relation.담당팀);
        System.out.println("4: " + targets);

        System.out.println("오타조회: " + findTargets(facts, "주문-101", Relation.결제서비스));
    }

    public enum Relation {
        주문했다, 포함한다, 결제서비스, 담당팀, 의존한다
    }

    public record Triple(String subject, Relation relation, String object) {}

    public static List<String> findTargets(Set<Triple> facts, String subject, Relation relation) {
        return facts.stream()
                .filter(fact -> fact.subject.equals(subject) && fact.relation.equals(relation))
                .map(Triple::object)
                .sorted()
                .collect(Collectors.toList());
    }

    public static List<String> findTwoHopTargets(
        Set<Triple> facts, String startSubject, Relation firstRelation, Relation secondRelation
    ) {
        return findTargets(facts, startSubject, firstRelation).stream()
                .flatMap(mid -> findTargets(facts, mid, secondRelation).stream())
                .distinct()
                .sorted()
                .toList();
    }
}
