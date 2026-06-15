package com.api.cursos.controller;

import com.api.cursos.dto.AlunoDTO;
import com.api.cursos.service.AlunoService;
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
 * Controller responsável pelos endpoints HTTP de Aluno.
 *
 * <p>Responsabilidade única: receber a requisição, delegar ao Service
 * e retornar a resposta HTTP adequada. Nenhuma regra de negócio aqui.
 *
 * <p>@RestController = @Controller + @ResponseBody:
 * toda resposta é serializada como JSON automaticamente.
 */
@RestController
@RequestMapping("/api/alunos")
@RequiredArgsConstructor
@Tag(name = "Alunos", description = "Operações de gerenciamento de alunos")
public class AlunoController {

    private final AlunoService alunoService;

    /**
     * POST /api/alunos
     * Cadastra um novo aluno. Retorna 201 Created com o recurso criado.
     *
     * @Valid → aciona o Bean Validation no DTO antes de entrar no método
     * @RequestBody → desserializa o JSON da requisição para AlunoDTO
     */
    @Operation(
        summary = "Cadastrar aluno",
        description = "Cria um novo aluno no sistema",
        responses = {
            @ApiResponse(responseCode = "201", description = "Aluno criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "422", description = "E-mail ou matrícula já cadastrados")
        }
    )
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED) // retorna 201 em vez do padrão 200
    public AlunoDTO criar(@RequestBody @Valid AlunoDTO dto) {
        return alunoService.criar(dto);
    }

    /**
     * GET /api/alunos/{id}
     * Retorna um aluno pelo ID. 404 se não encontrado (lançado no Service).
     */
    @Operation(summary = "Buscar aluno por ID")
    @GetMapping("/{id}")
    public AlunoDTO buscarPorId(
            @Parameter(description = "ID do aluno") @PathVariable Long id) {
        return alunoService.buscarPorId(id);
    }

    /**
     * GET /api/alunos
     * Lista todos os alunos cadastrados.
     */
    @Operation(summary = "Listar todos os alunos")
    @GetMapping
    public List<AlunoDTO> listarTodos() {
        return alunoService.listarTodos();
    }

    /**
     * PUT /api/alunos/{id}
     * Atualiza todos os dados de um aluno existente.
     */
    @Operation(summary = "Atualizar aluno")
    @PutMapping("/{id}")
    public AlunoDTO atualizar(
            @Parameter(description = "ID do aluno") @PathVariable Long id,
            @RequestBody @Valid AlunoDTO dto) {
        return alunoService.atualizar(id, dto);
    }

    /**
     * DELETE /api/alunos/{id}
     * Remove um aluno. Retorna 204 No Content (sem corpo na resposta).
     */
    @Operation(summary = "Remover aluno")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(
            @Parameter(description = "ID do aluno") @PathVariable Long id) {
        alunoService.deletar(id);
    }
}
