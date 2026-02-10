package com.example.food_delivery_backend.controller;

import com.example.food_delivery_backend.dto.OrderResponse;
import com.example.food_delivery_backend.entity.Order;
import com.example.food_delivery_backend.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public OrderResponse placeOrder(Authentication authentication) {
        String email = authentication.getName();
        return orderService.placeOrder(email);
    }
}
