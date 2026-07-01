package com.claro.ran360.bff.common.error;

/** Thrown by services when a requested resource does not exist. */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}
