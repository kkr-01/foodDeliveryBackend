package com.example.food_delivery_backend.service;

import com.example.food_delivery_backend.dto.AddToCartRequest;
import com.example.food_delivery_backend.dto.CartResponse;
import com.example.food_delivery_backend.entity.Cart;
import com.example.food_delivery_backend.entity.User;

public interface CartService {
    CartResponse addToCart(String userEmail, AddToCartRequest request);
    CartResponse getCart(String userEmail);
    CartResponse buildCartResponse(Cart cart);
    void clearCart(User user);
}
