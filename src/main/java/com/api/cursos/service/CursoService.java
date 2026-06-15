package com.api.cursos.service;

import com.api.cursos.contract.CrudOperations;
import com.api.cursos.dto.CursoDTO;
import com.api.cursos.enums.StatusMatricula;
import com.api.cursos.exception.BusinessException;
import com.api.cursos.exception.ResourceNotFoundException;
import com.api.cursos.model.Curso;
import com.api.cursos.repository.CursoRepository;
import com.api.cursos.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Serviço responsável pelas regras de negócio de Curso.
 * Segue o mesmo padrão de AlunoService, implementando CrudOperations.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class CursoService implements CrudOperations<CursoDTO, Long> {

    private final CursoRepository cursoRepository;

    // Necessário para calcular totalAlunosAtivos no DTO de resposta
    private final MatriculaRepository matriculaRepository;

    /**
     * Cria novo curso após validar unicidade do código.
     */
    @Override
    public CursoDTO criar(CursoDTO dto) {
        if (cursoRepository.existsByCodigo(dto.getCodigo())) {
            throw new BusinessException("Código de curso já cadastrado: " + dto.getCodigo());
        }

        Curso curso = toEntity(dto);
        return toDTO(cursoRepository.save(curso));
    }

    @Override
    @Transactional(readOnly = true)
    public CursoDTO buscarPorId(Long id) {
        return toDTO(findOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<CursoDTO> listarTodos() {
        return cursoRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    /**
     * Atualiza um curso. O código só pode ser alterado se não houver conflito.
     */
    @Override
    public CursoDTO atualizar(Long id, CursoDTO dto) {
        Curso curso = findOrThrow(id);

        // Valida código apenas se foi alterado
        if (!curso.getCodigo().equals(dto.getCodigo()) && cursoRepository.existsByCodigo(dto.getCodigo())) {
            throw new BusinessException("Código já em uso: " + dto.getCodigo());
        }

        curso.setNome(dto.getNome());
        curso.setCodigo(dto.getCodigo());
        curso.setDescricao(dto.getDescricao());
        curso.setCargaHorariaHoras(dto.getCargaHorariaHoras());

        return toDTO(cursoRepository.save(curso));
    }

    /**
     * Remove um curso. As matrículas associadas são removidas em cascata.
     */
    @Override
    public void deletar(Long id) {
        findOrThrow(id);
        cursoRepository.deleteById(id);
    }

    // -------------------------------------------------------------------------
    // Métodos privados de suporte
    // -------------------------------------------------------------------------

    private Curso findOrThrow(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado com ID: " + id));
    }

    private CursoDTO toDTO(Curso curso) {
        // Conta alunos ativos para enriquecer o DTO de resposta
        int ativos = (int) matriculaRepository.countByCursoIdAndStatus(curso.getId(), StatusMatricula.ATIVA);

        return CursoDTO.builder()
                .id(curso.getId())
                .nome(curso.getNome())
                .codigo(curso.getCodigo())
                .descricao(curso.getDescricao())
                .cargaHorariaHoras(curso.getCargaHorariaHoras())
                .totalAlunosAtivos(ativos) // informação calculada — não vem do DTO de entrada
                .build();
    }

    private Curso toEntity(CursoDTO dto) {
        Curso curso = new Curso();
        curso.setNome(dto.getNome());
        curso.setCodigo(dto.getCodigo());
        curso.setDescricao(dto.getDescricao());
        curso.setCargaHorariaHoras(dto.getCargaHorariaHoras());
        return curso;
    }
}
