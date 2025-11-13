package com.tawa.service;

import com.tawa.entity.OrderEntity;
import com.tawa.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    public OrderEntity create(OrderEntity o) { return orderRepository.save(o); }
    public List<OrderEntity> getForUser(Long userId) { return orderRepository.findByUserId(userId); }
}
