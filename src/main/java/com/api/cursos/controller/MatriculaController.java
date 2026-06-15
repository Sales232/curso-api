package com.api.cursos.controller;

import com.api.cursos.dto.MatriculaDTO;
import com.api.cursos.service.MatriculaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller responsável pelos endpoints HTTP de Matricula.
 *
 * <p>Além do CRUD padrão, expõe dois endpoints de consulta filtrada:
 * por aluno e por curso — úteis para navegação entre recursos.
 */
@RestController
@RequestMapping("/api/matriculas")
@RequiredArgsConstructor
@Tag(name = "Matrículas", description = "Operações de matrícula entre alunos e cursos")
public class MatriculaController {

    private final MatriculaService matriculaService;

    /**
     * POST /api/matriculas
     * Matricula um aluno em um curso. Corpo: { alunoId, cursoId }
     */
    @Operation(
        summary = "Matricular aluno em curso",
        responses = {
            @ApiResponse(responseCode = "201", description = "Matrícula criada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Aluno ou curso não encontrado"),
            @ApiResponse(responseCode = "422", description = "Aluno já matriculado no curso")
        }
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatriculaDTO criar(@RequestBody @Valid MatriculaDTO dto) {
        return matriculaService.criar(dto);
    }

    /**
     * GET /api/matriculas/{id}
     */
    @Operation(summary = "Buscar matrícula por ID")
    @GetMapping("/{id}")
    public MatriculaDTO buscarPorId(
            @Parameter(description = "ID da matrícula") @PathVariable Long id) {
        return matriculaService.buscarPorId(id);
    }

    /**
     * GET /api/matriculas
     */
    @Operation(summary = "Listar todas as matrículas")
    @GetMapping
    public List<MatriculaDTO> listarTodos() {
        return matriculaService.listarTodos();
    }

    /**
     * PUT /api/matriculas/{id}
     * Permite atualizar apenas o STATUS da matrícula (ATIVA, TRANCADA, CONCLUIDA).
     */
    @Operation(
        summary = "Atualizar status da matrícula",
        description = "Permite alterar o status: ATIVA, TRANCADA ou CONCLUIDA. Matrículas CONCLUIDAS não podem ser alteradas."
    )
    @PutMapping("/{id}")
    public MatriculaDTO atualizar(
            @Parameter(description = "ID da matrícula") @PathVariable Long id,
            @RequestBody MatriculaDTO dto) {
        return matriculaService.atualizar(id, dto);
    }

    /**
     * DELETE /api/matriculas/{id}
     */
    @Operation(summary = "Cancelar matrícula")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(
            @Parameter(description = "ID da matrícula") @PathVariable Long id) {
        matriculaService.deletar(id);
    }

    /**
     * GET /api/matriculas/aluno/{alunoId}
     * Endpoint extra: lista todas as matrículas de um aluno específico.
     * Útil para exibir o histórico acadêmico de um aluno.
     */
    @Operation(summary = "Listar matrículas por aluno")
    @GetMapping("/aluno/{alunoId}")
    public List<MatriculaDTO> listarPorAluno(
            @Parameter(description = "ID do aluno") @PathVariable Long alunoId) {
        return matriculaService.listarPorAluno(alunoId);
    }

    /**
     * GET /api/matriculas/curso/{cursoId}
     * Endpoint extra: lista todos os alunos matriculados em um curso.
     * Útil para gerar lista de presença ou relatório de turma.
     */
    @Operation(summary = "Listar matrículas por curso")
    @GetMapping("/curso/{cursoId}")
    public List<MatriculaDTO> listarPorCurso(
            @Parameter(description = "ID do curso") @PathVariable Long cursoId) {
        return matriculaService.listarPorCurso(cursoId);
    }
}
