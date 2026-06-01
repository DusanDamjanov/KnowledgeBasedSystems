package com.ftn.winerec;

import com.ftn.winerec.template.OccasionTemplateRow;
import com.ftn.winerec.template.StyleTemplateRow;
import org.drools.template.ObjectDataCompiler;
import org.kie.api.KieBase;
import org.kie.api.io.ResourceType;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.kie.internal.utils.KieHelper;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class TemplateKieSessionFactory {

    private static final List<String> DRL_RULE_FILES = Arrays.asList(
            "rules/profile-rules.drl",
            "rules/recommendation-rules.drl",
            "rules/region-queries.drl",
            "rules/similar-wines.drl",
            "rules/explanation-rules.drl",
            "rules/explanation-queries.drl",
            "rules/serving-rules.drl"
    );

    public static KieSession createKieSession() {
        KieHelper kieHelper = new KieHelper();

        for (String ruleFile : DRL_RULE_FILES) {
            kieHelper.addResource(
                    ResourceFactory.newClassPathResource(ruleFile),
                    ResourceType.DRL
            );
        }

        String styleRules = compileTemplate(
                "templates/style-template.drt",
                createStyleTemplateRows()
        );

        String occasionRules = compileTemplate(
                "templates/occasion-template.drt",
                createOccasionTemplateRows()
        );

        kieHelper.addContent(styleRules, ResourceType.DRL);
        kieHelper.addContent(occasionRules, ResourceType.DRL);

        KieBase kieBase = kieHelper.build();
        return kieBase.newKieSession();
    }

    private static String compileTemplate(String templatePath, Collection<?> rows) {
        ObjectDataCompiler compiler = new ObjectDataCompiler();

        try (InputStream templateStream =
                     TemplateKieSessionFactory.class
                             .getClassLoader()
                             .getResourceAsStream(templatePath)) {

            if (templateStream == null) {
                throw new IllegalStateException("Template not found: " + templatePath);
            }

            return compiler.compile(rows, templateStream);
        } catch (Exception e) {
            throw new RuntimeException("Failed to compile template: " + templatePath, e);
        }
    }

    private static Collection<StyleTemplateRow> createStyleTemplateRows() {
        return Arrays.asList(
                new StyleTemplateRow(
                        "BOLD_RED",
                        "Cabernet Sauvignon",
                        "RED",
                        "FULL",
                        12,
                        4.0,
                        7.0,
                        6,
                        7,
                        10,
                        14,
                        0.0,
                        10.0,
                        8
                ),
                new StyleTemplateRow(
                        "BOLD_RED",
                        "Merlot",
                        "RED",
                        "FULL",
                        10,
                        4.0,
                        6.5,
                        6,
                        5,
                        8,
                        10,
                        0.0,
                        10.0,
                        6
                ),
                new StyleTemplateRow(
                        "ELEGANT_RED",
                        "Pinot Noir",
                        "RED",
                        "LIGHT",
                        12,
                        5.5,
                        8.0,
                        10,
                        0,
                        6,
                        10,
                        0.0,
                        10.0,
                        8
                ),
                new StyleTemplateRow(
                        "FRESH_WHITE",
                        "Sauvignon Blanc",
                        "WHITE",
                        "LIGHT",
                        12,
                        6.0,
                        9.0,
                        14,
                        0,
                        3,
                        6,
                        0.0,
                        10.0,
                        8
                ),
                new StyleTemplateRow(
                        "AROMATIC_WHITE",
                        "Riesling",
                        "WHITE",
                        "LIGHT",
                        10,
                        6.0,
                        9.0,
                        12,
                        0,
                        3,
                        6,
                        0.0,
                        30.0,
                        12
                ),
                new StyleTemplateRow(
                        "RICH_WHITE",
                        "Chardonnay",
                        "WHITE",
                        "MEDIUM",
                        12,
                        4.0,
                        6.5,
                        10,
                        0,
                        3,
                        6,
                        0.0,
                        10.0,
                        12
                )
        );
    }

    private static Collection<OccasionTemplateRow> createOccasionTemplateRows() {
        return Arrays.asList(
                new OccasionTemplateRow(
                        "DINNER_FOR_TWO",
                        "RED",
                        13.5,
                        0,
                        10,
                        0.25,
                        0.75,
                        20,
                        "Vino se uklapa za veceru u dvoje: nije previse alkoholno i nalazi se u srednjem delu budzeta."
                ),
                new OccasionTemplateRow(
                        "DINNER_FOR_TWO",
                        "WHITE",
                        13.5,
                        0,
                        5,
                        0.25,
                        0.75,
                        18,
                        "Belo vino je laganiji izbor za veceru u dvoje i uklapa se u srednji deo budzeta."
                ),
                new OccasionTemplateRow(
                        "CASUAL",
                        "RED",
                        99.0,
                        0,
                        6,
                        0.0,
                        0.50,
                        20,
                        "Za lezerno opustanje prednost ima pristupacnije vino sa nizim ili srednjim taninima."
                ),
                new OccasionTemplateRow(
                        "CASUAL",
                        "WHITE",
                        99.0,
                        0,
                        5,
                        0.0,
                        0.60,
                        20,
                        "Za lezerno opustanje belo vino dobija prednost ako je pristupacno i lako za pijenje."
                ),
                new OccasionTemplateRow(
                        "CELEBRATION",
                        "SPARKLING",
                        99.0,
                        0,
                        5,
                        0.20,
                        1.00,
                        20,
                        "Za proslavu penušavo vino dobija visok prioritet."
                ),
                new OccasionTemplateRow(
                        "GIFT",
                        "RED",
                        99.0,
                        0,
                        10,
                        0.70,
                        1.00,
                        15,
                        "Za poklon prednost ima vino u visem delu budzeta."
                )
        );
    }
}