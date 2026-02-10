package com.example.food_delivery_backend.repository;

import com.example.food_delivery_backend.entity.Cart;
import com.example.food_delivery_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {
    Optional<Cart> findByUser(User user);
}
