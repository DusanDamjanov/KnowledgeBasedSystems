package com.ftn.winerec.repository;

import com.ftn.winerec.entity.AppUser;
import com.ftn.winerec.entity.SavedRating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SavedRatingRepository extends JpaRepository<SavedRating, Long> {
    List<SavedRating> findByAppUser(AppUser user);
    Optional<SavedRating> findByAppUserAndWineName(AppUser user, String wineName);
}
