package com.example.userapi.service;

import com.example.userapi.dto.UserRequest;
import com.example.userapi.dto.UserResponse;
import com.example.userapi.exception.UserAlreadyExistsException;
import com.example.userapi.exception.UserNotFoundException;
import com.example.userapi.model.User;
import com.example.userapi.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Serviço de Usuário - Camada de Negócio (Service Layer)
 * Contém toda a lógica de negócio relacionada aos usuários.
 */
@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserRepository userRepository;

    /**
     * Cria um novo usuário com validação completa.
     *
     * @param request DTO contendo os dados do usuário
     * @return DTO com a resposta (inclui ID gerado)
     */
    public UserResponse createUser(UserRequest request) {
        log.info("Criando novo usuário: email={}, nome={}", request.getEmail(), request.getName());

        // Verifica se o email já existe no sistema (validação de negócio)
        if (userRepository.existsByEmail(request.getEmail())) {
            String message = "Usuário com email '" + request.getEmail() + "' já existe. Por favor, use um email diferente.";
            log.warn(message);
            throw new UserAlreadyExistsException(message);
        }

        // Converte DTO para Entidade
        User user = convertToEntity(request);

        // Persiste no banco de dados
        User savedUser = userRepository.save(user);

        log.info("Usuário criado com sucesso! ID={}, email={}", savedUser.getId(), savedUser.getEmail());

        return convertToResponse(savedUser);
    }

    /**
     * Busca um usuário pelo ID.
     *
     * @param id O ID do usuário
     * @return DTO com os dados do usuário
     * @throws UserNotFoundException Se o usuário não for encontrado
     */
    public UserResponse getUserById(Long id) {
        log.info("Buscando usuário pelo ID: {}", id);

        Optional<User> userOptional = userRepository.findById(id);

        if (userOptional.isEmpty()) {
            String message = "Usuário com ID " + id + " não encontrado.";
            log.warn(message);
            throw new UserNotFoundException(id);
        }

        return convertToResponse(userOptional.get());
    }

    /**
     * Verifica se um usuário existe pelo ID.
     *
     * @param id O ID do usuário
     * @return true se existir, false caso contrário
     */
    public boolean userExistsById(Long id) {
        log.info("Verificando existência de usuário pelo ID: {}", id);
        return userRepository.existsById(id);
    }

    /**
     * Converte UserRequest para Entidade User.
     */
    private User convertToEntity(UserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        return user;
    }

    /**
     * Converte Entidade User para DTO UserResponse.
     */
    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        return response;
    }

    /**
     * Limpa o banco de dados (útil para testes).
     */
    public void clearAllData() {
        userRepository.deleteAll();
        log.info("Banco de dados limpo");
    }
}
