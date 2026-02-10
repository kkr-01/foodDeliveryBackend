package com.example.food_delivery_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddToCartRequest {

    private Long menuItemId;
    private int quantity;
}
