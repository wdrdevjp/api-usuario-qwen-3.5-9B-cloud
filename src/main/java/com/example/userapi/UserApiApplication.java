package com.example.userapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe Principal da Aplicação - Spring Boot Application
 * Ponto de entrada da aplicação Spring Boot 3.x.
 */
@SpringBootApplication
public class UserApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserApiApplication.class, args);
        System.out.println("=================================================");
        System.out.println("API de Cadastro de Usuário - Spring Boot 3.x");
        System.out.println("=================================================");
        System.out.println("Iniciando com Clean Architecture...");
        System.out.println("=================================================");
    }
}
