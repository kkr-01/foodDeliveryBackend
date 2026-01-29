package com.example.food_delivery_backend.service;

import com.example.food_delivery_backend.dto.CreateRestaurantRequest;
import com.example.food_delivery_backend.dto.RestaurantResponse;
import com.example.food_delivery_backend.entity.Restaurant;

import java.util.List;

public interface RestaurantService {

    Restaurant createRestaurant(CreateRestaurantRequest request);
    List<Restaurant> getAllRestaurant();

    RestaurantResponse getRestaurantById(Long id);
}
