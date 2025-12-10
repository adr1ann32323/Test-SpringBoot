package com.springboot.springboot_exam.domain.exception;

/**
 * Base exception for all domain-related business rule violations.
 * This is a pure domain exception without framework dependencies.
 */
public class DomainException extends RuntimeException {

    public DomainException(String message) {
        super(message);
    }

    public DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}

