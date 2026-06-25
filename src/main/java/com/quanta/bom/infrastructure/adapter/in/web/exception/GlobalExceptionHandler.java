package com.quanta.bom.infrastructure.adapter.in.web.exception;

import com.quanta.bom.domain.exception.DomainException;
import com.quanta.bom.domain.exception.ExternalServiceException;
import com.quanta.bom.domain.exception.ProductNotFoundException;
import com.quanta.bom.infrastructure.adapter.in.web.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProductNotFoundException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleProductNotFound(
            ProductNotFoundException ex, ServerWebExchange exchange) {
        return Mono.just(response(HttpStatus.NOT_FOUND, ex.getMessage()));
    }

    @ExceptionHandler(ExternalServiceException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleExternalService(
            ExternalServiceException ex, ServerWebExchange exchange) {
        return Mono.just(response(HttpStatus.BAD_GATEWAY, ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleIllegalArgument(
            IllegalArgumentException ex, ServerWebExchange exchange) {
        return Mono.just(response(HttpStatus.BAD_REQUEST, ex.getMessage()));
    }

    @ExceptionHandler(WebExchangeBindException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleValidation(
            WebExchangeBindException ex, ServerWebExchange exchange) {
        var message = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .orElse("Validation failed");

        return Mono.just(response(HttpStatus.BAD_REQUEST, message));
    }

    @ExceptionHandler(DomainException.class)
    public Mono<ResponseEntity<ErrorResponse>> handleDomain(
            DomainException ex, ServerWebExchange exchange) {
        return Mono.just(response(HttpStatus.BAD_REQUEST, ex.getMessage()));
    }

    private ResponseEntity<ErrorResponse> response(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(new ErrorResponse(message, status.value()));
    }
}
