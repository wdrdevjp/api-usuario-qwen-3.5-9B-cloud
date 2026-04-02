package com.example.userapi.exception;

/**
 * Exceção específica quando tenta acessar um usuário inexistente
 */
public class UserNotFoundException extends ApiException {

    private final Long userId;

    public UserNotFoundException(Long userId) {
        super("USER_NOT_FOUND", "Usuário com ID " + userId + " não encontrado");
        this.userId = userId;
    }

    public Long getUserId() {
        return userId;
    }
}
