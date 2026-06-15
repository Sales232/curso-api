package com.api.cursos.controller;

import com.api.cursos.dto.CursoDTO;
import com.api.cursos.service.CursoService;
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
 * Controller responsável pelos endpoints HTTP de Curso.
 * Mesma separação de responsabilidades do AlunoController:
 * apenas delega ao Service, sem qualquer regra de negócio.
 */
@RestController
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
@Tag(name = "Cursos", description = "Operações de gerenciamento de cursos")
public class CursoController {

    private final CursoService cursoService;

    /**
     * POST /api/cursos
     */
    @Operation(
        summary = "Cadastrar curso",
        responses = {
            @ApiResponse(responseCode = "201", description = "Curso criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "422", description = "Código já cadastrado")
        }
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CursoDTO criar(@RequestBody @Valid CursoDTO dto) {
        return cursoService.criar(dto);
    }

    /**
     * GET /api/cursos/{id}
     */
    @Operation(summary = "Buscar curso por ID")
    @GetMapping("/{id}")
    public CursoDTO buscarPorId(
            @Parameter(description = "ID do curso") @PathVariable Long id) {
        return cursoService.buscarPorId(id);
    }

    /**
     * GET /api/cursos
     */
    @Operation(summary = "Listar todos os cursos")
    @GetMapping
    public List<CursoDTO> listarTodos() {
        return cursoService.listarTodos();
    }

    /**
     * PUT /api/cursos/{id}
     */
    @Operation(summary = "Atualizar curso")
    @PutMapping("/{id}")
    public CursoDTO atualizar(
            @Parameter(description = "ID do curso") @PathVariable Long id,
            @RequestBody @Valid CursoDTO dto) {
        return cursoService.atualizar(id, dto);
    }

    /**
     * DELETE /api/cursos/{id}
     */
    @Operation(summary = "Remover curso")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(
            @Parameter(description = "ID do curso") @PathVariable Long id) {
        cursoService.deletar(id);
    }
}
