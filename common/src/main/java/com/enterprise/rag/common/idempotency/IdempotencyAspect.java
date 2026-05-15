package com.enterprise.rag.common.idempotency;

import com.enterprise.rag.common.exception.BizException;
import com.enterprise.rag.common.exception.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.Duration;
import java.util.Objects;

/**
 * Redis based idempotency guard implementation.
 */
@Aspect
@Component
@ConditionalOnProperty(prefix = "rag.idempotency", name = "enabled", havingValue = "true", matchIfMissing = true)
public class IdempotencyAspect {

    private static final Logger log = LoggerFactory.getLogger(IdempotencyAspect.class);

    private final StringRedisTemplate stringRedisTemplate;

    public IdempotencyAspect(StringRedisTemplate stringRedisTemplate) {
        this.stringRedisTemplate = stringRedisTemplate;
    }

    @Around("@annotation(idempotent)")
    public Object guard(ProceedingJoinPoint joinPoint, Idempotent idempotent) throws Throwable {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes == null) {
            return joinPoint.proceed();
        }

        HttpServletRequest request = attributes.getRequest();
        String idempotencyKey = request.getHeader(IdempotencyConstants.HEADER_IDEMPOTENCY_KEY);
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            return joinPoint.proceed();
        }

        String redisKey = buildRedisKey(request, idempotencyKey);
        Boolean success = stringRedisTemplate.opsForValue()
                .setIfAbsent(redisKey, "1", Duration.ofSeconds(idempotent.ttlSeconds()));

        if (Boolean.FALSE.equals(success)) {
            log.warn("Idempotency conflict. key={}", redisKey);
            throw new BizException(ErrorCode.IDEMPOTENCY_CONFLICT, ErrorCode.IDEMPOTENCY_CONFLICT.getDefaultMessage());
        }

        return joinPoint.proceed();
    }

    private static String buildRedisKey(HttpServletRequest request, String idempotencyKey) {
        String method = Objects.toString(request.getMethod(), "UNKNOWN");
        String uri = Objects.toString(request.getRequestURI(), "/");
        return IdempotencyConstants.REDIS_KEY_PREFIX + method + ":" + uri + ":" + idempotencyKey;
    }
}
