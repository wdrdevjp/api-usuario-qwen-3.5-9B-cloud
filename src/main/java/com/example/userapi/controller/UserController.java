package com.example.userapi.controller;

import com.example.userapi.dto.UserRequest;
import com.example.userapi.dto.UserResponse;
import com.example.userapi.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller de Usuário - Camada de Apresentação (Controller Layer)
 * Expõe os endpoints REST para a API de cadastro de usuários.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Endpoint para cadastro de novo usuário.
     * Método POST - Criação de recurso.
     *
     * @param request DTO contendo os dados do usuário (nome e email)
     * @return ResponseEntity com o usuário criado (status 201 Created)
     */
    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        log.info("Recebida requisição POST para criação de usuário. Email: {}", request.getEmail());

        try {
            UserResponse response = userService.createUser(request);

            // Retorna 201 Created para recursos criados com sucesso
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (Exception ex) {
            // Erros são capturados pelo GlobalExceptionHandler
            log.error("Erro durante criação de usuário", ex);
            throw ex; // Deixa ser tratado pelo @ControllerAdvice
        }
    }

    /**
     * Endpoint para buscar usuário pelo ID.
     * Método GET - Leitura de recurso.
     *
     * @param id O ID do usuário
     * @return ResponseEntity com o usuário encontrado (status 200 OK) ou 404 Not Found
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        log.info("Recebida requisição GET para busca de usuário. ID: {}", id);

        try {
            UserResponse response = userService.getUserById(id);

            // Retorna 200 OK para recurso encontrado
            return ResponseEntity.status(HttpStatus.OK).body(response);

        } catch (Exception ex) {
            // Erros são capturados pelo GlobalExceptionHandler
            log.error("Erro durante busca de usuário", ex);
            throw ex;
        }
    }

    /**
     * Endpoint para verificar se um usuário existe.
     * Útil para validações externas.
     *
     * @param id O ID do usuário
     * @return true se existir, false caso contrário
     */
    @GetMapping("/{id}/exists")
    public ResponseEntity<Boolean> userExists(@PathVariable Long id) {
        log.info("Recebida requisição para verificar existência de usuário. ID: {}", id);

        Boolean exists = userService.userExistsById(id);
        return ResponseEntity.ok(exists);
    }
}
