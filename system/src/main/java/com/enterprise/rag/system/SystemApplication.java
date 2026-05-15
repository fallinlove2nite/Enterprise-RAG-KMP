package com.enterprise.rag.system;

import com.enterprise.rag.common.security.JwtProperties;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * System service entrypoint.
 *
 * <p>Provides user management, authentication, and RBAC authorization.</p>
 */
@SpringBootApplication(scanBasePackages = "com.enterprise.rag")
@MapperScan(basePackages = "com.enterprise.rag.system.infra.mapper")
@EnableConfigurationProperties({JwtProperties.class})
public class SystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(SystemApplication.class, args);
    }
}

