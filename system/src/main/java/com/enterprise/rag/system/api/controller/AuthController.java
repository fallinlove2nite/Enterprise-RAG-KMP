package com.enterprise.rag.system.api.controller;

import com.enterprise.rag.common.api.ApiResponse;
import com.enterprise.rag.common.idempotency.Idempotent;
import com.enterprise.rag.system.api.dto.LoginRequest;
import com.enterprise.rag.system.api.dto.RegisterRequest;
import com.enterprise.rag.system.api.dto.TokenResponse;
import com.enterprise.rag.system.domain.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Authentication endpoints.
 */
@RestController
@RequestMapping("/api/system/auth")
@Validated
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    /**
     * Registers a new user.
     */
    @PostMapping("/register")
    @Idempotent(ttlSeconds = 60)
    public ApiResponse<Void> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request.getUsername(), request.getPassword());
        return ApiResponse.ok();
    }

    /**
     * Authenticates a user and returns JWT tokens.
     */
    @PostMapping("/login")
    public ApiResponse<TokenResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.ok(authService.login(request.getUsername(), request.getPassword()));
    }
}

