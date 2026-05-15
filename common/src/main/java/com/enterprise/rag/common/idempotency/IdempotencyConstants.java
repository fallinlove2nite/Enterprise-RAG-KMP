package com.enterprise.rag.common.idempotency;

/**
 * Constants for idempotency implementation.
 */
public final class IdempotencyConstants {

    /**
     * Client provided idempotency key header.
     */
    public static final String HEADER_IDEMPOTENCY_KEY = "Idempotency-Key";

    /**
     * Redis key prefix.
     */
    public static final String REDIS_KEY_PREFIX = "rag:idempotency:";

    private IdempotencyConstants() {
    }
}

