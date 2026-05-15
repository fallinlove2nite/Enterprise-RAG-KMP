package com.enterprise.rag.parser;

import com.enterprise.rag.common.security.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Parser service entrypoint.
 */
@SpringBootApplication(scanBasePackages = "com.enterprise.rag")
@EnableConfigurationProperties({JwtProperties.class})
public class ParserApplication {

    public static void main(String[] args) {
        SpringApplication.run(ParserApplication.class, args);
    }
}

