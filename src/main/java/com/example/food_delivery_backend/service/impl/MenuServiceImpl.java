package com.example.food_delivery_backend.service.impl;

import com.example.food_delivery_backend.dto.CreateMenuItemRequest;
import com.example.food_delivery_backend.dto.MenuItemResponse;
import com.example.food_delivery_backend.entity.MenuItem;
import com.example.food_delivery_backend.entity.Restaurant;
import com.example.food_delivery_backend.repository.MenuItemRepository;
import com.example.food_delivery_backend.repository.RestaurantRepository;
import com.example.food_delivery_backend.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

    private final RestaurantRepository restaurantRepository;
    private final MenuItemRepository  menuItemRepository;
    @Override
    public MenuItemResponse addMenuItem(Long restaurantId, CreateMenuItemRequest request) {

        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found."));

        MenuItem item = MenuItem.builder()
                .name(request.getName())
                .price(request.getPrice())
                .restaurant(restaurant)
                .build();
        MenuItem saved = menuItemRepository.save(item);
        return new MenuItemResponse(saved.getId(),saved.getName(), saved.getPrice());
    }
}
