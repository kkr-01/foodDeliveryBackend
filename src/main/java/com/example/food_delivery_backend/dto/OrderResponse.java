package com.example.food_delivery_backend.dto;

import com.example.food_delivery_backend.entity.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class OrderResponse {
    private Long orderId;
    private double totalAmount;
    private OrderStatus status;
    private List<OrderItemResponse> items;
}
