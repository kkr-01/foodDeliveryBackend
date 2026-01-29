package com.example.food_delivery_backend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRestaurantRequest {

    private String name;
    private String address;
}
