package com.enterprise.rag.common.security;

import com.enterprise.rag.common.exception.BizException;
import com.enterprise.rag.common.exception.ErrorCode;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * JWT generation and parsing utility.
 */
@Component
public class JwtService {

    public static final String CLAIM_USER_ID = "uid";
    public static final String CLAIM_USERNAME = "uname";
    public static final String CLAIM_ROLES = "roles";

    private final JwtProperties jwtProperties;

    public JwtService(JwtProperties jwtProperties) {
        this.jwtProperties = jwtProperties;
    }

    public String generateAccessToken(long userId, String username, List<String> roles) {
        Instant now = Instant.now();
        Instant exp = now.plus(jwtProperties.getAccessTokenTtl());
        return buildToken(userId, username, roles, now, exp);
    }

    public String generateRefreshToken(long userId, String username, List<String> roles) {
        Instant now = Instant.now();
        Instant exp = now.plus(jwtProperties.getRefreshTokenTtl());
        return buildToken(userId, username, roles, now, exp);
    }

    public JwtClaims parse(String token) {
        if (token == null || token.isBlank()) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "Missing token");
        }

        Claims claims;
        try {
            claims = Jwts.parser()
                    .verifyWith(getSecretKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception ex) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "Invalid token");
        }

        Long userId = claims.get(CLAIM_USER_ID, Long.class);
        String username = claims.get(CLAIM_USERNAME, String.class);

        Object rolesObj = claims.get(CLAIM_ROLES);
        List<String> roles;
        if (rolesObj instanceof List<?> list) {
            roles = list.stream().map(Objects::toString).toList();
        } else {
            roles = Collections.emptyList();
        }

        if (userId == null || username == null) {
            throw new BizException(ErrorCode.UNAUTHORIZED, "Invalid token payload");
        }
        return new JwtClaims(userId, username, roles);
    }

    private String buildToken(long userId, String username, List<String> roles, Instant iat, Instant exp) {
        if (jwtProperties.getSecret() == null || jwtProperties.getSecret().isBlank()) {
            throw new BizException(ErrorCode.INTERNAL_ERROR, "JWT secret is not configured");
        }

        return Jwts.builder()
                .issuer(jwtProperties.getIssuer())
                .issuedAt(Date.from(iat))
                .expiration(Date.from(exp))
                .claim(CLAIM_USER_ID, userId)
                .claim(CLAIM_USERNAME, username)
                .claim(CLAIM_ROLES, roles == null ? Collections.emptyList() : roles)
                .signWith(getSecretKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private SecretKey getSecretKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.getSecret());
        return Keys.hmacShaKeyFor(keyBytes);
    }
}

