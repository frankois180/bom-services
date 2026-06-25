package com.quanta.bom.domain.exception;

public sealed class DomainException extends RuntimeException
        permits ProductNotFoundException, ExternalServiceException {

    protected DomainException(String message) {
        super(message);
    }

    protected DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}
