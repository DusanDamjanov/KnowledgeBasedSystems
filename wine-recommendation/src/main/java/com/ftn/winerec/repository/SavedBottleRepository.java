package com.ftn.winerec.repository;

import com.ftn.winerec.entity.AppUser;
import com.ftn.winerec.entity.SavedBottle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface SavedBottleRepository extends JpaRepository<SavedBottle, Long> {
    List<SavedBottle> findByAppUser(AppUser user);

    @Transactional
    void deleteByIdAndAppUser(Long id, AppUser user);
}
