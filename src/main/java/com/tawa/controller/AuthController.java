package com.tawa.controller;

import com.tawa.entity.User;
import com.tawa.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        User saved = authService.register(user);
        return ResponseEntity.ok(Map.of("message","user created","id", saved.getId()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body) {
        String email = body.get("email");
        String password = body.get("password");
        Optional<String> token = authService.login(email, password);
        if (token.isEmpty()) return ResponseEntity.status(401).body(Map.of("error","invalid credentials"));
        return ResponseEntity.ok(Map.of("token", token.get()));
    }
}
