package com.example.food_delivery_backend.service;

import com.example.food_delivery_backend.dto.CreateMenuItemRequest;
import com.example.food_delivery_backend.dto.CreateRestaurantRequest;
import com.example.food_delivery_backend.dto.MenuItemResponse;
import com.example.food_delivery_backend.entity.MenuItem;

public interface MenuService {
    MenuItemResponse addMenuItem(Long restaurantId, CreateMenuItemRequest request);
}
