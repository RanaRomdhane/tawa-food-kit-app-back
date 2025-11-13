package com.tawa.service;

import com.tawa.entity.User;
import com.tawa.repository.UserRepository;
import com.tawa.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public User register(User u) {
        u.setPassword(passwordEncoder.encode(u.getPassword()));
        return userRepository.save(u);
    }

    public Optional<String> login(String email, String password) {
        Optional<User> ou = userRepository.findByEmail(email);
        if (ou.isEmpty()) return Optional.empty();
        User user = ou.get();
        if (!passwordEncoder.matches(password, user.getPassword())) return Optional.empty();
        String token = jwtUtil.generateToken(user.getId().toString());
        return Optional.of(token);
    }
}
