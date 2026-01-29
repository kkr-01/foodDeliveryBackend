package com.example.food_delivery_backend.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
public class CreateMenuItemRequest {
    private String name;
    private double price;
}
