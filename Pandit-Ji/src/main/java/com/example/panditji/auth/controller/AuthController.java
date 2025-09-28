package com.example.panditji.auth.controller;

import com.example.panditji.auth.dto.*;
import com.example.panditji.auth.dto.UserDto;
import com.example.panditji.auth.service.UserService;
import com.example.panditji.auth.service.AppUserDetailsService;
import com.example.panditji.common.ApiResponse;
import com.example.panditji.config.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final AppUserDetailsService userDetailsService;

    public AuthController(UserService userService, AuthenticationManager authManager, JwtUtil jwtUtil, AppUserDetailsService userDetailsService) {
        this.userService = userService;
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<UserDto>> signup(@Valid @RequestBody com.example.panditji.auth.dto.SignupRequest req) {
        UserDto dto = userService.register(req.getUsername(), req.getEmail(), req.getPassword());
        return ResponseEntity.status(201).body(ApiResponse.success(dto, "user created"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody com.example.panditji.auth.dto.LoginRequest req) {
        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body(ApiResponse.error("invalid credentials"));
        }
        UserDetails ud = userDetailsService.loadUserByUsername(req.getUsername());
        String token = jwtUtil.generateToken(ud.getUsername(), ud.getAuthorities().stream().findFirst().map(Object::toString).orElse("ROLE_USER"));
        return ResponseEntity.ok(ApiResponse.success(new AuthResponse(token), "login successful"));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserDto>> me(org.springframework.security.core.Authentication authentication) {
        String username = authentication.getName();
        UserDto dto = userService.getByUsername(username);
        return ResponseEntity.ok(ApiResponse.success(dto, "current user"));
    }
}