package com.api.cursos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicação.
 *
 * <p>@SpringBootApplication é um atalho para três anotações:
 * - @Configuration: esta classe pode declarar beans
 * - @EnableAutoConfiguration: ativa a configuração automática do Spring Boot
 *   (detecta H2, JPA, MVC, etc. no classpath e configura automaticamente)
 * - @ComponentScan: varre o pacote atual e sub-pacotes em busca de
 *   @Service, @Repository, @Controller, @Component, etc.
 */
@SpringBootApplication
public class CursosApplication {

    public static void main(String[] args) {
        SpringApplication.run(CursosApplication.class, args);

        // URLs disponíveis após o boot:
        // Swagger UI  → http://localhost:8080/swagger-ui.html
        // H2 Console  → http://localhost:8080/h2-console
        // API Base    → http://localhost:8080/api
    }
}
