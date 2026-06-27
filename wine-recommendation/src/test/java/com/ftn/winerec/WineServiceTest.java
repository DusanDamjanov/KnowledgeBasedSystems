package com.ftn.winerec;

import com.ftn.winerec.dto.*;
import com.ftn.winerec.entity.AppUser;
import com.ftn.winerec.entity.SavedRating;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jedinicni testovi za WineService — pokrivaju sve cetiri Drools paradigme:
 * forward chaining (preporuka), backward chaining (slicna vina), templates
 * (starenje) i CEP (pad cijene, profilne promjene). Servis nema injektovanih
 * zavisnosti (koristi staticke fabrike sesija), pa se instancira direktno.
 */
class WineServiceTest {

    private WineService service;

    private static final Set<String> VALID_AGING_STATUSES = Set.of(
            "PREMLADO", "PRIBLIZAVA_SE", "OPTIMALNO", "PROSLO_OPTIMALNO", "PREKORACENA_GRANICA");

    @BeforeEach
    void setUp() {
        service = new WineService();
    }

    private RecommendRequestDto request(String experience, String occasion,
                                        double budgetMin, double budgetMax) {
        RecommendRequestDto req = new RecommendRequestDto();
        req.setUserName("Test");
        req.setAge(30);
        req.setExperience(experience);
        req.setOccasion(occasion);
        req.setBudgetMin(budgetMin);
        req.setBudgetMax(budgetMax);
        return req;
    }

    // ───────────────────────────── Forward chaining ─────────────────────────────

    @Nested
    @DisplayName("Forward chaining — preporuka vina")
    class Recommendation {

        @Test
        @DisplayName("Vraca preporuke za standardni zahtjev")
        void returnsRecommendations() {
            List<RecommendResponseDto> recs =
                    service.recommend(request("intermediate", "DINNER_FOR_TWO", 0, 100), null, List.of());

            assertNotNull(recs);
            assertFalse(recs.isEmpty(), "Trebalo bi vratiti barem jednu preporuku");
        }

        @Test
        @DisplayName("Svi rezultati su iznad praga 60 i ispod gornje granice 100")
        void scoresWithinExpectedRange() {
            List<RecommendResponseDto> recs =
                    service.recommend(request("advanced", "ANY", 0, 100), null, List.of());

            assertFalse(recs.isEmpty());
            for (RecommendResponseDto r : recs) {
                assertTrue(r.getScore() >= 60, r.getWineName() + " ispod praga: " + r.getScore());
                assertTrue(r.getScore() <= 100, r.getWineName() + " preko 100: " + r.getScore());
            }
        }

        @Test
        @DisplayName("Rezultati su sortirani opadajuce po skoru")
        void resultsSortedDescending() {
            List<RecommendResponseDto> recs =
                    service.recommend(request("advanced", "ANY", 0, 100), null, List.of());

            for (int i = 1; i < recs.size(); i++) {
                assertTrue(recs.get(i - 1).getScore() >= recs.get(i).getScore(),
                        "Lista nije sortirana opadajuce po skoru");
            }
        }

        @Test
        @DisplayName("Prigoda ANY + sve automatski i dalje vraca preporuke (regresija)")
        void anyOccasionAllAutoStillReturnsResults() {
            List<RecommendResponseDto> recs =
                    service.recommend(request("intermediate", "ANY", 0, 100), null, List.of());

            assertFalse(recs.isEmpty(),
                    "ANY prigoda bez upitnika mora vracati preporuke (opci OCCASION_MATCH bonus)");
        }

