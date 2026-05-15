package com.enterprise.rag.gateway.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Optional;

/**
 * Rate limiting configuration.
 */
@Configuration
public class GatewayRateLimitConfig {

    /**
     * Uses client IP as rate limiting key.
     *
     * @return key resolver
     */
    @Bean
    public KeyResolver ipKeyResolver() {
        return exchange -> {
            String host = Optional.ofNullable(exchange.getRequest().getRemoteAddress())
                    .map(addr -> addr.getAddress().getHostAddress())
                    .orElse("unknown");
            return reactor.core.publisher.Mono.just(host);
        };
    }
}

