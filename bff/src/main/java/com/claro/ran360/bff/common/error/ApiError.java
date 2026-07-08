package com.claro.ran360.bff.common.error;

import com.claro.ran360.bff.common.tracing.CorrelationIdFilter;
import org.slf4j.MDC;

import java.time.Instant;
import java.util.List;

/**
 * User-safe error body. Never carries stack traces or exception class names.
 * {@code correlationId} is read from the SLF4J MDC (populated by
 * {@link CorrelationIdFilter} for every request) so a client can match this
 * error back to the BFF's own log lines for the same request.
 */
public record ApiError(Instant timestamp, int status, String error, String message, List<String> details,
        String correlationId) {

    public static ApiError of(int status, String error, String message) {
        return new ApiError(Instant.now(), status, error, message, List.of(), MDC.get(CorrelationIdFilter.MDC_KEY));
    }

    public static ApiError of(int status, String error, String message, List<String> details) {
        return new ApiError(Instant.now(), status, error, message, details, MDC.get(CorrelationIdFilter.MDC_KEY));
    }
}
