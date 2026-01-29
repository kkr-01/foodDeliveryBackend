package com.example.food_delivery_backend.service;

import com.example.food_delivery_backend.dto.LoginRequest;
import com.example.food_delivery_backend.dto.LoginResponse;
import com.example.food_delivery_backend.dto.RegisterUserRequest;
import com.example.food_delivery_backend.dto.UserResponse;

public interface UserService {

    UserResponse register(RegisterUserRequest request);
    LoginResponse login(LoginRequest request);

}
