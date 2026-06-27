package com.ftn.winerec;

import com.ftn.winerec.dto.*;
import com.ftn.winerec.entity.AppUser;
import com.ftn.winerec.entity.SavedRating;
import com.ftn.winerec.model.*;
import com.ftn.winerec.model.enums.*;
import com.ftn.winerec.model.events.PriceUpdateEvent;
import com.ftn.winerec.model.events.RatingEvent;
import org.kie.api.io.ResourceType;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.QueryResults;
import org.kie.api.runtime.rule.QueryResultsRow;
import org.kie.api.runtime.rule.Variable;
import org.kie.api.time.SessionPseudoClock;
import org.kie.internal.io.ResourceFactory;
import org.kie.internal.utils.KieHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
public class WineService {

    static final List<Wine> WINE_CATALOG = java.util.Arrays.asList(
        // ── BOLD_RED (Cab Sauv / Merlot / Malbec / Sangiovese FULL) ─────────────
        new Wine("Malbec Reserva",           "Malbec",             "Mendoza",          2021, 14.0, 2.0,  5.0,  8, BodyPreference.FULL,   WineType.RED,       14.0),
        new Wine("Merlot Reserve",           "Merlot",             "Maipo",            2018, 13.6, 4.0,  5.0,  6, BodyPreference.FULL,   WineType.RED,       20.0),
        new Wine("Errazuriz Max",            "Cabernet Sauvignon", "Aconcagua",        2019, 14.2, 2.0,  5.2,  7, BodyPreference.FULL,   WineType.RED,       25.0),
        new Wine("Penfolds Bin 407",         "Cabernet Sauvignon", "Coonawarra",       2018, 14.0, 2.0,  5.5,  8, BodyPreference.FULL,   WineType.RED,       45.0),
        new Wine("Beringer Knights",         "Cabernet Sauvignon", "Napa",             2017, 13.8, 3.0,  5.0,  8, BodyPreference.FULL,   WineType.RED,       50.0),
        new Wine("Chateau Cantemerle",       "Cabernet Sauvignon", "Haut-Medoc",       2018, 13.5, 2.5,  5.5,  8, BodyPreference.FULL,   WineType.RED,       48.0),
        new Wine("Brunello di Montalcino",   "Sangiovese",         "Montalcino",       2015, 14.5, 1.5,  7.0,  9, BodyPreference.FULL,   WineType.RED,       82.0),
        new Wine("Pauillac Grand Cru",       "Cabernet Sauvignon", "Pauillac",         2015, 13.8, 2.0,  5.0,  9, BodyPreference.FULL,   WineType.RED,       88.0),

        // ── ELEGANT_RED (Pinot Noir LIGHT / Sangiovese MEDIUM) ──────────────────
        new Wine("Santa Carolina Res.",      "Pinot Noir",         "Casablanca",       2021, 12.5, 3.5,  6.0,  4, BodyPreference.LIGHT,  WineType.RED,       22.0),
        new Wine("Chianti Classico",         "Sangiovese",         "Chianti",          2020, 13.0, 3.0,  6.5,  5, BodyPreference.MEDIUM, WineType.RED,       28.0),
        new Wine("Willamette Pinot Noir",    "Pinot Noir",         "Willamette Valley",2020, 13.0, 2.5,  6.5,  3, BodyPreference.LIGHT,  WineType.RED,       38.0),
        new Wine("Gevrey-Chambertin",        "Pinot Noir",         "Côte de Nuits",    2018, 13.2, 2.0,  6.8,  3, BodyPreference.LIGHT,  WineType.RED,       72.0),

        // ── FRESH_WHITE (Sauvignon Blanc LIGHT, acid 6-9, sugar <10) ────────────
        new Wine("Casablanca SB",            "Sauvignon Blanc",    "Casablanca",       2023, 12.0, 3.0,  7.2,  1, BodyPreference.LIGHT,  WineType.WHITE,     12.0),
        new Wine("Cloudy Bay SB",            "Sauvignon Blanc",    "Marlborough",      2022, 12.0, 5.0,  7.5,  2, BodyPreference.LIGHT,  WineType.WHITE,     30.0),
        new Wine("Sancerre Blanc",           "Sauvignon Blanc",    "Loire",            2021, 12.8, 1.5,  7.8,  0, BodyPreference.LIGHT,  WineType.WHITE,     52.0),

        // ── AROMATIC_WHITE (Riesling LIGHT, acid 6-9, sugar 0-30) ───────────────
        new Wine("Alsace Riesling",          "Riesling",           "Alsace",           2021, 12.0, 7.0,  7.8,  0, BodyPreference.LIGHT,  WineType.WHITE,     18.0),
        new Wine("Mosel Riesling",           "Riesling",           "Mosel",            2021, 10.0, 18.0, 8.5,  0, BodyPreference.LIGHT,  WineType.WHITE,     28.0),
        new Wine("Rheingau Riesling GG",     "Riesling",           "Rheingau",         2018, 12.5, 5.0,  8.0,  0, BodyPreference.LIGHT,  WineType.WHITE,     62.0),

        // ── RICH_WHITE (Chardonnay MEDIUM, acid 4-6.5, sugar <10) ───────────────
        // Chablis (acid 7.0) nije u ovom rasponu; novi unosi imaju acid 5.0-5.5
        new Wine("Chablis Premier Cru",      "Chardonnay",         "Chablis",          2020, 12.5, 2.0,  7.0,  0, BodyPreference.MEDIUM, WineType.WHITE,     35.0),
        new Wine("Pouilly-Fuissé",           "Chardonnay",         "Mâcon",            2021, 13.0, 2.5,  5.5,  0, BodyPreference.MEDIUM, WineType.WHITE,     32.0),
        new Wine("Meursault Blanc",          "Chardonnay",         "Meursault",        2019, 13.5, 2.0,  5.0,  0, BodyPreference.MEDIUM, WineType.WHITE,     78.0),

        // ── SWEET_DESSERT (sugar > 30, MEDIUM body, acid >= 6.0) ────────────────
        new Wine("Tokaji Aszú 5P",           "Furmint",            "Tokaj",            2016, 12.5,150.0, 8.0,  0, BodyPreference.MEDIUM, WineType.WHITE,     45.0),
        new Wine("Sauternes Premier Cru",    "Semillon",           "Sauternes",        2017, 13.5, 90.0, 7.0,  0, BodyPreference.MEDIUM, WineType.WHITE,     55.0),

        // ── SPARKLING (Celebration) ──────────────────────────────────────────────
        new Wine("Prosecco DOC",             "Glera",              "Veneto",           2022, 11.0, 15.0, 6.5,  0, BodyPreference.LIGHT,  WineType.SPARKLING,  18.0),
        new Wine("Cava Reserva",             "Macabeo",            "Penedès",          2021, 11.5, 3.0,  7.0,  0, BodyPreference.LIGHT,  WineType.SPARKLING,  22.0),
        new Wine("Champagne Brut NV",        "Chardonnay",         "Champagne",        2020, 12.0, 6.0,  7.0,  0, BodyPreference.MEDIUM, WineType.SPARKLING,  48.0),
        new Wine("Champagne Prestige",       "Pinot Noir",         "Champagne",        2015, 12.5, 5.0,  7.5,  0, BodyPreference.FULL,   WineType.SPARKLING,  88.0),

        // ── ROSE (Casual / Dinner for two) ──────────────────────────────────────
        new Wine("Côtes de Provence Rosé",   "Grenache",           "Provence",         2022, 13.0, 2.0,  6.5,  2, BodyPreference.LIGHT,  WineType.ROSE,       16.0),
        new Wine("Bandol Rosé",              "Mourvèdre",          "Bandol",           2021, 13.5, 2.5,  6.5,  3, BodyPreference.MEDIUM, WineType.ROSE,       34.0)
    );

