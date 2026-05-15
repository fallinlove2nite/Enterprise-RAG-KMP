package com.enterprise.rag.common.api;

import org.slf4j.MDC;

/**
 * Trace utilities for API responses.
 */
public final class ApiTrace {

    /**
     * MDC key used to store trace id.
     */
    public static final String MDC_TRACE_ID = "traceId";

    private ApiTrace() {
    }

    public static String traceIdOrNull() {
        return MDC.get(MDC_TRACE_ID);
    }
}

