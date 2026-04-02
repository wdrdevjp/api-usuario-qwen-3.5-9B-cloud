package com.example.userapi.exception;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Global Exception Handler - Camada de Tratamento de Erros
 * Centraliza o tratamento de todas as exceções da API.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Trata exceções de validação (Bean Validation)
     * Acionado quando os campos do DTO são inválidos
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, Object>> handleValidationException(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            String fieldName = error.getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Validação falhou", Map.of("errors", convertToStringMap(errors)));
    }

    /**
     * Trata exceções de validação genérica (ConstraintViolationException)
     */
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, Object>> handleConstraintViolationException(
            ConstraintViolationException ex) {

        Map<String, String> errors = new HashMap<>();
        var violationMessages = ex.getConstraintViolations()
                .stream()
                .map(violation -> violation.getMessage())
                .collect(Collectors.toList());

        String errorSummary = String.join("; ", violationMessages);

        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Dados inválidos fornecidos", Map.of("message", errorSummary));
    }

    /**
     * Trata exceções de formato de número
     */
    @ExceptionHandler(InvalidFormatException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, Object>> handleInvalidFormatException(
            InvalidFormatException ex) {

        String message = "Erro ao converter valor: " + ex.getMessage();
        return buildErrorResponse(HttpStatus.BAD_REQUEST, "Formato de dado inválido", Map.of("message", message));
    }

    /**
     * Trata exceções específicas do domínio (email duplicado, usuário não encontrado)
     */
    @ExceptionHandler(UserAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<Map<String, Object>> handleUserAlreadyExistsException(
            UserAlreadyExistsException ex) {

        return buildErrorResponse(
                HttpStatus.CONFLICT,
                "Usuário com este email já existe",
                Map.of("message", getMessage(ex), "errorCode", ex.getErrorCode()));
    }

    /**
     * Trata exceções de usuário não encontrado
     */
    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<Map<String, Object>> handleUserNotFoundException(
            UserNotFoundException ex) {

        return buildErrorResponse(
                HttpStatus.NOT_FOUND,
                "Usuário não encontrado",
                Map.of("message", getMessage(ex), "errorCode", ex.getErrorCode()));
    }

    /**
     * Trata todas as exceções desconhecidas (não tratadas explicitamente)
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<Map<String, Object>> handleGenericException(
            Exception ex) {

        String message = "Erro interno do servidor: " + getGenericMessage(ex);
        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Erro interno do servidor",
                Map.of("message", message, "errorCode", "INTERNAL_ERROR"));
    }

    /**
     * Cria a resposta de erro padrão
     */
    private ResponseEntity<Map<String, Object>> buildErrorResponse(
            HttpStatus status, String error, Map<String, Object> details) {

        Map<String, Object> response = new HashMap<>();
        response.put("status", status.value());
        response.put("error", error);

        if (details != null && !details.isEmpty()) {
            response.putAll(details);
        }

        return ResponseEntity.status(status).body(response);
    }

    /**
     * Extrai a mensagem detalhada da exceção (para ApiException)
     */
    private String getMessage(ApiException ex) {
        return ex.getMessage() != null ? ex.getMessage() : "Erro: " + ex.getErrorCode();
    }

    /**
     * Extrai a mensagem de uma exceção genérica Exception
     */
    private String getGenericMessage(Exception ex) {
        String message = ex.getMessage();
        // Mantém apenas o primeiro segmento do stack trace para evitar mensagens muito longas
        if (message != null && message.contains("\n")) {
            return message.substring(0, Math.min(message.indexOf('\n'), 200)) + "...";
        }
        return message;
    }

    /**
     * Converte Map<String, String> para String (para evitar problemas de tipo genérico)
     */
    @SuppressWarnings("unchecked")
    private Map<String, Object> convertToStringMap(Map<String, String> inputMap) {
        Map<String, Object> outputMap = new HashMap<>();
        for (Map.Entry<String, String> entry : inputMap.entrySet()) {
            outputMap.put(entry.getKey(), entry.getValue());
        }
        return outputMap;
    }
}
