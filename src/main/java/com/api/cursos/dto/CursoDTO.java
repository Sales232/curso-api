package com.api.cursos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.*;

/**
 * DTO de transferência para a entidade Curso.
 * Separa o contrato da API do modelo de persistência.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Dados de um curso")
public class CursoDTO {

    @Schema(description = "ID gerado automaticamente", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotBlank(message = "Nome do curso é obrigatório")
    @Schema(description = "Nome do curso", example = "Desenvolvimento de Software")
    private String nome;

    @NotBlank(message = "Código do curso é obrigatório")
    // Formato: 2-3 letras maiúsculas + 3 dígitos — ex: "CS101", "MKT202"
    @Pattern(regexp = "[A-Z]{2,3}\\d{3}", message = "Código deve ter 2-3 letras maiúsculas seguidas de 3 dígitos")
    @Schema(description = "Código único do curso", example = "CS101")
    private String codigo;

    @Schema(description = "Descrição detalhada do curso", example = "Curso voltado para back-end com Java")
    private String descricao;

    @NotNull(message = "Carga horária é obrigatória")
    @Min(value = 1, message = "Carga horária deve ser de ao menos 1 hora")
    @Schema(description = "Carga horária em horas", example = "80")
    private Integer cargaHorariaHoras;

    // Quantidade de alunos com matrícula ATIVA — calculado no Service, leitura apenas
    @Schema(description = "Quantidade de alunos ativos no curso", accessMode = Schema.AccessMode.READ_ONLY)
    private Integer totalAlunosAtivos;
}
