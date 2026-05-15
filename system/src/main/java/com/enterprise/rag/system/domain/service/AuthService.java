package com.enterprise.rag.system.domain.service;

import com.enterprise.rag.system.api.dto.TokenResponse;

/**
 * Authentication service.
 */
public interface AuthService {

    /**
     * Registers a new user.
     *
     * @param username username
     * @param rawPassword raw password
     */
    void register(String username, String rawPassword);

    /**
     * Authenticates a user.
     *
     * @param username username
     * @param rawPassword raw password
     * @return tokens
     */
    TokenResponse login(String username, String rawPassword);
}