        @Test
        @DisplayName("Upitnik FULL+DRY+HIGH gura puna crvena vina na vrh sa QUESTIONNAIRE_MATCH")
        void questionnaireFullBodyDryHighTannins() {
            RecommendRequestDto req = request("beginner", "ANY", 0, 100);
            req.setBodyPreference("FULL");
            req.setSweetnessPreference("DRY");
            req.setTanninPreference("HIGH");

            List<RecommendResponseDto> recs = service.recommend(req, null, List.of());

            assertFalse(recs.isEmpty());
            RecommendResponseDto top = recs.get(0);
            assertEquals("FULL", top.getBody(), "Vrh liste bi trebao biti vino punog tijela");
            assertEquals("RED", top.getWineType());

            boolean hasQuestionnaireComponent = top.getScoreComponents().stream()
                    .anyMatch(c -> "QUESTIONNAIRE_MATCH".equals(c.getType()));
            assertTrue(hasQuestionnaireComponent,
                    "Najbolje vino mora imati QUESTIONNAIRE_MATCH komponentu");
        }

        @Test
        @DisplayName("Upitnik SWEET vraca iskljucivo desertna vina")
        void questionnaireSweetReturnsOnlyDessertWines() {
            RecommendRequestDto req = request("intermediate", "ANY", 0, 100);
            req.setSweetnessPreference("SWEET");

            List<RecommendResponseDto> recs = service.recommend(req, null, List.of());

            assertFalse(recs.isEmpty(), "SWEET preferenca mora vratiti desertna vina");
            Set<String> names = recs.stream()
                    .map(RecommendResponseDto::getWineName).collect(Collectors.toSet());
            assertEquals(Set.of("Tokaji Aszú 5P", "Sauternes Premier Cru"), names,
                    "Samo Tokaji i Sauternes imaju residualSugar > 30 u katalogu");
        }

        @Test
        @DisplayName("Svaka preporuka ima GRAPE_AFFINITY i (STYLE_MATCH ili QUESTIONNAIRE_MATCH)")
        void everyRecommendationSatisfiesGate() {
            List<RecommendResponseDto> recs =
                    service.recommend(request("advanced", "ANY", 0, 100), null, List.of());

            for (RecommendResponseDto r : recs) {
                Set<String> types = r.getScoreComponents().stream()
                        .map(ScoreComponentDto::getType).collect(Collectors.toSet());
                assertTrue(types.contains("GRAPE_AFFINITY"),
                        r.getWineName() + " nema GRAPE_AFFINITY");
                assertTrue(types.contains("STYLE_MATCH") || types.contains("QUESTIONNAIRE_MATCH"),
                        r.getWineName() + " nema ni STYLE_MATCH ni QUESTIONNAIRE_MATCH");
            }
        }

        @Test
        @DisplayName("Budzet filtrira vina van opsega")
        void budgetFiltersOutOfRangeWines() {
            List<RecommendResponseDto> recs =
                    service.recommend(request("advanced", "ANY", 0, 30), null, List.of());

            for (RecommendResponseDto r : recs) {
                assertTrue(r.getPrice() <= 30,
                        r.getWineName() + " (" + r.getPrice() + ") je preko budzeta 30");
            }
        }
    }

    // ───────────────────────────── Backward chaining ────────────────────────────

    @Nested
    @DisplayName("Backward chaining — slicna vina")
    class SimilarWines {

        @Test
        @DisplayName("Vraca slicna vina koja ne ukljucuju polazno vino")
        void returnsSimilarExcludingItself() {
            List<SimilarWineDto> similar = service.findSimilarWines("Penfolds Bin 407");

            assertNotNull(similar);
            assertFalse(similar.isEmpty(), "Penfolds bi trebao imati slicna vina");
            assertTrue(similar.stream().noneMatch(w -> w.getWineName().equals("Penfolds Bin 407")),
                    "Polazno vino ne smije biti u rezultatima");
        }

