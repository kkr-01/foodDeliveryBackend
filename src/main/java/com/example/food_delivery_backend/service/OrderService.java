package com.example.food_delivery_backend.service;

import com.example.food_delivery_backend.dto.OrderResponse;

public interface OrderService {
    OrderResponse placeOrder(String email);
}
