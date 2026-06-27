package com.ftn.winerec;

import com.ftn.winerec.template.AgingTemplateRow;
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
                // BOLD_RED — Cabernet Sauvignon (puno telo, visoki tanini)
                new StyleTemplateRow("BOLD_RED", "Cabernet Sauvignon", "RED", "FULL",
                        12, 4.0, 7.0, 6, 7, 10, 14, 0.0, 10.0, 8),
                // BOLD_RED — Merlot (puno telo, srednji-visoki tanini)
                new StyleTemplateRow("BOLD_RED", "Merlot", "RED", "FULL",
                        10, 4.0, 6.5, 6, 5, 8, 10, 0.0, 10.0, 6),
                // BOLD_RED — Malbec (puno telo, visoki tanini, Mendoza stil)
                new StyleTemplateRow("BOLD_RED", "Malbec", "RED", "FULL",
                        12, 4.0, 6.5, 6, 6, 10, 14, 0.0, 10.0, 8),
                // BOLD_RED — Sangiovese puno telo (Brunello stil)
                new StyleTemplateRow("BOLD_RED", "Sangiovese", "RED", "FULL",
                        12, 4.5, 7.5, 6, 7, 10, 14, 0.0, 10.0, 8),

                // ELEGANT_RED — Pinot Noir (lagano telo, niska kiselost, elegancija)
                new StyleTemplateRow("ELEGANT_RED", "Pinot Noir", "RED", "LIGHT",
                        12, 5.5, 8.0, 10, 0, 6, 10, 0.0, 10.0, 8),
                // ELEGANT_RED — Sangiovese srednje telo (Chianti stil)
                new StyleTemplateRow("ELEGANT_RED", "Sangiovese", "RED", "MEDIUM",
                        10, 5.5, 8.0, 10, 0, 6, 8, 0.0, 10.0, 8),

                // FRESH_WHITE — Sauvignon Blanc (visoka kiselost, suvo, lagano)
                new StyleTemplateRow("FRESH_WHITE", "Sauvignon Blanc", "WHITE", "LIGHT",
                        12, 6.0, 9.0, 14, 0, 3, 6, 0.0, 10.0, 8),

                // AROMATIC_WHITE — Riesling (visoka kiselost, može polusuvo)
                new StyleTemplateRow("AROMATIC_WHITE", "Riesling", "WHITE", "LIGHT",
                        10, 6.0, 9.0, 12, 0, 3, 6, 0.0, 30.0, 12),

                // RICH_WHITE — Chardonnay srednje telo (acidity 4.0-6.5 za oaked stil)
                new StyleTemplateRow("RICH_WHITE", "Chardonnay", "WHITE", "MEDIUM",
                        12, 4.0, 6.5, 10, 0, 3, 6, 0.0, 10.0, 12),

                // SWEET_DESSERT — Semillon (Sauternes stil, visok šećer, visoka kiselost)
                new StyleTemplateRow("SWEET_DESSERT", "Semillon", "WHITE", "MEDIUM",
                        10, 6.0, 9.0, 12, 0, 3, 4, 30.0, 200.0, 14),
                // SWEET_DESSERT — Furmint (Tokaji stil, izrazito sladak)
                new StyleTemplateRow("SWEET_DESSERT", "Furmint", "WHITE", "MEDIUM",
                        10, 6.0, 9.5, 12, 0, 3, 4, 30.0, 200.0, 14)
        );
    }

    public static KieSession createAgingSession() {
        KieHelper kieHelper = new KieHelper();

        String agingRules = compileTemplate(
                "templates/aging-template.drt",
                createAgingTemplateRows()
        );
        kieHelper.addContent(agingRules, ResourceType.DRL);

        KieBase kieBase = kieHelper.build();
        return kieBase.newKieSession();
    }

    private static Collection<AgingTemplateRow> createAgingTemplateRows() {
        return Arrays.asList(
                new AgingTemplateRow("Cabernet Sauvignon", 4,  8, 20, 30),
                new AgingTemplateRow("Pinot Noir",         2,  4, 12, 18),
                new AgingTemplateRow("Chardonnay",         1,  3,  8, 12),
                new AgingTemplateRow("Riesling",           2,  5, 15, 25),
                new AgingTemplateRow("Sangiovese",         3,  7, 18, 25),
                new AgingTemplateRow("Furmint",            5, 10, 25, 40),
                new AgingTemplateRow("Semillon",           5, 10, 20, 30),
                new AgingTemplateRow("Malbec",             2,  4, 10, 15),
                new AgingTemplateRow("Merlot",             2,  4, 10, 15),
                new AgingTemplateRow("Sauvignon Blanc",    0,  0,  3,  5),
                new AgingTemplateRow("Grenache",           1,  2,  8, 12),
                new AgingTemplateRow("Mourvèdre",          3,  5, 15, 20),
                new AgingTemplateRow("Glera",              0,  0,  2,  3),
                new AgingTemplateRow("Macabeo",            0,  1,  3,  5)
        );
    }

    private static Collection<OccasionTemplateRow> createOccasionTemplateRows() {
        return Arrays.asList(
                // DINNER_FOR_TWO — crveno (alkohol ≤13.5%, srednji opseg budžeta)
                new OccasionTemplateRow("DINNER_FOR_TWO", "RED", 13.5, 0, 10, 0.20, 0.80, 20,
                        "Crveno vino odgovara za večeru u dvoje: nije previše alkoholno i u je u srednjem dijelu budžeta."),
                // DINNER_FOR_TWO — bijelo
                new OccasionTemplateRow("DINNER_FOR_TWO", "WHITE", 13.5, 0, 5, 0.20, 0.80, 18,
                        "Bijelo vino je laganiji izbor za večeru u dvoje."),
                // DINNER_FOR_TWO — roze
                new OccasionTemplateRow("DINNER_FOR_TWO", "ROSE", 13.5, 0, 4, 0.10, 0.70, 16,
                        "Roze vino je romantičan i svjež izbor za večeru u dvoje."),

                // CASUAL — crveno (pristupačno, niski tanini)
                new OccasionTemplateRow("CASUAL", "RED", 99.0, 0, 6, 0.0, 0.60, 20,
                        "Za ležerno opuštanje prednost ima pristupačno crveno vino sa nižim taninima."),
                // CASUAL — bijelo
                new OccasionTemplateRow("CASUAL", "WHITE", 99.0, 0, 5, 0.0, 0.65, 20,
                        "Za ležerno opuštanje bijelo vino je lako za pijenje i pristupačno."),
                // CASUAL — roze
                new OccasionTemplateRow("CASUAL", "ROSE", 99.0, 0, 4, 0.0, 0.65, 18,
                        "Roze vino je osvježavajući i neformalan izbor za ležerno druženje."),

                // CELEBRATION — pjenušavo (20-100% budžeta)
                new OccasionTemplateRow("CELEBRATION", "SPARKLING", 99.0, 0, 5, 0.15, 1.00, 20,
                        "Za proslavu pjenušavo vino dobija visok prioritet."),

                // GIFT — crveno (gornji dio budžeta, premium)
                new OccasionTemplateRow("GIFT", "RED", 99.0, 0, 10, 0.65, 1.00, 15,
                        "Za poklon prednost ima crveno vino u višem dijelu budžeta."),
                // GIFT — bijelo (premium bijela vina)
                new OccasionTemplateRow("GIFT", "WHITE", 99.0, 0, 3, 0.65, 1.00, 12,
                        "Bijelo vino iz premium segmenta je elegantan poklon."),

                // INVESTMENT — crveno (top 35% budžeta, visoki tanini, potencijal starenja)
                new OccasionTemplateRow("INVESTMENT", "RED", 99.0, 7, 10, 0.60, 1.00, 25,
                        "Investicijsko vino: visoki tanini i premijum cijena garantuju potencijal dugoročnog starenja."),
                // INVESTMENT — bijelo (premium bijela, nizak šećer, visoka kiselost)
                new OccasionTemplateRow("INVESTMENT", "WHITE", 99.0, 0, 2, 0.60, 1.00, 20,
                        "Premium bijelo vino sa visokom kiselošću ima potencijal starenja kao investicija.")
        );
    }
}