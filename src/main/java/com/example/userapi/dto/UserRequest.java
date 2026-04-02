package com.example.userapi.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO de Requisição - Camada de Apresentação (Request Layer)
 * Representa os dados recebidos da API para cadastro de usuário.
 */
public class UserRequest {

    @NotBlank(message = "O nome do usuário é obrigatório")
    private String name;

    @NotBlank(message = "O email é obrigatório")
    @Email(message = "O formato do email é inválido")
    private String email;

    // Getters and Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
