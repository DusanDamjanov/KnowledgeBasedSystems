package com.ftn.winerec;

import com.ftn.winerec.dto.RatingDto;
import com.ftn.winerec.entity.AppUser;
import com.ftn.winerec.entity.SavedRating;
import com.ftn.winerec.repository.AppUserRepository;
import com.ftn.winerec.repository.SavedRatingRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    private final SavedRatingRepository ratingRepo;
    private final AppUserRepository userRepo;

    public RatingController(SavedRatingRepository ratingRepo, AppUserRepository userRepo) {
        this.ratingRepo = ratingRepo;
        this.userRepo = userRepo;
    }

    @GetMapping
    public ResponseEntity<List<RatingDto>> getAll(Authentication auth) {
        AppUser user = currentUser(auth);
        return ResponseEntity.ok(ratingRepo.findByAppUser(user).stream()
            .map(r -> { RatingDto d = new RatingDto(); d.setWineName(r.getWineName()); d.setScore(r.getScore()); return d; })
            .collect(Collectors.toList()));
    }

    @PostMapping
    public ResponseEntity<RatingDto> rate(@RequestBody RatingDto dto, Authentication auth) {
        if (dto.getScore() < 1 || dto.getScore() > 10)
            return ResponseEntity.badRequest().build();
        AppUser user = currentUser(auth);
        SavedRating rating = ratingRepo.findByAppUserAndWineName(user, dto.getWineName())
            .orElse(new SavedRating());
        rating.setAppUser(user);
        rating.setWineName(dto.getWineName());
        rating.setScore(dto.getScore());
        ratingRepo.save(rating);
        return ResponseEntity.ok(dto);
    }

    @DeleteMapping("/{wineName}")
    public ResponseEntity<Void> delete(@PathVariable String wineName, Authentication auth) {
        AppUser user = currentUser(auth);
        ratingRepo.findByAppUserAndWineName(user, wineName)
            .ifPresent(ratingRepo::delete);
        return ResponseEntity.noContent().build();
    }

    private AppUser currentUser(Authentication auth) {
        return userRepo.findByUsername(auth.getName()).orElseThrow();
    }
}
