package com.example.food_delivery_backend.controller;

import com.example.food_delivery_backend.dto.RegisterUserRequest;
import com.example.food_delivery_backend.dto.UserResponse;
import com.example.food_delivery_backend.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(
            @RequestBody @Valid RegisterUserRequest request) {

        return ResponseEntity.ok(userService.register(request));
    }
}
