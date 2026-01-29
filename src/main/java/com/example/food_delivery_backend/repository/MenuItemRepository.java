package com.example.food_delivery_backend.repository;

import com.example.food_delivery_backend.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
}
