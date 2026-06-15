package com.api.cursos;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuração global da documentação OpenAPI (Swagger UI).
 *
 * <p>@Configuration indica ao Spring que esta classe contém
 * definições de beans a serem registrados no contexto da aplicação.
 */
@Configuration
public class SwaggerConfig {

    /**
     * @Bean registra este método como produtor de um bean gerenciado pelo Spring.
     * O SpringDoc o detecta automaticamente e usa para configurar o Swagger UI.
     */
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gerenciamento de Cursos")
                        .version("1.0.0")
                        .description("""
                                API REST para gerenciamento de alunos, cursos e matrículas.
                                
                                Funcionalidades:
                                - Cadastro, consulta, atualização e exclusão de Alunos
                                - Cadastro, consulta, atualização e exclusão de Cursos
                                - Matrícula de alunos em cursos com controle de status
                                
                                Banco de dados: H2 (em memória) — Console: /h2-console
                                """)
                        .contact(new Contact()
                                .name("Equipe de Desenvolvimento")
                                .email("dev@cursos.com"))
                );
    }
}
