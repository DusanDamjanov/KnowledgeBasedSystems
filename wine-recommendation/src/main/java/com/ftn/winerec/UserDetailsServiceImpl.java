package com.ftn.winerec;

import com.ftn.winerec.entity.AppUser;
import com.ftn.winerec.repository.AppUserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AppUserRepository repo;

    public UserDetailsServiceImpl(AppUserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser appUser = repo.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("Korisnik nije pronađen: " + username));
        return new User(appUser.getUsername(), appUser.getPassword(), List.of());
    }
}
