package com.example.userapi.repository;

import com.example.userapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository de Usuário - Camada de Persistência (Repository Layer)
 * Estende JpaRepository para fornecer operações CRUD básicas e consultas customizadas.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Verifica se já existe um usuário com o email informado.
     * Método personalizado para validar email duplicado.
     *
     * @param email O email a ser verificado
     * @return true se o email existir, false caso contrário
     */
    boolean existsByEmail(String email);

    /**
     * Encontra um usuário pelo email (usado em operações customizadas).
     *
     * @param email O email do usuário
     * @return Optional contendo o usuário ou vazio se não encontrado
     */
    Optional<User> findByEmail(String email);

    /**
     * Verifica se existe um usuário pelo ID.
     *
     * @param id O ID do usuário
     * @return true se existir, false caso contrário
     */
    boolean existsById(Long id);
}
