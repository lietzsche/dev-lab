package com.shopops.ontology.support;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.jena.query.QueryExecution;
import org.apache.jena.query.QuerySolution;
import org.apache.jena.query.ResultSet;
import org.apache.jena.query.ResultSetFormatter;
import org.apache.jena.query.ResultSetRewindable;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.riot.Lang;
import org.apache.jena.riot.RDFParser;
import org.apache.jena.shared.PrefixMapping;
import org.apache.jena.sparql.core.Prologue;
import org.apache.jena.vocabulary.RDF;

/**
 * 반복되는 Jena 배관 코드를 모은 공용 헬퍼 (AI가 준비).
 *
 * <p>학습자가 이미 직접 써 본 API만 감싼다.
 * <ul>
 *   <li>{@link #load}: O1-3·O2-1의 {@code RDFParser}로 .ttl 리소스 읽기</li>
 *   <li>{@link #show}·{@link #rows}: O1-5의 {@code QueryExecution}으로 SELECT 실행</li>
 * </ul>
 */
public final class Lab {

    public static final String NS = "https://shopops.example/ns#";

    /** docker compose의 Fuseki(3030)가 읽는 파일과 같은 묶음. */
    public static final String[] SHOPOPS_FILES = {
        "/ontology/shopops_tbox.ttl",
        "/ontology/shopops_abox.ttl",
        "/ontology/shopops_sparql.ttl",
    };

    private Lab() {
    }

    /** 클래스패스의 .ttl 리소스들을 한 Model로 읽는다. 접두어(prefix)도 함께 기억한다. */
    public static Model load(String... resourcePaths) {
        Model model = ModelFactory.createDefaultModel();
        for (String path : resourcePaths) {
            try (InputStream in = Lab.class.getResourceAsStream(path)) {
                if (in == null) {
                    throw new IllegalArgumentException("리소스를 찾을 수 없습니다: " + path);
                }
                RDFParser.source(in).lang(Lang.TURTLE).parse(model);
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        return model;
    }

    /** ShopOps 전체 그래프 (TBox + ABox + SPARQL 실습 데이터). Fuseki 3030과 같은 데이터. */
    public static Model loadShopOps() {
        return load(SHOPOPS_FILES);
    }

    /** SELECT 결과를 표로 출력하고 행 수를 함께 보여 준다. IRI는 shop: 같은 짧은 이름으로 보인다. */
    public static void show(Model model, String sparql) {
        try (QueryExecution qe = QueryExecution.model(model).query(sparql).build()) {
            ResultSetRewindable rs = qe.execSelect().rewindable();
            // 표를 문자열로 만든 뒤 println으로 출력한다.
            // (ResultSetFormatter.out은 UTF-8 바이트를 직접 써서 Windows 기본 터미널(MS949)에서 한글이 깨진다)
            String table = ResultSetFormatter.asText(rs, new Prologue(displayPrefixes(model)));
            System.out.print(table);
            rs.reset();
            System.out.println("행 수: " + rs.size());
        }
    }

    /** 출력용 접두어: 데이터 파일의 접두어 + rdf: (Turtle의 a = rdf:type). 원본 model은 건드리지 않는다. */
    private static PrefixMapping displayPrefixes(Model model) {
        PrefixMapping prefixes = PrefixMapping.Factory.create().setNsPrefixes(model);
        if (prefixes.getNsPrefixURI("rdf") == null) {
            prefixes.setNsPrefix("rdf", RDF.getURI());
        }
        return prefixes;
    }

    /**
     * SELECT 결과를 "변수 → 값" 행 목록으로 돌려준다 (테스트·비교용).
     * IRI는 짧은 이름(shop:order101), 값(Literal)은 글자 그대로("114000"), 빈 값은 키가 없다.
     */
    public static List<Map<String, String>> rows(Model model, String sparql) {
        List<Map<String, String>> result = new ArrayList<>();
        try (QueryExecution qe = QueryExecution.model(model).query(sparql).build()) {
            ResultSet rs = qe.execSelect();
            while (rs.hasNext()) {
                QuerySolution solution = rs.next();
                Map<String, String> row = new LinkedHashMap<>();
                Iterator<String> vars = solution.varNames();
                while (vars.hasNext()) {
                    String var = vars.next();
                    row.put(var, text(model, solution.get(var)));
                }
                result.add(row);
            }
        }
        return result;
    }

    private static String text(Model model, RDFNode node) {
        if (node.isURIResource()) {
            return model.shortForm(node.asResource().getURI());
        }
        if (node.isLiteral()) {
            return node.asLiteral().getLexicalForm();
        }
        return "_:" + node.asResource().getId();
    }
}
