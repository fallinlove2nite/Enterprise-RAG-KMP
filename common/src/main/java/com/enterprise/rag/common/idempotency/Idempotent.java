package com.enterprise.rag.common.idempotency;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Marks an API as idempotent.
 *
 * <p>Client should send a unique key through header {@link IdempotencyConstants#HEADER_IDEMPOTENCY_KEY}.
 * Server stores the key in Redis for a short TTL to prevent duplicated submissions.</p>
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Idempotent {

    /**
     * TTL seconds for stored idempotency key.
     */
    long ttlSeconds() default 30;
}

