package com.enterprise.rag.common.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

/**
 * JWT configuration properties.
 */
@ConfigurationProperties(prefix = "rag.jwt")
public class JwtProperties {

    /**
     * HMAC secret. Production should provide it through environment variables and keep it strong enough.
     */
    private String secret;

    /**
     * Token issuer.
     */
    private String issuer = "enterprise-rag-platform";

    /**
     * Access token TTL.
     */
    private Duration accessTokenTtl = Duration.ofMinutes(30);

    /**
     * Refresh token TTL.
     */
    private Duration refreshTokenTtl = Duration.ofDays(7);

    public String getSecret() {
        return secret;
    }

    public void setSecret(String secret) {
        this.secret = secret;
    }

    public String getIssuer() {
        return issuer;
    }

    public void setIssuer(String issuer) {
        this.issuer = issuer;
    }

    public Duration getAccessTokenTtl() {
        return accessTokenTtl;
    }

    public void setAccessTokenTtl(Duration accessTokenTtl) {
        this.accessTokenTtl = accessTokenTtl;
    }

    public Duration getRefreshTokenTtl() {
        return refreshTokenTtl;
    }

    public void setRefreshTokenTtl(Duration refreshTokenTtl) {
        this.refreshTokenTtl = refreshTokenTtl;
    }
}

