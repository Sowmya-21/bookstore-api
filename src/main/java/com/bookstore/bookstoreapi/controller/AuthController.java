package com.bookstore.bookstoreapi.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bookstore.bookstoreapi.model.LoginRequest;
import com.bookstore.bookstoreapi.model.User;
import com.bookstore.bookstoreapi.security.JwtUtil;
import com.bookstore.bookstoreapi.service.UserService;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final UserService service;
    private final JwtUtil jwtUtil;

    public AuthController(UserService service, JwtUtil jwtUtil) {
        this.service = service;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.registerUser(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {

        User user = service.findByEmail(request.getEmail());

        if (user != null && service.checkPassword(request.getPassword(), user.getPassword())) {
            return jwtUtil.generateToken(user.getEmail());
        }

        return "Invalid credentials";
    }
}