package com.enterprise.rag.chat;

import com.enterprise.rag.common.security.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Chat service entrypoint.
 */
@SpringBootApplication(scanBasePackages = "com.enterprise.rag")
@EnableConfigurationProperties({JwtProperties.class})
public class ChatApplication {

    public static void main(String[] args) {
        SpringApplication.run(ChatApplication.class, args);
    }
}

