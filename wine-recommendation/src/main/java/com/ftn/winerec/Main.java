package com.ftn.winerec;

import com.ftn.winerec.model.Notification;
import com.ftn.winerec.model.PriceAlert;
import com.ftn.winerec.model.events.PriceUpdateEvent;
import org.kie.api.time.SessionPseudoClock;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.QueryResults;
import org.kie.api.runtime.rule.QueryResultsRow;
import org.kie.api.runtime.rule.Variable;

import com.ftn.winerec.model.Affinity;
import com.ftn.winerec.model.User;
import com.ftn.winerec.model.Rating;
import com.ftn.winerec.model.Recommendation;
import com.ftn.winerec.model.RegionHierarchy;
import com.ftn.winerec.model.TasteProfile;
import com.ftn.winerec.model.Wine;
import com.ftn.winerec.model.RecommendationRequest;
import com.ftn.winerec.model.enums.BodyPreference;
import com.ftn.winerec.model.enums.WineType;
import com.ftn.winerec.model.enums.Occasion;
import com.ftn.winerec.model.ScoreComponent;
import com.ftn.winerec.model.ServingAdvice;

import com.ftn.winerec.model.ExplanationNode;
import com.ftn.winerec.model.ExplanationRelation;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import com.ftn.winerec.TemplateKieSessionFactory;

public class Main {

    public static void printRuntimeInfo(){
        System.out.println("========== RUNTIME INFO ==========");
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("Java runtime version: " + System.getProperty("java.runtime.version"));
        System.out.println("Java VM: " + System.getProperty("java.vm.name"));
        System.out.println("Java VM version: " + System.getProperty("java.vm.version"));
        System.out.println("Java vendor: " + System.getProperty("java.vendor"));
        System.out.println("Java home: " + System.getProperty("java.home"));
        System.out.println("Java class version: " + System.getProperty("java.class.version"));
        System.out.println("OS: " + System.getProperty("os.name") + " " + System.getProperty("os.version"));
        System.out.println("User dir: " + System.getProperty("user.dir"));
        System.out.println("Runtime version object: " + Runtime.version());
        System.out.println("==================================");
    }

    public static void main(String[] args) {

//        printRuntimeInfo();

        // initialize drools with ordinary DRL files + template-generated DRL rules
        KieSession ksession = TemplateKieSessionFactory.createKieSession();

        //users
        User marko = new User("Marko", 32, "intermediate");
        ksession.insert(marko);

        //wine
        Wine cab1       = new Wine("Penfolds Bin 407", "Cabernet Sauvignon", "Coonawarra",  2018, 14.0, 2.0, 5.5, 8, BodyPreference.FULL,  WineType.RED,  45.0);
        Wine cab2       = new Wine("Beringer Knights",  "Cabernet Sauvignon", "Napa",        2017, 13.8, 3.0, 5.0, 8, BodyPreference.FULL,  WineType.RED,  50.0);
        Wine cab3       = new Wine("Errazuriz Max",     "Cabernet Sauvignon", "Aconcagua",   2019, 14.2, 2.0, 5.2, 7, BodyPreference.FULL,  WineType.RED,  25.0);
        Wine merlot     = new Wine("Merlot Reserve",    "Merlot",             "Maipo",       2018, 13.6, 4.0, 5.0, 6, BodyPreference.FULL,  WineType.RED,  20.0);
        Wine sb         = new Wine("Cloudy Bay SB",     "Sauvignon Blanc",    "Marlborough", 2022, 12.0, 5.0, 7.5, 2, BodyPreference.LIGHT, WineType.WHITE,30.0);
        Wine cantemerle = new Wine("Chateau Cantemerle","Cabernet Sauvignon", "Haut-Medoc",  2018, 13.5, 2.5, 5.5, 8, BodyPreference.FULL,  WineType.RED,  48.0);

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
            if (o instanceof TasteProfile || o instanceof Affinity) {
                System.out.println("  " + o);
            }

            if (o instanceof Recommendation) {
                Recommendation rec = (Recommendation) o;
                System.out.println("  " + rec);
                System.out.println("     components: " + rec.getScoreComponents().size());
            }
        }

        System.out.println("\n=== SERVING ADVICE (request 1) ===");
        for (Object o : ksession.getObjects()) {
            if (o instanceof ServingAdvice) {
                System.out.println("  " + o);
            }
        }

        System.out.println("\n=== BACKWARD QUERY: why was Chateau Cantemerle recommended? ===");
        String cantemerleRootId = "REC:" + marko.getName() + ":" + cantemerle.getName();
        QueryResults explanationResults =
                ksession.getQueryResults("explanationChain", cantemerleRootId, Variable.v);

