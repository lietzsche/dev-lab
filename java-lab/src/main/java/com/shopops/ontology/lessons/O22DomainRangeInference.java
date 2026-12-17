package com.shopops.ontology.lessons;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.apache.commons.lang3.exception.UncheckedException;
import org.apache.jena.rdf.model.InfModel;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.riot.Lang;
import org.apache.jena.riot.RDFParser;
import org.apache.jena.vocabulary.RDF;
import org.apache.jena.vocabulary.RDFS;

/**
 * O2-2: 검증이 아니라 추론: domain과 range의 반전
 */
public final class O22DomainRangeInference {

    public static final String NS = "https://shopops.example/ns#";

    private O22DomainRangeInference() {
    }

    public static void run() {
        System.out.println("O2-2 검증이 아니라 추론: domain과 range의 반전 시작");
        Model tbox = ModelFactory.createDefaultModel();
        String path = "/ontology/shopops_tbox.ttl";
        try (InputStream in = O22DomainRangeInference.class.getResourceAsStream(path)) {
            if (in == null) {
                throw new IllegalArgumentException("리소스를 찾을 수 없습니다: " + path);
            }
            RDFParser.source(in).lang(Lang.TURTLE).parse(tbox);
        } catch (IOException e) {
            throw new UncheckedException(e);
        }
        System.out.println("tbox size: " + tbox.size());
        int tboxDomainCount = tbox.listStatements(null, RDFS.domain, (RDFNode) null).toList().size();
        System.out.println("tbox domain count: " + tboxDomainCount);
        int tboxRangeCount = tbox.listStatements(null, RDFS.range, (RDFNode) null).toList().size();
        System.out.println("tbox range count: " + tboxRangeCount);

        Model abox = O21MultiClassification.loadTurtleResource("/ontology/shopops_abox.ttl");
        abox.getResource(NS + "teamPay")
            .addProperty(
                abox.createProperty(NS + "dependsOn"),
                abox.getResource(NS + "ordersPipe")
            );
        InfModel inf = ModelFactory.createRDFSModel(tbox, abox);
        System.out.printf("추론전: %s, 추론후: %s\n", findShopTypes(abox, NS + "minsu"), findShopTypes(inf, NS + "minsu"));
        System.out.printf("추론전: %s, 추론후: %s\n", findShopTypes(abox, NS + "teamPay"), findShopTypes(inf, NS + "teamPay"));

        String pipelineAbox = """
            @prefix shop: <https://shopops.example/ns#> .
            shop:ordersPipe a shop:DataPipeline ;
                shop:ownedBy shop:teamPay .
            """;
        String narrowTboxTurtle = """
            @prefix shop: <https://shopops.example/ns#> .
            @prefix rdfs: <http://www.w3.org/2000/01/rdf-schema#> .
            @prefix owl: <http://www.w3.org/2002/07/owl#> .

            shop:Service rdfs:subClassOf shop:Asset .
            shop:DataPipeline rdfs:subClassOf shop:Asset .
            shop:ownedBy a owl:ObjectProperty ;
                rdfs:domain shop:Service ;
                rdfs:range shop:OwnerTeam .
            """;
        Model narrowTbox = ModelFactory.createDefaultModel();
        RDFParser.fromString(narrowTboxTurtle, Lang.TURTLE).parse(narrowTbox);
        System.out.println("실패(좁은 domain): " + inferTypesForTurtle(narrowTbox, pipelineAbox, NS + "ordersPipe"));
        System.out.println("복구(Asset domain): " + inferTypesForTurtle(tbox, pipelineAbox, NS + "ordersPipe"));
    }

    public static List<String> findShopTypes(Model model, String entityUri) {
        Resource entity = model.getResource(entityUri);
        return model.listStatements(entity, RDF.type, (RDFNode) null)
                                                                .toList().stream()
                                                                .map(stat -> stat.getObject().asResource().getURI())
                                                                .filter(uri -> uri != null && uri.startsWith(NS))
                                                                .map(model::shortForm)
                                                                .sorted()
                                                                .toList();
    }

    public static List<String> inferTypesForTurtle(Model tbox, String aboxTurtle, String entityUri) {
        Model abox = ModelFactory.createDefaultModel();
        RDFParser.fromString(aboxTurtle, Lang.TURTLE).lang(Lang.TURTLE).parse(abox);
        InfModel inf = ModelFactory.createRDFSModel(tbox, abox);
        return findShopTypes(inf, entityUri);
    }
}
