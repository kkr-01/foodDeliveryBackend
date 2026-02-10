package com.example.food_delivery_backend.repository;

import com.example.food_delivery_backend.entity.Order;
import com.example.food_delivery_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);
}
