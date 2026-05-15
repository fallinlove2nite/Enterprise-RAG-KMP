package com.enterprise.rag.common.security;

import java.util.List;

/**
 * Parsed JWT payload used by services.
 */
public class JwtClaims {

    private final Long userId;
    private final String username;
    private final List<String> roles;

    public JwtClaims(Long userId, String username, List<String> roles) {
        this.userId = userId;
        this.username = username;
        this.roles = roles;
    }

    public Long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public List<String> getRoles() {
        return roles;
    }
}