    private static final List<RegionHierarchy> REGION_HIERARCHY = java.util.Arrays.asList(
        new RegionHierarchy("Haut-Medoc",         "Bordeaux"),
        new RegionHierarchy("Pomerol",             "Bordeaux"),
        new RegionHierarchy("Pauillac",            "Bordeaux"),
        new RegionHierarchy("Bordeaux",            "France"),
        new RegionHierarchy("Chablis",             "Burgundy"),
        new RegionHierarchy("Mâcon",               "Burgundy"),
        new RegionHierarchy("Meursault",           "Burgundy"),
        new RegionHierarchy("Côte de Nuits",       "Burgundy"),
        new RegionHierarchy("Burgundy",            "France"),
        new RegionHierarchy("Loire",               "France"),
        new RegionHierarchy("Alsace",              "France"),
        new RegionHierarchy("Champagne",           "France"),
        new RegionHierarchy("Provence",            "France"),
        new RegionHierarchy("Bandol",              "France"),
        new RegionHierarchy("Sauternes",           "France"),
        new RegionHierarchy("France",              "Old World"),
        new RegionHierarchy("Mosel",               "Germany"),
        new RegionHierarchy("Rheingau",            "Germany"),
        new RegionHierarchy("Germany",             "Old World"),
        new RegionHierarchy("Veneto",              "Italy"),
        new RegionHierarchy("Montalcino",          "Italy"),
        new RegionHierarchy("Chianti",             "Italy"),
        new RegionHierarchy("Italy",               "Old World"),
        new RegionHierarchy("Penedès",             "Spain"),
        new RegionHierarchy("Spain",               "Old World"),
        new RegionHierarchy("Tokaj",               "Hungary"),
        new RegionHierarchy("Hungary",             "Old World"),
        new RegionHierarchy("Casablanca",          "Chile"),
        new RegionHierarchy("Aconcagua",           "Chile"),
        new RegionHierarchy("Maipo",               "Chile"),
        new RegionHierarchy("Marlborough",         "New Zealand"),
        new RegionHierarchy("Willamette Valley",   "Oregon"),
        new RegionHierarchy("Coonawarra",          "Australia"),
        new RegionHierarchy("Napa",                "California"),
        new RegionHierarchy("Mendoza",             "Argentina")
    );

