package com.ftn.winerec;

import com.ftn.winerec.dto.*;
import com.ftn.winerec.entity.AppUser;
import com.ftn.winerec.entity.SavedBottle;
import com.ftn.winerec.entity.SavedRating;
import com.ftn.winerec.repository.AppUserRepository;
import com.ftn.winerec.repository.SavedBottleRepository;
import com.ftn.winerec.repository.SavedRatingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class WineController {

    private final WineService wineService;
    private final AppUserRepository userRepo;
    private final SavedRatingRepository ratingRepo;
    private final SavedBottleRepository bottleRepo;

    public WineController(WineService wineService, AppUserRepository userRepo,
                          SavedRatingRepository ratingRepo, SavedBottleRepository bottleRepo) {
        this.wineService = wineService;
        this.userRepo = userRepo;
        this.ratingRepo = ratingRepo;
        this.bottleRepo = bottleRepo;
    }

    @PostMapping("/recommend")
    public ResponseEntity<List<RecommendResponseDto>> recommend(@RequestBody RecommendRequestDto req,
                                                                 Authentication auth) {
        AppUser appUser = null;
        List<SavedRating> savedRatings = List.of();

        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            appUser = userRepo.findByUsername(auth.getName()).orElse(null);
            if (appUser != null) {
                savedRatings = ratingRepo.findByAppUser(appUser);
            }
        }

        return ResponseEntity.ok(wineService.recommend(req, appUser, savedRatings));
    }

    @PostMapping("/similar")
    public ResponseEntity<List<SimilarWineDto>> similar(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(wineService.findSimilarWines(body.get("wineName")));
    }

    @PostMapping("/cep/simulate")
    public ResponseEntity<List<CepAlertDto>> simulateCep(@RequestBody Map<String, Object> body,
                                                          Authentication auth) {
        String wineName = (String) body.get("wineName");
        String shopName = (String) body.get("shopName");
        double oldPrice = ((Number) body.get("oldPrice")).doubleValue();
        double newPrice = ((Number) body.get("newPrice")).doubleValue();

        AppUser appUser = null;
        List<SavedRating> savedRatings = List.of();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            appUser = userRepo.findByUsername(auth.getName()).orElse(null);
            if (appUser != null) {
                savedRatings = ratingRepo.findByAppUser(appUser);
            }
        }

        return ResponseEntity.ok(wineService.simulatePriceDropAlert(wineName, shopName, oldPrice, newPrice, appUser, savedRatings));
    }

    @PostMapping("/cep/simulate-profile")
    public ResponseEntity<List<ProfileAlertDto>> simulateProfileCep(
            @RequestBody Map<String, String> body,
            Authentication auth) {
        String scenario = body.get("scenario");
        AppUser appUser = null;
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            appUser = userRepo.findByUsername(auth.getName()).orElse(null);
        }
        return ResponseEntity.ok(wineService.simulateProfileCep(scenario, appUser));
    }

    @GetMapping("/aging/catalog")
    public ResponseEntity<List<AgingAdviceDto>> getAgingForCatalog() {
        return ResponseEntity.ok(wineService.getAgingAdvice(null));
    }

    @GetMapping("/aging")
    public ResponseEntity<List<AgingAdviceDto>> getAgingAdvice(Authentication auth) {
        List<String> collectionNames = null; // null = gost → prikaži sve
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            AppUser appUser = userRepo.findByUsername(auth.getName()).orElse(null);
            if (appUser != null) {
                collectionNames = bottleRepo.findByAppUser(appUser).stream()
                        .map(SavedBottle::getWineName)
                        .collect(Collectors.toList());
            }
        }
        return ResponseEntity.ok(wineService.getAgingAdvice(collectionNames));
    }

    @GetMapping("/catalog")
    public ResponseEntity<List<Map<String, Object>>> catalog() {
        List<Map<String, Object>> wines = WineService.WINE_CATALOG.stream()
            .map(w -> Map.<String, Object>of(
                "name", w.getName(),
                "grape", w.getGrape(),
                "region", w.getRegion(),
                "vintage", w.getVintage(),
                "price", w.getPrice(),
                "wineType", w.getWineType().name()
            ))
            .toList();
        return ResponseEntity.ok(wines);
    }
}
