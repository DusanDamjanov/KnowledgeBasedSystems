package com.ftn.winerec;

import com.ftn.winerec.dto.CollectionAlertDto;
import com.ftn.winerec.dto.CollectionBottleDto;
import com.ftn.winerec.entity.AppUser;
import com.ftn.winerec.entity.SavedBottle;
import com.ftn.winerec.repository.AppUserRepository;
import com.ftn.winerec.repository.SavedBottleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/collection")
public class CollectionController {

    private final SavedBottleRepository bottleRepo;
    private final AppUserRepository userRepo;
    private final WineService wineService;

    public CollectionController(SavedBottleRepository bottleRepo,
                                AppUserRepository userRepo,
                                WineService wineService) {
        this.bottleRepo = bottleRepo;
        this.userRepo = userRepo;
        this.wineService = wineService;
    }

    @GetMapping
    public ResponseEntity<List<CollectionBottleDto>> getAll(Authentication auth) {
        AppUser user = currentUser(auth);
        return ResponseEntity.ok(bottleRepo.findByAppUser(user).stream()
            .map(this::toDto).collect(Collectors.toList()));
    }

    @PostMapping
    public ResponseEntity<CollectionBottleDto> add(@RequestBody CollectionBottleDto dto,
                                                    Authentication auth) {
        AppUser user = currentUser(auth);
        SavedBottle bottle = new SavedBottle();
        bottle.setAppUser(user);
        bottle.setWineName(dto.getWineName());
        bottle.setPurchaseDate(LocalDate.parse(dto.getPurchaseDate()));
        bottle.setOptimalFrom(LocalDate.parse(dto.getOptimalFrom()));
        bottle.setOptimalTo(LocalDate.parse(dto.getOptimalTo()));
        bottle.setOpened(dto.isOpened());
        bottleRepo.save(bottle);
        return ResponseEntity.ok(toDto(bottle));
    }

    @PutMapping("/{id}/open")
    public ResponseEntity<CollectionBottleDto> toggleOpen(@PathVariable Long id,
                                                           Authentication auth) {
        AppUser user = currentUser(auth);
        SavedBottle bottle = bottleRepo.findById(id)
            .filter(b -> b.getAppUser().getId().equals(user.getId()))
            .orElseThrow(() -> new IllegalArgumentException("Boca nije pronađena."));
        bottle.setOpened(!bottle.isOpened());
        bottleRepo.save(bottle);
        return ResponseEntity.ok(toDto(bottle));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication auth) {
        AppUser user = currentUser(auth);
        bottleRepo.deleteByIdAndAppUser(id, user);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/check")
    public ResponseEntity<List<CollectionAlertDto>> check(
            Authentication auth,
            @RequestBody(required = false) List<CollectionBottleDto> guestBottles) {
        List<CollectionBottleDto> dtos;
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            AppUser user = currentUser(auth);
            dtos = bottleRepo.findByAppUser(user).stream().map(this::toDto).collect(Collectors.toList());
        } else {
            dtos = guestBottles != null ? guestBottles : List.of();
        }
        return ResponseEntity.ok(wineService.checkCollection(dtos));
    }

    private AppUser currentUser(Authentication auth) {
        return userRepo.findByUsername(auth.getName()).orElseThrow();
    }

    private CollectionBottleDto toDto(SavedBottle b) {
        CollectionBottleDto dto = new CollectionBottleDto();
        dto.setId(b.getId());
        dto.setWineName(b.getWineName());
        dto.setPurchaseDate(b.getPurchaseDate() != null ? b.getPurchaseDate().toString() : "");
        dto.setOptimalFrom(b.getOptimalFrom() != null ? b.getOptimalFrom().toString() : "");
        dto.setOptimalTo(b.getOptimalTo() != null ? b.getOptimalTo().toString() : "");
        dto.setOpened(b.isOpened());
        return dto;
    }
}
