package com.example.food_delivery_backend.service.impl;

import com.example.food_delivery_backend.dto.AddToCartRequest;
import com.example.food_delivery_backend.dto.CartItemResponse;
import com.example.food_delivery_backend.dto.CartResponse;
import com.example.food_delivery_backend.entity.Cart;
import com.example.food_delivery_backend.entity.CartItem;
import com.example.food_delivery_backend.entity.MenuItem;
import com.example.food_delivery_backend.entity.User;
import com.example.food_delivery_backend.repository.CartRepository;
import com.example.food_delivery_backend.repository.MenuItemRepository;
import com.example.food_delivery_backend.repository.UserRepository;
import com.example.food_delivery_backend.service.CartService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final UserRepository userRepository;
    private final CartRepository cartRepository;
    private final MenuItemRepository menuItemRepository;

    @Override
    public CartResponse addToCart(String userEmail, AddToCartRequest request) {
        User user = userRepository.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User Not found: "+ userEmail));
        Cart cart = cartRepository.findByUser(user)
                .orElseGet(() -> cartRepository.save(Cart.builder().user(user).build()));
        MenuItem menuItem = menuItemRepository.findById(request.getMenuItemId())
                .orElseThrow();
        Optional<CartItem> existing = cart.getItems()
                .stream()
                .filter( i -> i.getMenuItem().getId().equals(menuItem.getId()))
                .findFirst();
        if(existing.isPresent()) {
            existing.get().setQuantity(existing.get().getQuantity() + request.getQuantity());
        } else {
            cart.getItems().add(CartItem.builder()
                    .cart(cart)
                    .menuItem(menuItem)
                    .quantity(request.getQuantity())
                    .build()
            );
        }

        cartRepository.save(cart);
        return buildCartResponse(cart);
    }
    @Override
    public CartResponse buildCartResponse(Cart cart){
        double total = 0;

        List<CartItemResponse> items = cart.getItems()
                .stream()
                .map( ci -> {
                    double itemTotal = ci.getMenuItem().getPrice() * ci.getQuantity();
                    return new CartItemResponse(
                            ci.getMenuItem().getId(),
                            ci.getMenuItem().getName(),
                            ci.getMenuItem().getPrice(),
                            ci.getQuantity()
                    );
                }).toList();
        for (CartItemResponse item : items) {
            total += item.getPrice() * item.getQuantity();
        }

        return new CartResponse(items, total);
    }

    @Override
    public CartResponse getCart(String userEmail) {
        return null;
    }

    @Override
    public void clearCart(User user) {

    }
}
