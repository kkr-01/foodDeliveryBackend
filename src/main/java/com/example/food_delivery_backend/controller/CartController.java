package com.example.food_delivery_backend.controller;

import com.example.food_delivery_backend.dto.AddToCartRequest;
import com.example.food_delivery_backend.dto.CartResponse;
import com.example.food_delivery_backend.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping
    public CartResponse addToCart(
            @AuthenticationPrincipal String email,
            @RequestBody AddToCartRequest request
            ) {
        return cartService.addToCart(email, request);
    }

    @GetMapping
    public CartResponse getCart(@AuthenticationPrincipal String email) {
        return cartService.getCart(email);
    }
}
