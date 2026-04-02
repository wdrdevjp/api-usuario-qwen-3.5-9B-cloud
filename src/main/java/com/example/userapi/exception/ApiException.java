package com.example.userapi.exception;

/**
 * Exceção genérica para erros da API
 */
public class ApiException extends RuntimeException {

    private final String errorCode;

    public ApiException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
