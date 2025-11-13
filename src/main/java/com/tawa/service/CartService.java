package com.tawa.service;

import com.tawa.entity.CartItem;
import com.tawa.repository.CartItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartItemRepository cartItemRepository;
    public List<CartItem> getForUser(Long userId) {
        return cartItemRepository.findByUserId(userId);
    }
    public CartItem add(CartItem c) { return cartItemRepository.save(c); }
    public void remove(Long id) { cartItemRepository.deleteById(id); }
    public void clearForUser(Long userId) {
        cartItemRepository.findByUserId(userId).forEach(ci -> cartItemRepository.deleteById(ci.getId()));
    }
}
