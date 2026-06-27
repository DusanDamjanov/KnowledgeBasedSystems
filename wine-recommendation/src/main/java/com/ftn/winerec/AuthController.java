package com.ftn.winerec;

import com.ftn.winerec.dto.LoginRequestDto;
import com.ftn.winerec.dto.RegisterRequestDto;
import com.ftn.winerec.dto.UserProfileDto;
import com.ftn.winerec.entity.AppUser;
import com.ftn.winerec.repository.AppUserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;

    public AuthController(AppUserRepository userRepo, PasswordEncoder passwordEncoder,
                          AuthenticationManager authManager) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.authManager = authManager;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequestDto req, HttpServletRequest httpReq) {
        if (req.getUsername() == null || req.getUsername().isBlank())
            return ResponseEntity.badRequest().body(Map.of("error", "Korisničko ime je obavezno."));
        if (req.getPassword() == null || req.getPassword().length() < 4)
            return ResponseEntity.badRequest().body(Map.of("error", "Lozinka mora imati min. 4 znaka."));
        if (userRepo.existsByUsername(req.getUsername()))
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "Korisničko ime već postoji."));
        if (req.getEmail() != null && !req.getEmail().isBlank() && userRepo.existsByEmail(req.getEmail()))
            return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", "Email već postoji."));

        AppUser user = new AppUser();
        user.setUsername(req.getUsername());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setEmail(req.getEmail());
        user.setAge(req.getAge() > 0 ? req.getAge() : 30);
        user.setExperience(req.getExperience() != null ? req.getExperience() : "intermediate");
        userRepo.save(user);

        // Auto-login after registration
        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(auth);
        httpReq.getSession(true).setAttribute(
            "SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(toDto(userRepo.findByUsername(req.getUsername()).get()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto req, HttpServletRequest httpReq) {
        try {
            Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(auth);
            httpReq.getSession(true).setAttribute(
                "SPRING_SECURITY_CONTEXT", SecurityContextHolder.getContext());
            AppUser user = userRepo.findByUsername(req.getUsername()).get();
            return ResponseEntity.ok(toDto(user));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Pogrešno korisničko ime ili lozinka."));
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session != null) session.invalidate();
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok(Map.of("message", "Odjavljeni ste."));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication auth) {
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal()))
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Niste prijavljeni."));
        AppUser user = userRepo.findByUsername(auth.getName())
            .orElseThrow();
        return ResponseEntity.ok(toDto(user));
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@RequestBody UserProfileDto dto, Authentication auth) {
        if (auth == null || !auth.isAuthenticated())
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        AppUser user = userRepo.findByUsername(auth.getName()).orElseThrow();
        if (dto.getAge() > 0)      user.setAge(dto.getAge());
        if (dto.getExperience() != null) user.setExperience(dto.getExperience());
        userRepo.save(user);
        return ResponseEntity.ok(toDto(user));
    }

    private UserProfileDto toDto(AppUser u) {
        return new UserProfileDto(u.getId(), u.getUsername(), u.getEmail(), u.getAge(), u.getExperience());
    }
}
