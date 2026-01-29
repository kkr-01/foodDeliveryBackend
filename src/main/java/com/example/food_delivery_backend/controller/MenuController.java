package com.example.food_delivery_backend.controller;

import com.example.food_delivery_backend.dto.CreateMenuItemRequest;
import com.example.food_delivery_backend.dto.MenuItemResponse;
import com.example.food_delivery_backend.entity.MenuItem;
import com.example.food_delivery_backend.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/restaurants/{restaurantId}/menu")
@RequiredArgsConstructor
public class MenuController {
    private final MenuService menuService;

    @PostMapping
    public MenuItemResponse addMenuItem(
            @PathVariable Long restaurantId,
            @RequestBody CreateMenuItemRequest request) {
        return menuService.addMenuItem(restaurantId, request);
    }
}
