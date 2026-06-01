package com.ftn.winerec;

import org.drools.template.ObjectDataCompiler;
import org.kie.api.KieServices;
import org.kie.api.builder.KieRepository;
import org.kie.api.io.ResourceType;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.QueryResults;
import org.kie.api.runtime.rule.QueryResultsRow;
import org.kie.api.runtime.rule.Variable;
import org.kie.internal.io.ResourceFactory;
import org.kie.internal.utils.KieHelper;

import com.ftn.winerec.model.Affinity;
import com.ftn.winerec.model.User;
import com.ftn.winerec.model.Rating;
import com.ftn.winerec.model.Recommendation;
import com.ftn.winerec.model.RegionHierarchy;
import com.ftn.winerec.model.TasteProfile;
import com.ftn.winerec.model.Wine;
import com.ftn.winerec.model.RecommendationRequest;
import com.ftn.winerec.model.enums.Body;
import com.ftn.winerec.model.enums.WineType;
import com.ftn.winerec.model.enums.Occasion;
import com.ftn.winerec.template.StyleTemplateRow;
import com.ftn.winerec.template.OccasionTemplateRow;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // build KieSession by combining static rules with template-generated rules
        KieSession ksession = buildSession();

        //users
        User marko = new User("Marko", 32, "intermediate");
        ksession.insert(marko);

        //wine
        Wine cab1       = new Wine("Penfolds Bin 407", "Cabernet Sauvignon", "Coonawarra",  2018, 14.0, 2.0, 5.5, 8, Body.FULL,  WineType.RED,  45.0);
        Wine cab2       = new Wine("Beringer Knights",  "Cabernet Sauvignon", "Napa",        2017, 13.8, 3.0, 5.0, 8, Body.FULL,  WineType.RED,  50.0);
        Wine cab3       = new Wine("Errazuriz Max",     "Cabernet Sauvignon", "Aconcagua",   2019, 14.2, 2.0, 5.2, 7, Body.FULL,  WineType.RED,  25.0);
        Wine merlot     = new Wine("Merlot Reserve",    "Merlot",             "Maipo",       2018, 13.6, 4.0, 5.0, 6, Body.FULL,  WineType.RED,  20.0);
        Wine sb         = new Wine("Cloudy Bay SB",     "Sauvignon Blanc",    "Marlborough", 2022, 12.0, 5.0, 7.5, 2, Body.LIGHT, WineType.WHITE,30.0);
        Wine cantemerle = new Wine("Chateau Cantemerle","Cabernet Sauvignon", "Haut-Medoc",  2018, 13.5, 2.5, 5.5, 8, Body.FULL,  WineType.RED,  48.0);

        for (Wine w : new Wine[]{cab1, cab2, cab3, merlot, sb, cantemerle}) {
            ksession.insert(w);
        }

        //user ratings
        ksession.insert(new Rating(marko, cab1, 9));
        ksession.insert(new Rating(marko, cab2, 8));
        ksession.insert(new Rating(marko, cab3, 9));
        ksession.insert(new Rating(marko, merlot, 8));
        ksession.insert(new Rating(marko, sb, 7));

        //region hierarchy
        ksession.insert(new RegionHierarchy("Haut-Medoc", "Bordeaux"));
        ksession.insert(new RegionHierarchy("Pomerol",    "Bordeaux"));
        ksession.insert(new RegionHierarchy("Bordeaux",   "France"));
        ksession.insert(new RegionHierarchy("France",     "Old World"));

        //taste profile(filled by rules)
        ksession.insert(new TasteProfile(marko));

        //recommendation request
        RecommendationRequest request1 =
                new RecommendationRequest(marko, 30.0, 60.0, Occasion.DINNER_FOR_TWO);
        ksession.insert(request1);
        System.out.println("Inserted request: " + request1);

        System.out.println("\n=== FIRING RULES ===");
        int n = ksession.fireAllRules();
        System.out.println("--- Total rules fired: " + n + " ---");

        System.out.println("\n=== RESULT (request 1, budget up to 60 EUR) ===");
        for (Object o : ksession.getObjects()) {
            if (o instanceof TasteProfile || o instanceof Recommendation || o instanceof Affinity) {
                System.out.println("  " + o);
            }
        }


        System.out.println("\n=== SECOND REQUEST (budget up to 30 EUR) ===");

        // delete prev req + its recommendations + previous template-generated scores
        ksession.delete(ksession.getFactHandle(request1));
        for (Object o : new java.util.ArrayList<>(ksession.getObjects())) {
            if (o instanceof Recommendation
                    || o instanceof com.ftn.winerec.model.StyleScore
                    || o instanceof com.ftn.winerec.model.OccasionScore) {
                ksession.delete(ksession.getFactHandle(o));
            }
        }

        RecommendationRequest request2 =
                new RecommendationRequest(marko, 15.0, 30.0, Occasion.CASUAL);
        ksession.insert(request2);
        System.out.println("Inserted request: " + request2);
        int n2 = ksession.fireAllRules();
        System.out.println("--- Rules fired: " + n2 + " ---");

        System.out.println("\n=== RESULT (request 2, budget up to 30 EUR) ===");
        for (Object o : ksession.getObjects()) {
            if (o instanceof Recommendation) {
                System.out.println("  " + o);
            }
        }
        System.out.println("(Profile and affinities are unchanged; only the set of wines within budget changes)");

        // direct call of the recursive query (backward chaining)
        System.out.println("\n=== RECURSIVE QUERY: belongsToRegion ===");

        boolean pomerolOldWorld =
                ksession.getQueryResults("belongsToRegion", "Pomerol", "Old World").size() > 0;
        System.out.println("Does Pomerol belong to 'Old World'? -> " + pomerolOldWorld
                + "  (chain: Pomerol -> Bordeaux -> France -> Old World)");

        System.out.println("All regions Pomerol belongs to:");
        QueryResults results =
                ksession.getQueryResults("belongsToRegion", "Pomerol", Variable.v);
        for (QueryResultsRow row : results) {
            System.out.println("   -> " + row.get("parent"));
        }

        ksession.dispose();
    }

    // builds a KieSession with: static rules.drl + 2 sets of template-generated rules.
    // template 1: style-template.drt - generates one rule per Style
    // template 2: occasion-template.drt - generates one rule per Occasion
    private static KieSession buildSession() {
        KieHelper helper = new KieHelper();

        // static rules
        helper.addResource(
            ResourceFactory.newClassPathResource("rules/rules.drl", "UTF-8"),
            ResourceType.DRL);

        List<StyleTemplateRow> styleRows = Arrays.asList(
            new StyleTemplateRow("BOLD_RED",        "RED",   "FULL",   7, 35),
            new StyleTemplateRow("ELEGANT_RED",     "RED",   "MEDIUM", 0, 35),
            new StyleTemplateRow("FRESH_WHITE",     "WHITE", "LIGHT",  0, 35),
            new StyleTemplateRow("AROMATIC_WHITE",  "WHITE", "MEDIUM", 0, 35),
            new StyleTemplateRow("RICH_WHITE",      "WHITE", "FULL",   0, 35),
            new StyleTemplateRow("SWEET_DESSERT",   "WHITE", "MEDIUM", 0, 35)
        );
        InputStream styleTemplate =
                Main.class.getResourceAsStream("/templates/style-template.drt");
        String styleDrl = new ObjectDataCompiler().compile(styleRows, styleTemplate);
        System.out.println("=== Generated DRL from style-template.drt ===");
        System.out.println(styleDrl);
        helper.addContent(styleDrl, ResourceType.DRL);

        List<OccasionTemplateRow> occasionRows = Arrays.asList(
            new OccasionTemplateRow("GIFT",            "RED",       99.0, 0, 0.70, 20),
            new OccasionTemplateRow("DINNER_FOR_TWO",  "RED",       13.5, 0, 0.30, 20),
            new OccasionTemplateRow("CELEBRATION",     "SPARKLING", 99.0, 0, 0.00, 20),
            new OccasionTemplateRow("CASUAL",          "RED",       99.0, 0, 0.00, 20),
            new OccasionTemplateRow("INVESTMENT",      "RED",       99.0, 7, 0.70, 20)
        );
        InputStream occasionTemplate =
                Main.class.getResourceAsStream("/templates/occasion-template.drt");
        String occasionDrl = new ObjectDataCompiler().compile(occasionRows, occasionTemplate);
        System.out.println("=== Generated DRL from occasion-template.drt ===");
        System.out.println(occasionDrl);
        helper.addContent(occasionDrl, ResourceType.DRL);

        return helper.build().newKieSession();
    }
}
