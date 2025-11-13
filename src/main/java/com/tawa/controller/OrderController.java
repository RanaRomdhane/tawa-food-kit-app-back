package com.tawa.controller;

import com.tawa.entity.OrderEntity;
import com.tawa.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public OrderEntity create(@RequestBody OrderEntity order) {
        return orderService.create(order);
    }

    @GetMapping("/user/{userId}")
    public List<OrderEntity> getForUser(@PathVariable Long userId) {
        return orderService.getForUser(userId);
    }
}
