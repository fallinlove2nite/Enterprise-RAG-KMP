package com.enterprise.rag.file;

import com.enterprise.rag.common.security.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * File service entrypoint.
 */
@SpringBootApplication(scanBasePackages = "com.enterprise.rag")
@EnableConfigurationProperties({JwtProperties.class})
public class FileApplication {

    public static void main(String[] args) {
        SpringApplication.run(FileApplication.class, args);
    }
}

