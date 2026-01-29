package com.example.food_delivery_backend.controller;

import com.example.food_delivery_backend.dto.CreateRestaurantRequest;
import com.example.food_delivery_backend.dto.RestaurantResponse;
import com.example.food_delivery_backend.entity.Restaurant;
import com.example.food_delivery_backend.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;

    @PostMapping
    public Restaurant create(@RequestBody CreateRestaurantRequest request){
        return restaurantService.createRestaurant(request);
    }

    @GetMapping
    public List<Restaurant> getAll(){
        return restaurantService.getAllRestaurant();
    }

    @GetMapping("/{id}")
    public RestaurantResponse getById(@PathVariable Long id) {
        return restaurantService.getRestaurantById(id);
    }

}
