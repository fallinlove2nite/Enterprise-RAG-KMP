package com.enterprise.rag.system.security;

/**
 * Authenticated user principal stored in SecurityContext.
 */
public class SecurityUserPrincipal {

    private final long userId;
    private final String username;

    public SecurityUserPrincipal(long userId, String username) {
        this.userId = userId;
        this.username = username;
    }

    public long getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }
}

