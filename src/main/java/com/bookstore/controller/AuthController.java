package com.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.bookstore.Security.JwtUtil;
import com.bookstore.dto.AuthResponse;
import com.bookstore.dto.LoginRequest;
import com.bookstore.dto.RegisterRequest;
import com.bookstore.entity.UserEntity;
import com.bookstore.repository.UserRepository;
import com.bookstore.service.UserService;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private UserRepository  userRepository;
    
    @Autowired
      private JwtUtil jwtUtil;

    @PostMapping("/register")
    public UserEntity register(
            @RequestBody RegisterRequest request) {

        return userService.register(request);
    }
    @PostMapping("/login")
    public AuthResponse login(  @RequestBody LoginRequest request) {

        UserEntity user =
                userRepository.findByEmail(
                        request.getEmail())
                        .orElseThrow();

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException(
                    "Invalid credentials");
        }

        String token =
                jwtUtil.generateToken(
                        user.getEmail());

        return new AuthResponse(token);
    }
  
    }