        @Test
        @DisplayName("Nepoznato vino baca IllegalArgumentException")
        void unknownWineThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> service.findSimilarWines("Nepostojece Vino XYZ"));
        }
    }

    // ───────────────────────────── Kolekcija ────────────────────────────────────

    @Nested
    @DisplayName("Kolekcija — provjera optimalnog perioda")
    class Collection {

        private CollectionBottleDto bottle(String name, String from, String to, boolean opened) {
            CollectionBottleDto b = new CollectionBottleDto();
            b.setWineName(name);
            b.setPurchaseDate(LocalDate.now().minusYears(1).toString());
            b.setOptimalFrom(from);
            b.setOptimalTo(to);
            b.setOpened(opened);
            return b;
        }

        @Test
        @DisplayName("Vino u optimalnom periodu daje IN_OPTIMAL upozorenje")
        void inOptimalPeriod() {
            CollectionBottleDto b = bottle("Test Vino",
                    LocalDate.now().minusDays(10).toString(),
                    LocalDate.now().plusDays(200).toString(), false);

            List<CollectionAlertDto> alerts = service.checkCollection(List.of(b));

            assertEquals(1, alerts.size());
            assertEquals("IN_OPTIMAL", alerts.get(0).getAlertType());
        }

        @Test
        @DisplayName("Otvorena boca se preskace")
        void openedBottleSkipped() {
            CollectionBottleDto b = bottle("Otvoreno Vino",
                    LocalDate.now().minusDays(10).toString(),
                    LocalDate.now().plusDays(200).toString(), true);

            List<CollectionAlertDto> alerts = service.checkCollection(List.of(b));

            assertTrue(alerts.isEmpty(), "Otvorena boca ne smije generisati upozorenje");
        }

        @Test
        @DisplayName("Davno proteklo vino daje CRITICAL")
        void longPastOptimalGivesCritical() {
            CollectionBottleDto b = bottle("Staro Vino",
                    LocalDate.now().minusYears(3).toString(),
                    LocalDate.now().minusDays(90).toString(), false);

            List<CollectionAlertDto> alerts = service.checkCollection(List.of(b));

            assertEquals(1, alerts.size());
            assertEquals("PAST_OPTIMAL", alerts.get(0).getAlertType());
            assertEquals("CRITICAL", alerts.get(0).getPriority());
        }
    }

    // ───────────────────────────── Template (starenje) ──────────────────────────

    @Nested
    @DisplayName("Template — savjeti za starenje")
    class Aging {

        @Test
        @DisplayName("null (gost) vraca cijeli katalog sa validnim statusima")
        void nullReturnsFullCatalog() {
            List<AgingAdviceDto> advice = service.getAgingAdvice(null);

            assertEquals(29, advice.size(), "Gost bi trebao vidjeti svih 29 vina iz kataloga");
            for (AgingAdviceDto a : advice) {
                assertTrue(VALID_AGING_STATUSES.contains(a.getStatus()),
                        a.getWineName() + " ima nevazeci status: " + a.getStatus());
            }
        }

        @Test
        @DisplayName("Prazna lista (prijavljen bez kolekcije) vraca prazan rezultat")
        void emptyListReturnsEmpty() {
            assertTrue(service.getAgingAdvice(List.of()).isEmpty());
        }

        @Test
        @DisplayName("Filtrira na samo vina iz kolekcije")
        void filtersToCollectionWines() {
            List<AgingAdviceDto> advice =
                    service.getAgingAdvice(List.of("Penfolds Bin 407", "Brunello di Montalcino"));

            assertEquals(2, advice.size());
            Set<String> names = advice.stream()
                    .map(AgingAdviceDto::getWineName).collect(Collectors.toSet());
            assertEquals(Set.of("Penfolds Bin 407", "Brunello di Montalcino"), names);
        }
    }

    // ───────────────────────────── CEP — pad cijene ─────────────────────────────

    @Nested
    @DisplayName("CEP — simulacija pada cijene")
    class PriceDropCep {

        // Pravilo CEP-PRICE-1 trazi ocjenu >= 8 za to vino I pad cijene >= 15%.
        // Metoda nikad ne vraca praznu listu — kad pravilo ne pukne vraca placeholder
        // ciji tekst pocinje sa "Upozorenje nije generisano.".
        private static final String PLACEHOLDER_PREFIX = "Upozorenje nije generisano.";

        private AppUser ratedUser(String wineName, int score) {
            AppUser u = new AppUser();
            u.setUsername("ocjenjivac");
            u.setAge(35);
            u.setExperience("advanced");
            return u;
        }

        private List<SavedRating> rating(AppUser u, String wineName, int score) {
            SavedRating r = new SavedRating();
            r.setAppUser(u);
            r.setWineName(wineName);
            r.setScore(score);
            return List.of(r);
        }

        @Test
        @DisplayName("Ocjena 8+ i pad >= 15% u 7 dana aktivira pravo upozorenje")
        void ratedWineWithBigDropTriggersAlert() {
            AppUser user = ratedUser("Penfolds Bin 407", 9);
            List<CepAlertDto> alerts = service.simulatePriceDropAlert(
                    "Penfolds Bin 407", "Maxi", 45.0, 35.0,
                    user, rating(user, "Penfolds Bin 407", 9));

            assertEquals(1, alerts.size());
            assertFalse(alerts.get(0).getMessage().startsWith(PLACEHOLDER_PREFIX),
                    "Trebalo bi puknuti pravo CEP upozorenje, ne placeholder");
            assertTrue(alerts.get(0).getDropPercent() >= 15);
        }

        @Test
        @DisplayName("Ocjena 8+ ali pad < 15% vraca placeholder bez upozorenja")
        void ratedWineWithSmallDropNoAlert() {
            AppUser user = ratedUser("Penfolds Bin 407", 9);
            List<CepAlertDto> alerts = service.simulatePriceDropAlert(
                    "Penfolds Bin 407", "Maxi", 45.0, 43.0,
                    user, rating(user, "Penfolds Bin 407", 9));

            assertEquals(1, alerts.size());
            assertTrue(alerts.get(0).getMessage().startsWith(PLACEHOLDER_PREFIX),
                    "Pad od ~4% ne smije puknuti pravilo — ocekuje se placeholder");
        }

        @Test
        @DisplayName("Neocijenjeno vino (gost) ne aktivira upozorenje ni uz velik pad")
        void unratedGuestNoAlert() {
            List<CepAlertDto> alerts = service.simulatePriceDropAlert(
                    "Penfolds Bin 407", "Maxi", 45.0, 30.0, null, List.of());

            assertEquals(1, alerts.size());
            assertTrue(alerts.get(0).getMessage().startsWith(PLACEHOLDER_PREFIX),
                    "Bez ocjene 8+ pravilo ne smije puknuti");
        }
    }

    // ───────────────────────────── CEP — profilne promjene ──────────────────────

    @Nested
    @DisplayName("CEP — profilne promjene")
    class ProfileCep {

        @Test
        @DisplayName("Scenario zaboravljene sorte aktivira HIDDEN_FAVORITE")
        void forgottenVarietyTriggersHiddenFavorite() {
            List<ProfileAlertDto> alerts = service.simulateProfileCep("forgotten_variety", null);

            assertFalse(alerts.isEmpty());
            assertEquals("HIDDEN_FAVORITE", alerts.get(0).getType());
        }

        @Test
        @DisplayName("Nepoznat scenario baca IllegalArgumentException")
        void unknownScenarioThrows() {
            assertThrows(IllegalArgumentException.class,
                    () -> service.simulateProfileCep("nepostojeci_scenario", null));
        }

        @Test
        @DisplayName("Uklonjeni scenariji (tannin_shift, seasonal_pattern) vise ne postoje")
        void removedScenariosNoLongerExist() {
            assertThrows(IllegalArgumentException.class,
                    () -> service.simulateProfileCep("tannin_shift", null));
            assertThrows(IllegalArgumentException.class,
                    () -> service.simulateProfileCep("seasonal_pattern", null));
        }
    }
}
