package com.enterprise.rag.common.exception;

/**
 * Centralized business error codes.
 */
public enum ErrorCode {

    OK(0, "OK"),

    INVALID_ARGUMENT(400_001, "Invalid argument"),
    UNAUTHORIZED(401_001, "Unauthorized"),
    FORBIDDEN(403_001, "Forbidden"),
    NOT_FOUND(404_001, "Not found"),

    IDEMPOTENCY_CONFLICT(409_001, "Duplicate request"),

    INTERNAL_ERROR(500_001, "Internal server error");

    private final int code;
    private final String defaultMessage;

    ErrorCode(int code, String defaultMessage) {
        this.code = code;
        this.defaultMessage = defaultMessage;
    }

    public int getCode() {
        return code;
    }

    public String getDefaultMessage() {
        return defaultMessage;
    }
}

