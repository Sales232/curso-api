package com.api.cursos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

/**
 * DTO (Data Transfer Object) para Aluno.
 *
 * <p>Por que DTO e não a Entity diretamente?
 * - Protege atributos internos da entidade (ex: lista de matrículas)
 * - Permite validar entrada sem acoplamento à camada de persistência
 * - Facilita versionar a API sem alterar o modelo de domínio
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder // permite construção fluente: AlunoDTO.builder().nome("...").build()
@Schema(description = "Dados de um aluno")
public class AlunoDTO {

    // Presente apenas nas respostas (GET/POST/PUT) — nulo na criação
    @Schema(description = "ID gerado automaticamente", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Nome é obrigatório")
    @Schema(description = "Nome completo do aluno", example = "João Silva")
    private String nome;

    @NotBlank(message = "E-mail é obrigatório")
    @Email(message = "Formato de e-mail inválido")
    @Schema(description = "E-mail único do aluno", example = "joao@email.com")
    private String email;

    @NotBlank(message = "Matrícula acadêmica é obrigatória")
    // Formato: 4 dígitos de ano + 3 dígitos de sequência — ex: "2024001"
    @Pattern(regexp = "\\d{4}\\d{3}", message = "Matrícula deve ter 7 dígitos numéricos")
    @Schema(description = "Código único da matrícula acadêmica", example = "2024001")
    private String matriculaAcademica;

    // Campo extra de leitura: retorna a descrição polimórfica da entidade
    @Schema(description = "Descrição formatada (somente leitura)", accessMode = Schema.AccessMode.READ_ONLY)
    private String descricao;
}
