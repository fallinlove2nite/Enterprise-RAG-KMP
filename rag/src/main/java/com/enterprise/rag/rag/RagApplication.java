package com.enterprise.rag.rag;

import com.enterprise.rag.common.security.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * RAG service entrypoint.
 */
@SpringBootApplication(scanBasePackages = "com.enterprise.rag")
@EnableConfigurationProperties({JwtProperties.class})
public class RagApplication {

    public static void main(String[] args) {
        SpringApplication.run(RagApplication.class, args);
    }
}

