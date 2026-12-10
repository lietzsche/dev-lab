package com.shopops.ontology.lessons;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * O0-2: 설계도(클래스/테이블) vs 실제 데이터(인스턴스/행) — TBox와 ABox 분리 (Java 직접 구현).
 */
public final class O02SchemaVsData {

    private O02SchemaVsData() {
    }

    public static void run() {
        System.out.println();
        System.out.println("O0-2 설계도(TBox) vs 실제 데이터(ABox) 시작");

        Set<Triple> tbox = Set.of(
            new Triple("VIP고객", SchemaRelation.SUBCLASS_OF, "고객"),
            new Triple("새벽배송주문", SchemaRelation.SUBCLASS_OF, "주문"),
            new Triple("결제서비스", SchemaRelation.SUBCLASS_OF, "서비스"),
            new Triple("VVIP고객", SchemaRelation.SUBCLASS_OF, "VIP고객"),
            new Triple("고객", SchemaRelation.SUBCLASS_OF, "사용자")
        );

        Set<Triple> abox = Set.of(
            new Triple("김민수", SchemaRelation.IS_A, "VIP고객"),
            new Triple("주문-101", SchemaRelation.IS_A, "새벽배송주문"),
            new Triple("결제API", SchemaRelation.IS_A, "결제서비스"),
            new Triple("박지성", SchemaRelation.IS_A, "VVIP고객")
        );

        System.out.println("(findTypesWithParent) 김민수: " + findTypesWithParent(tbox, abox, "김민수"));
        System.out.println("(findTypesWithParent) 주문-101: " + findTypesWithParent(tbox, abox, "주문-101"));
        System.out.println("(findTypesWithParent) 결제API: " + findTypesWithParent(tbox, abox, "결제API"));

        System.out.println("(findAllTypes) 김민수: " + findAllTypes(tbox, abox, "김민수"));
        System.out.println("(findAllTypes) 박지성: " + findAllTypes(tbox, abox, "박지성"));
        System.out.println("(findAllTypes) 주문-101: " + findAllTypes(tbox, abox, "주문-101"));
        System.out.println("(findAllTypes) 결제API: " + findAllTypes(tbox, abox, "결제API"));

        Set<Triple> mixed = new HashSet<>();
        mixed.addAll(tbox);
        mixed.addAll(abox);
        mixed.clear();
        mixed.add(new Triple("이영희", SchemaRelation.IS_A, "VVIP고객"));
        System.out.println("(findAllTypes[mixed]) 이영희: " + findAllTypes(mixed, mixed, "이영희"));

        O02SchemaVsData.OntologyStore store = new O02SchemaVsData.OntologyStore(tbox, abox);
        store.replaceData(Set.of(new Triple("이영희", SchemaRelation.IS_A, "VVIP고객")));
        System.out.println("(OntologyStore.findAllTypes) 이영희: " + store.findAllTypes("이영희"));
    }

    public static class OntologyStore {
        public Set<Triple> tbox;
        public Set<Triple> abox;
        public OntologyStore(Set<Triple> tbox, Set<Triple> abox) {
            this.tbox = Set.copyOf(tbox);
            this.abox = new HashSet<>(abox);
        }
        public void replaceData(Set<Triple> newAbox) {
            abox.clear();
            abox.addAll(newAbox);
        }
        public List<String> findAllTypes(String entity) {
            return O02SchemaVsData.findAllTypes(tbox, abox, entity);
        }
    }

    public enum SchemaRelation { SUBCLASS_OF, IS_A }

    public record Triple(String subject, SchemaRelation relation, String object) {}

    public static List<String> findTypesWithParent(Set<Triple> tbox, Set<Triple> abox, String entity) {
        return abox.stream()
                    .filter(a -> a.subject.equals(entity) && a.relation.equals(SchemaRelation.IS_A))
                    .flatMap(o -> tbox.stream()
                                        .filter(t -> t.subject.equals(o.object) && t.relation.equals(SchemaRelation.SUBCLASS_OF)))
                    .map(Triple::object)
                    .distinct()
                    .collect(Collectors.toList());
    }

    public static List<String> findAllTypes(Set<Triple> tbox, Set<Triple> abox, String entity) {
        Set<String> result = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>();

        List<String> types = abox.stream()
            .filter(a -> a.subject.equals(entity) && a.relation.equals(SchemaRelation.IS_A))
            .map(Triple::object)
            .collect(Collectors.toList());
        queue.addAll(types);
        result.addAll(types);
        while (!queue.isEmpty()) {
            String parent = queue.poll();
            tbox.stream()
                .filter(t -> t.subject.equals(parent) && t.relation.equals(SchemaRelation.SUBCLASS_OF))
                .map(Triple::object)
                .forEach(o -> {
                    if (result.add(o)) {
                        queue.add(o);
                    }
                });
        }
        return result.stream().sorted().toList();
    }
}
