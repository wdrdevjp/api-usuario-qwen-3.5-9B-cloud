package com.example.userapi.exception;

/**
 * Exceção específica quando tenta cadastrar um usuário com email duplicado
 */
public class UserAlreadyExistsException extends ApiException {

    public UserAlreadyExistsException(String message) {
        super("USER_ALREADY_EXISTS", message);
    }
}
