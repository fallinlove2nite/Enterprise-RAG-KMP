package com.enterprise.rag.gateway;

import com.enterprise.rag.common.security.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * API gateway entrypoint based on Spring Cloud Gateway.
 */
@SpringBootApplication(scanBasePackages = "com.enterprise.rag")
@EnableConfigurationProperties({JwtProperties.class})
public class GatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }
}

