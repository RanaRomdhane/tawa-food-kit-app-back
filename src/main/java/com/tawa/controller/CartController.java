package com.tawa.controller;

import com.tawa.entity.CartItem;
import com.tawa.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @GetMapping("/user/{userId}")
    public List<CartItem> cartForUser(@PathVariable Long userId) {
        return cartService.getForUser(userId);
    }

    @PostMapping
    public CartItem add(@RequestBody CartItem c) {
        return cartService.add(c);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> remove(@PathVariable Long id) {
        cartService.remove(id);
        return ResponseEntity.ok(Map.of("message","removed"));
    }

    @DeleteMapping("/user/{userId}")
    public ResponseEntity<?> clear(@PathVariable Long userId) {
        cartService.clearForUser(userId);
        return ResponseEntity.ok(Map.of("message","cleared"));
    }
}
