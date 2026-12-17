package com.shopops.ontology;

import com.shopops.ontology.lessons.O21MultiClassification;
import com.shopops.ontology.lessons.O22DomainRangeInference;
import org.apache.jena.rdf.model.InfModel;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.riot.Lang;
import org.apache.jena.riot.RDFParser;
import org.apache.jena.vocabulary.RDFS;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class O22DomainRangeInferenceTest {

    @Test
    void tboxDeclaresDomainAndRangeAndInfersTeamAsServiceWhenMislinked() {
        Model tbox = O21MultiClassification.loadTurtleResource("/ontology/shopops_tbox.ttl");
        Model abox = O21MultiClassification.loadTurtleResource("/ontology/shopops_abox.ttl");

        assertTrue(tbox.listStatements(null, RDFS.domain, (RDFNode) null).toList().size() >= 3);
        assertTrue(tbox.listStatements(null, RDFS.range, (RDFNode) null).toList().size() >= 3);

        abox.getResource(O22DomainRangeInference.NS + "teamPay")
                .addProperty(
                        abox.createProperty(O22DomainRangeInference.NS + "dependsOn"),
                        abox.getResource(O22DomainRangeInference.NS + "ordersPipe")
                );

        InfModel inf = ModelFactory.createRDFSModel(tbox, abox);

        assertEquals(
                List.of("shop:Customer", "shop:EnterpriseCustomer", "shop:VipCustomer"),
                O22DomainRangeInference.findShopTypes(inf, O22DomainRangeInference.NS + "minsu")
        );
        assertEquals(
                List.of("shop:Asset", "shop:OwnerTeam", "shop:Service"),
                O22DomainRangeInference.findShopTypes(inf, O22DomainRangeInference.NS + "teamPay")
        );
    }

    @Test
    void narrowDomainMisclassifiesPipelineAsServiceWhileAssetDomainFixesIt() {
        Model tbox = O21MultiClassification.loadTurtleResource("/ontology/shopops_tbox.ttl");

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

        assertEquals(
                List.of("shop:Asset", "shop:DataPipeline", "shop:Service"),
                O22DomainRangeInference.inferTypesForTurtle(
                        narrowTbox, pipelineAbox, O22DomainRangeInference.NS + "ordersPipe"
                )
        );
        assertEquals(
                List.of("shop:Asset", "shop:DataPipeline"),
                O22DomainRangeInference.inferTypesForTurtle(
                        tbox, pipelineAbox, O22DomainRangeInference.NS + "ordersPipe"
                )
        );
    }
}
