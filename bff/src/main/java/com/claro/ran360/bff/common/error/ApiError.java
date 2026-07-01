package com.claro.ran360.bff.common.error;

import java.time.Instant;
import java.util.List;

/**
 * User-safe error body. Never carries stack traces or exception class names.
 */
public record ApiError(Instant timestamp, int status, String error, String message, List<String> details) {

    public static ApiError of(int status, String error, String message) {
        return new ApiError(Instant.now(), status, error, message, List.of());
    }

    public static ApiError of(int status, String error, String message, List<String> details) {
        return new ApiError(Instant.now(), status, error, message, details);
    }
}
