package com.springboot.springboot_exam.domain.exception;

/**
 * Exception thrown when a business rule validation fails.
 */
public class BusinessRuleException extends DomainException {

    public BusinessRuleException(String message) {
        super(message);
    }

    public BusinessRuleException(String message, Throwable cause) {
        super(message, cause);
    }
}

