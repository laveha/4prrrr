package com.mpt.journal.controller;

import com.mpt.journal.model.UserModel;
import com.mpt.journal.repository.UserRepository;
import com.mpt.journal.service.UserService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@Validated
public class UserRestController {

    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public UserRestController(UserRepository userRepository, UserService userService, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public List<UserModel> list() {
        return userRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserModel> get(@PathVariable Integer id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public static class CreateRequest {
        @NotBlank @Size(min = 3, max = 50)
        public String username;
        @NotBlank @Size(min = 8, max = 100)
        public String password;
        @NotBlank
        public String role; // USER or ADMIN
    }

    @PostMapping
    public ResponseEntity<UserModel> create(@RequestBody CreateRequest req) {
        UserModel created = userService.register(req.username, req.password, req.role.toUpperCase());
        return ResponseEntity.created(URI.create("/api/users/" + created.getId())).body(created);
    }

    public static class UpdateRequest {
        public String username;
        public String password; // optional, if provided will be changed
        public String role;     // optional
        public Boolean enabled; // optional
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserModel> update(@PathVariable Integer id, @RequestBody UpdateRequest req) {
        return userRepository.findById(id).map(user -> {
            if (req.username != null && !req.username.isBlank()) user.setUsername(req.username);
            if (req.password != null && !req.password.isBlank()) user.setPasswordHash(passwordEncoder.encode(req.password));
            if (req.role != null && !req.role.isBlank()) user.setRole(req.role.toUpperCase());
            if (req.enabled != null) user.setEnabled(req.enabled);
            UserModel saved = userRepository.save(user);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}