    // ── Preporuka vina ───────────────────────────────────────────────────────

    public List<RecommendResponseDto> recommend(RecommendRequestDto req,
                                                 AppUser appUser,
                                                 List<SavedRating> savedRatings) {
        KieSession ksession = TemplateKieSessionFactory.createKieSession();
        try {
            // Ako je korisnik prijavljen, koristimo njegove podatke iz profila
            String name       = appUser != null ? appUser.getUsername() : req.getUserName();
            int    age        = appUser != null ? appUser.getAge()      : req.getAge();
            String experience = appUser != null ? appUser.getExperience(): req.getExperience();

            User user = new User(name, age, experience);
            ksession.insert(user);

            for (Wine w : WINE_CATALOG)        ksession.insert(w);
            for (RegionHierarchy rh : REGION_HIERARCHY) ksession.insert(rh);

            // Ako ima snimljenih ocjena — koristi ih; inače seed po iskustvu
            if (savedRatings != null && !savedRatings.isEmpty()) {
                insertUserRatings(ksession, user, savedRatings);
            } else {
                seedRatings(ksession, user, experience);
            }

            TasteProfile tp = new TasteProfile(user);
            BodyPreference       explicitBody      = null;
            SweetnessPreference  explicitSweetness = null;
            TanninPreference     explicitTannin    = null;
            AcidityPreference    explicitAcidity   = null;

            if (req.getSweetnessPreference() != null && !req.getSweetnessPreference().isBlank()) {
                explicitSweetness = SweetnessPreference.valueOf(req.getSweetnessPreference());
                tp.setSweetness(explicitSweetness);
            }
            if (req.getBodyPreference() != null && !req.getBodyPreference().isBlank()) {
                explicitBody = BodyPreference.valueOf(req.getBodyPreference());
                tp.setBody(explicitBody);
            }
            if (req.getTanninPreference() != null && !req.getTanninPreference().isBlank()) {
                explicitTannin = TanninPreference.valueOf(req.getTanninPreference());
                tp.setTannins(explicitTannin);
            }
            if (req.getAcidityPreference() != null && !req.getAcidityPreference().isBlank()) {
                explicitAcidity = AcidityPreference.valueOf(req.getAcidityPreference());
                tp.setAcidity(explicitAcidity);
            }
            ksession.insert(tp);

            if (explicitBody != null || explicitSweetness != null
                    || explicitTannin != null || explicitAcidity != null) {
                ksession.insert(new QuestionnairePrefs(
                        user, explicitBody, explicitSweetness, explicitTannin, explicitAcidity));
            }

            String occasionStr = req.getOccasion();
            Occasion occasion = (occasionStr == null || occasionStr.isBlank())
                    ? Occasion.ANY : Occasion.valueOf(occasionStr);
            ksession.insert(new RecommendationRequest(
                user, req.getBudgetMin(), req.getBudgetMax(), occasion
            ));

            ksession.fireAllRules();

            List<Recommendation> recs = new ArrayList<>();
            List<ServingAdvice>  advices = new ArrayList<>();
            for (Object o : ksession.getObjects()) {
                if (o instanceof Recommendation) recs.add((Recommendation) o);
                if (o instanceof ServingAdvice)  advices.add((ServingAdvice) o);
            }

            return recs.stream()
                .sorted(Comparator.comparingInt(Recommendation::getScore).reversed())
                .map(r -> toDto(r, advices, ksession, user.getName()))
                .collect(Collectors.toList());
        } finally {
            ksession.dispose();
        }
    }