        for (QueryResultsRow row : explanationResults) {
            ExplanationNode node = (ExplanationNode) row.get("$node");
            System.out.println("   [" + node.getRuleName() + "] " + node.getConclusion());
        }


        System.out.println("\n=== SECOND REQUEST (budget up to 30 EUR) ===");

        // delete prev req
        ksession.delete(ksession.getFactHandle(request1));
        for (Object o : new java.util.ArrayList<>(ksession.getObjects())) {
            if (o instanceof Recommendation || o instanceof ScoreComponent || o instanceof ServingAdvice || o instanceof ExplanationNode
                    || o instanceof ExplanationRelation) {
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
                Recommendation rec = (Recommendation) o;
                System.out.println("  " + rec);
                System.out.println("     components: " + rec.getScoreComponents().size());
            }
        }

        System.out.println("\n=== SERVING ADVICE (request 2) ===");
        for (Object o : ksession.getObjects()) {
            if (o instanceof ServingAdvice) {
                System.out.println("  " + o);
            }
        }

        System.out.println("(Profile and affinities are unchanged; only the set of wines within budget changes)");

        // 11) Direct call of the RECURSIVE QUERY (backward chaining)
        System.out.println("\n=== RECURSIVE QUERY: belongsToRegion ===");

        boolean pomerolOldWorld =
                ksession.getQueryResults("belongsToRegion", "Pomerol", "Old World").size() > 0;
        System.out.println("Does Pomerol belong to 'Old World'? -> " + pomerolOldWorld
                + "  (chain: Pomerol -> Bordeaux -> France -> Old World)");

        System.out.println("All regions Pomerol belongs to:");
        QueryResults results =
                ksession.getQueryResults("belongsToRegion", "Pomerol", Variable.v);
        for (QueryResultsRow row : results) {
            System.out.println("   -> " + row.get("$parent"));
        }

        System.out.println("\n=== BACKWARD QUERY: similar wines to Chateau Cantemerle ===");
        QueryResults similarResults =
                ksession.getQueryResults("similarWine", cantemerle, Variable.v);

        java.util.Set<Wine> printedSimilarWines = new java.util.LinkedHashSet<>();

        for (QueryResultsRow row : similarResults) {
            Wine similar = (Wine) row.get("$similar");

            if (printedSimilarWines.add(similar)) {
                System.out.println("   -> " + similar.getName()
                        + " (" + similar.getGrape() + ", " + similar.getRegion() + ")");
            }
        }

        runPriceAlertCepDemo(marko, cantemerle);

        ksession.dispose();
    }

    private static void runPriceAlertCepDemo(User marko, Wine cantemerle) {
        System.out.println("\n=== CEP DEMO: price drop alert ===");

        KieSession cepSession = CepKieSessionFactory.createPriceAlertCepSession();
        SessionPseudoClock clock = cepSession.getSessionClock();

        LocalDateTime demoStart = LocalDateTime.of(2026, 6, 1, 12, 0);

        cepSession.insert(marko);
        cepSession.insert(cantemerle);

        // Korisnik je ranije visoko ocenio ovo vino.
        cepSession.insert(new Rating(marko, cantemerle, 9));

        // Prva cena: 60 EUR.
        PriceUpdateEvent oldPrice =
                new PriceUpdateEvent(marko, cantemerle, "WineShop Zemun", 60.0, demoStart);

        cepSession.insert(oldPrice);
        cepSession.fireAllRules();

        // Simuliramo da su prosla 3 dana.
        clock.advanceTime(3, TimeUnit.DAYS);

        // Nova cena: 48 EUR. Pad je 20%, sto je preko praga od 15%.
        PriceUpdateEvent newPrice =
                new PriceUpdateEvent(marko, cantemerle, "WineShop Zemun", 48.0, demoStart.plusDays(3));

        cepSession.insert(newPrice);

        int fired = cepSession.fireAllRules();
        System.out.println("--- CEP rules fired: " + fired + " ---");

        System.out.println("\n=== PRICE ALERT FACTS ===");
        for (Object o : cepSession.getObjects()) {
            if (o instanceof PriceAlert) {
                System.out.println("  " + o);
            }
        }

        System.out.println("\n=== PRICE ALERT NOTIFICATIONS ===");
        for (Object o : cepSession.getObjects()) {
            if (o instanceof Notification) {
                Notification notification = (Notification) o;
                System.out.println("  [" + notification.getPriority() + "] "
                        + notification.getType() + " -> "
                        + notification.getMessage());
            }
        }

        cepSession.dispose();
    }
}
