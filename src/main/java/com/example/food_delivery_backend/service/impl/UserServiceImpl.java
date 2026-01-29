package com.example.food_delivery_backend.service.impl;

import com.example.food_delivery_backend.dto.LoginRequest;
import com.example.food_delivery_backend.dto.LoginResponse;
import com.example.food_delivery_backend.dto.RegisterUserRequest;
import com.example.food_delivery_backend.dto.UserResponse;
import com.example.food_delivery_backend.entity.User;
import com.example.food_delivery_backend.repository.UserRepository;
import com.example.food_delivery_backend.security.JwtUtil;
import com.example.food_delivery_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    @Override
    public UserResponse register(RegisterUserRequest request) {

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getEmail());

        return new LoginResponse(token);
    }

}
