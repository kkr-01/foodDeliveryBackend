package com.example.food_delivery_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class OrderItemResponse {
    private String name;
    private double price;
    private int quantity;
}