    // ── Slična vina (backward chaining query) ────────────────────────────────

    public List<SimilarWineDto> findSimilarWines(String wineName) {
        KieHelper helper = new KieHelper();
        helper.addResource(
            ResourceFactory.newClassPathResource("rules/similar-wines.drl"), ResourceType.DRL);
        KieSession session = helper.build().newKieSession();
        try {
            for (Wine w : WINE_CATALOG) session.insert(w);

            Wine base = WINE_CATALOG.stream()
                .filter(w -> w.getName().equals(wineName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Vino nije pronađeno: " + wineName));

            QueryResults results = session.getQueryResults("similarWine", base, Variable.v);
            Set<String> seen = new LinkedHashSet<>();
            List<SimilarWineDto> similar = new ArrayList<>();
            for (QueryResultsRow row : results) {
                Wine w = (Wine) row.get("$similar");
                if (seen.add(w.getName())) {
                    similar.add(new SimilarWineDto(
                        w.getName(), w.getGrape(), w.getRegion(),
                        w.getWineType().name(), w.getVintage(), w.getPrice()
                    ));
                }
            }
            return similar;
        } finally {
            session.dispose();
        }
    }

    // ── Kolekcija — provjera datuma konzumacije ───────────────────────────────

    public List<CollectionAlertDto> checkCollection(List<CollectionBottleDto> bottles) {
        LocalDate today = LocalDate.now();
        List<CollectionAlertDto> alerts = new ArrayList<>();

        for (CollectionBottleDto b : bottles) {
            if (b.isOpened()) continue;
            LocalDate from = LocalDate.parse(b.getOptimalFrom());
            LocalDate to   = LocalDate.parse(b.getOptimalTo());

            long daysUntilFrom = today.until(from, ChronoUnit.DAYS);
            long daysPastTo    = to.until(today, ChronoUnit.DAYS);

            if (daysUntilFrom > 0 && daysUntilFrom <= 30) {
                alerts.add(new CollectionAlertDto(b.getWineName(), "DRINK_SOON",
                    "Vino '" + b.getWineName() + "' ulazi u optimalni period za " + daysUntilFrom + " dana. Preporučujemo otvaranje uskoro.",
                    "HIGH"));
            } else if (!today.isBefore(from) && !today.isAfter(to)) {
                alerts.add(new CollectionAlertDto(b.getWineName(), "IN_OPTIMAL",
                    "Vino '" + b.getWineName() + "' je SADA u optimalnom periodu konzumacije (do " + to + ").",
                    "MEDIUM"));
            } else if (daysPastTo > 60) {
                alerts.add(new CollectionAlertDto(b.getWineName(), "PAST_OPTIMAL",
                    "Vino '" + b.getWineName() + "' je prošlo optimalni period prije " + daysPastTo + " dana! Vjerovatno je preko vrhunca.",
                    "CRITICAL"));
            } else if (daysPastTo > 0) {
                alerts.add(new CollectionAlertDto(b.getWineName(), "PAST_OPTIMAL",
                    "Vino '" + b.getWineName() + "' je nedavno prošlo optimalni period konzumacije.",
                    "HIGH"));
            }
        }
        return alerts;
    }

    // ── CEP demo — simulacija pada cijene ─────────────────────────────────────

    public List<CepAlertDto> simulatePriceDropAlert(String wineName, String shopName,
                                                     double oldPrice, double newPrice,
                                                     AppUser appUser, List<SavedRating> savedRatings) {
        KieSession cepSession = CepKieSessionFactory.createPriceAlertCepSession();
        SessionPseudoClock clock = cepSession.getSessionClock();
        try {
            User user;
            int ratingScore;

            if (appUser != null) {
                user = new User(appUser.getUsername(), appUser.getAge(), appUser.getExperience());
                ratingScore = savedRatings.stream()
                    .filter(r -> r.getWineName().equals(wineName))
                    .mapToInt(SavedRating::getScore)
                    .findFirst()
                    .orElse(0);
            } else {
                user = new User("Gost", 30, "intermediate");
                ratingScore = 0;
            }

            Wine wine = WINE_CATALOG.stream()
                .filter(w -> w.getName().equals(wineName))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Vino nije pronađeno: " + wineName));

            cepSession.insert(user);
            cepSession.insert(wine);

            if (ratingScore >= 8) {
                cepSession.insert(new Rating(user, wine, ratingScore));
            } else {
                // Ubacuje placeholder ocjenu da se demonstrira CEP mehanizam,
                // ali poruka upozorenja jasno naznačuje da korisnik nije ocjenio vino
                cepSession.insert(new Rating(user, wine, 0));
            }

            LocalDateTime t0 = LocalDateTime.now().minusDays(4);
            cepSession.insert(new PriceUpdateEvent(user, wine, shopName, oldPrice, t0));
            cepSession.fireAllRules();

            clock.advanceTime(3, TimeUnit.DAYS);

            cepSession.insert(new PriceUpdateEvent(user, wine, shopName, newPrice, t0.plusDays(3)));
            cepSession.fireAllRules();

            List<CepAlertDto> result = new ArrayList<>();
            for (Object o : cepSession.getObjects()) {
                if (o instanceof Notification n) {
                    result.add(new CepAlertDto(
                        wine.getName(), shopName, oldPrice, newPrice,
                        (int) Math.round((oldPrice - newPrice) / oldPrice * 100),
                        n.getMessage()
                    ));
                }
            }

            if (result.isEmpty()) {
                String reason = appUser == null
                    ? "Prijavite se i ocijenite ovo vino sa 8+ da biste dobili upozorenje."
                    : ratingScore == 0
                        ? "Niste ocijenili ovo vino. Ocijenite ga sa 8+ da biste dobili upozorenje."
                        : ratingScore < 8
                            ? "Vaša ocjena za ovo vino je " + ratingScore + "/10. Pravilo zahtijeva ocjenu 8 ili više."
                            : "Pad cijene nije dostigao prag od 15%.";

                result.add(new CepAlertDto(
                    wine.getName(), shopName, oldPrice, newPrice,
                    (int) Math.round((oldPrice - newPrice) / oldPrice * 100),
                    "Upozorenje nije generisano. " + reason
                ));
            }

            return result;
        } finally {
            cepSession.dispose();
        }
    }

    // ── CEP simulacija — profilne promjene ────────────────────────────────────

    public List<ProfileAlertDto> simulateProfileCep(String scenario, AppUser appUser) {
        KieSession cepSession = CepKieSessionFactory.createProfileCepSession();
        SessionPseudoClock clock = cepSession.getSessionClock();
        try {
            String username = appUser != null ? appUser.getUsername() : "Demo";
            User user = new User(username,
                    appUser != null ? appUser.getAge() : 30,
                    appUser != null ? appUser.getExperience() : "intermediate");
            cepSession.insert(user);

            switch (scenario != null ? scenario : "") {
                case "forgotten_variety" -> doSimulateForgottenVariety(cepSession, clock, user);
                default -> throw new IllegalArgumentException("Nepoznati scenario: " + scenario);
            }

            cepSession.fireAllRules();

            List<ProfileAlertDto> result = new ArrayList<>();
            for (Object o : cepSession.getObjects()) {
                if (o instanceof Notification n) {
                    result.add(new ProfileAlertDto(
                            n.getType().name(), n.getPriority().name(), n.getMessage()));
                }
            }
            if (result.isEmpty()) {
                result.add(new ProfileAlertDto("NO_ALERT", "LOW",
                        "Simulacija nije generisala CEP upozorenje. Uvjeti za aktivaciju nisu ispunjeni."));
            }
            return result;
        } finally {
            cepSession.dispose();
        }
    }

    private void doSimulateForgottenVariety(KieSession session, SessionPseudoClock clock, User user) {
        // 3 Pinot Noir ocjene sa 8+ → insertovane na clock=0, a onda napredujemo 400d
        // → eventi su stari 400d: van 365d prozora ali unutar 540d prozora
        Wine willamette = findWine("Willamette Pinot Noir");
        Wine gevrey     = findWine("Gevrey-Chambertin");
        Wine carolina   = findWine("Santa Carolina Res.");

        int yearBefore = LocalDate.now().getYear() - 1;
        session.insert(new RatingEvent(user, willamette, 9, LocalDateTime.of(yearBefore, 2, 10, 12, 0)));
        session.insert(new RatingEvent(user, gevrey,     9, LocalDateTime.of(yearBefore, 3, 20, 12, 0)));
        session.insert(new RatingEvent(user, carolina,   8, LocalDateTime.of(yearBefore, 4,  5, 12, 0)));

        // Napredujemo 400 dana (eventi su sada 400d stari → van 365d, ali u 540d)
        clock.advanceTime(400, TimeUnit.DAYS);
    }

    private Wine findWine(String name) {
        return WINE_CATALOG.stream()
                .filter(w -> w.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Vino nije pronađeno: " + name));
    }

    // ── Aging advice (template-based) ─────────────────────────────────────────

    public List<AgingAdviceDto> getAgingAdvice(List<String> collectionWineNames) {
        List<Wine> wines;
        if (collectionWineNames == null) {
            // gost — prikaži sve iz kataloga
            wines = WINE_CATALOG;
        } else if (collectionWineNames.isEmpty()) {
            // prijavljen ali kolekcija prazna
            return List.of();
        } else {
            wines = WINE_CATALOG.stream()
                    .filter(w -> collectionWineNames.contains(w.getName()))
                    .collect(Collectors.toList());
        }

        if (wines.isEmpty()) return List.of();

        KieSession ksession = TemplateKieSessionFactory.createAgingSession();
        try {
            for (Wine w : wines) ksession.insert(w);
            ksession.fireAllRules();

            List<AgingAdviceDto> result = new ArrayList<>();
            for (Object o : ksession.getObjects()) {
                if (o instanceof AgingAdvice a) {
                    Wine w = a.getWine();
                    result.add(new AgingAdviceDto(
                            w.getName(), w.getGrape(), w.getRegion(), w.getVintage(), w.getPrice(),
                            a.getStatus(), a.getCurrentAgeYears(),
                            a.getOptimalFrom(), a.getOptimalTo(), a.getUpperLimit(),
                            a.getMessage()
                    ));
                }
            }
            return result.stream()
                    .sorted(Comparator.comparing(AgingAdviceDto::getWineName))
                    .collect(Collectors.toList());
        } finally {
            ksession.dispose();
        }
    }

    // ── Privatne metode ────────────────────────────────────────────────────────

    private void insertUserRatings(KieSession ksession, User user, List<SavedRating> ratings) {
        for (SavedRating sr : ratings) {
            WINE_CATALOG.stream()
                .filter(w -> w.getName().equals(sr.getWineName()))
                .findFirst()
                .ifPresent(w -> ksession.insert(new Rating(user, w, sr.getScore())));
        }
    }

    private void seedRatings(KieSession ksession, User user, String experience) {
        switch (experience == null ? "intermediate" : experience.toLowerCase()) {
            case "beginner" -> {
                // 4 suha lagana bela (DRY+LIGHT+HIGH acid) → P1+P4+P9 → FRESH_WHITE+AROMATIC_WHITE
                rateByName(ksession, user, "Casablanca SB",       8);
                rateByName(ksession, user, "Cloudy Bay SB",       8);
                rateByName(ksession, user, "Alsace Riesling",     8);
                rateByName(ksession, user, "Santa Carolina Res.", 7);
                rateByName(ksession, user, "Mosel Riesling",      6);
            }
            case "advanced" -> {
                // Premium crvena puna tijela → BOLD_RED
                rateByName(ksession, user, "Penfolds Bin 407",    9);
                rateByName(ksession, user, "Pauillac Grand Cru",  9);
                rateByName(ksession, user, "Brunello di Montalcino", 9);
                rateByName(ksession, user, "Beringer Knights",    8);
                rateByName(ksession, user, "Chateau Cantemerle",  9);
            }
            default -> {
                // Miješano: BOLD_RED dominantni + bijela kao kontrast
                rateByName(ksession, user, "Penfolds Bin 407",    9);
                rateByName(ksession, user, "Beringer Knights",    8);
                rateByName(ksession, user, "Errazuriz Max",       9);
                rateByName(ksession, user, "Merlot Reserve",      8);
                rateByName(ksession, user, "Cloudy Bay SB",       7);
            }
        }
    }

    private void rateByName(KieSession ksession, User user, String name, int score) {
        WINE_CATALOG.stream()
            .filter(w -> w.getName().equals(name))
            .findFirst()
            .ifPresent(w -> ksession.insert(new Rating(user, w, score)));
    }

    private RecommendResponseDto toDto(Recommendation rec, List<ServingAdvice> advices,
                                       KieSession ksession, String userName) {
        Wine w = rec.getWine();
        RecommendResponseDto dto = new RecommendResponseDto();
        dto.setWineName(w.getName());
        dto.setGrape(w.getGrape());
        dto.setRegion(w.getRegion());
        dto.setVintage(w.getVintage());
        dto.setPrice(w.getPrice());
        dto.setWineType(w.getWineType().name());
        dto.setBody(w.getBody().name());
        dto.setScore(rec.getScore());
        dto.setExplanation(rec.getExplanation());
        dto.setRegionBonusApplied(rec.isRegionBonusApplied());

        dto.setScoreComponents(rec.getScoreComponents().stream()
            .map(c -> new ScoreComponentDto(c.getType().name(), c.getPoints(), c.getExplanation()))
            .collect(Collectors.toList()));

        // Backward chaining explanationChain query
        String rootId = "REC:" + userName + ":" + w.getName();
        QueryResults qr = ksession.getQueryResults("explanationChain", rootId, Variable.v);
        List<ExplanationNodeDto> nodes = new ArrayList<>();
        Set<String> seenConclusions = new LinkedHashSet<>();
        for (QueryResultsRow row : qr) {
            ExplanationNode node = (ExplanationNode) row.get("$node");
            if (seenConclusions.add(node.getConclusion())) {
                nodes.add(new ExplanationNodeDto(node.getRuleName(), node.getConclusion()));
            }
        }
        dto.setExplanationNodes(nodes);

        advices.stream()
            .filter(a -> a.getWine() == w)
            .findFirst()
            .ifPresent(a -> dto.setServingAdvice(new ServingAdviceDto(
                a.getTemperature(), a.getDecantingMinutes(), a.getGlassType().name(), a.getNote()
            )));

        return dto;
    }
}
