package com.example.food_delivery_backend.service.impl;

import com.example.food_delivery_backend.dto.CreateRestaurantRequest;
import com.example.food_delivery_backend.dto.MenuItemResponse;
import com.example.food_delivery_backend.dto.RestaurantResponse;
import com.example.food_delivery_backend.entity.MenuItem;
import com.example.food_delivery_backend.entity.Restaurant;
import com.example.food_delivery_backend.repository.RestaurantRepository;
import com.example.food_delivery_backend.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    @Override
    public Restaurant createRestaurant(CreateRestaurantRequest request) {
        Restaurant restaurant = Restaurant.builder()
                .name(request.getName())
                .address(request.getAddress())
                .open(true)
                .build();
        return restaurantRepository.save(restaurant);
    }

    @Override
    public List<Restaurant> getAllRestaurant() {
        return restaurantRepository.findAll();
    }

    @Override
    public RestaurantResponse getRestaurantById(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found."));
        List<MenuItemResponse> menu  = restaurant.getMenuItems()
                .stream().map( item -> new MenuItemResponse(
                        item.getId(),
                        item.getName(),
                        item.getPrice()
                )).toList();
        return new RestaurantResponse(
                restaurant.getId(),
                restaurant.getName(),
                restaurant.getAddress(),
                restaurant.isOpen(),
                menu
        );
    }
}
