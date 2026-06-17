package com.busbooking.bus_ticket_booking_system.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.busbooking.bus_ticket_booking_system.dto.AuthResponse;
import com.busbooking.bus_ticket_booking_system.dto.LoginRequest;
import com.busbooking.bus_ticket_booking_system.dto.RegisterRequest;
import com.busbooking.bus_ticket_booking_system.dto.UserResponse;
import com.busbooking.bus_ticket_booking_system.entity.User;
import com.busbooking.bus_ticket_booking_system.security.JwtUtil;
import com.busbooking.bus_ticket_booking_system.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtil jwtUtil;

    private final UserService service;

    @PostMapping("/register")
    public UserResponse register(@RequestBody RegisterRequest request) {

        User user = service.register(request);

        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }

    // Register an admin account.
    // In production this should be secured (e.g. a secret key header).
    // For this project it is open so you can seed the first admin easily.
    @PostMapping("/register-admin")
    public UserResponse registerAdmin(@RequestBody RegisterRequest request) {

        User user = service.registerAdmin(request);

        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        User user = service.login(request.getEmail(), request.getPassword());

        // Role is embedded in the token so the filter can restore it on every request
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());

        return new AuthResponse(token, user.getId(), user.getName(), user.getRole());
    }
}
