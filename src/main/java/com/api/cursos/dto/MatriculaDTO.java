package com.api.cursos.dto;

import com.api.cursos.enums.StatusMatricula;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

/**
 * DTO de transferência para a entidade Matricula.
 *
 * <p>Na criação (POST), o cliente envia apenas alunoId e cursoId.
 * dataMatricula e status são definidos automaticamente pelo Service.
 * Na resposta (GET), todos os campos são retornados.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Dados de uma matrícula")
public class MatriculaDTO {

    @Schema(description = "ID gerado automaticamente", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @NotNull(message = "ID do aluno é obrigatório")
    @Schema(description = "ID do aluno a ser matriculado", example = "1")
    private Long alunoId;

    @NotNull(message = "ID do curso é obrigatório")
    @Schema(description = "ID do curso na qual o aluno será matriculado", example = "1")
    private Long cursoId;

    // Campos de resposta — somente leitura pelo cliente
    @Schema(description = "Nome do aluno (somente leitura)", accessMode = Schema.AccessMode.READ_ONLY)
    private String nomeAluno;

    @Schema(description = "Nome do curso (somente leitura)", accessMode = Schema.AccessMode.READ_ONLY)
    private String nomeCurso;

    @Schema(description = "Data da matrícula (somente leitura)", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDate dataMatricula;

    @Schema(description = "Status atual da matrícula", example = "ATIVA")
    private StatusMatricula status;
}
