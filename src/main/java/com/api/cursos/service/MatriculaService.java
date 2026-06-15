package com.api.cursos.service;

import com.api.cursos.contract.CrudOperations;
import com.api.cursos.dto.MatriculaDTO;
import com.api.cursos.enums.StatusMatricula;
import com.api.cursos.exception.BusinessException;
import com.api.cursos.exception.ResourceNotFoundException;
import com.api.cursos.model.Aluno;
import com.api.cursos.model.Curso;
import com.api.cursos.model.Matricula;
import com.api.cursos.repository.AlunoRepository;
import com.api.cursos.repository.CursoRepository;
import com.api.cursos.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

/**
 * Serviço responsável pelas regras de negócio de Matricula.
 *
 * <p>É o service mais complexo pois coordena dois aggregates:
 * precisa buscar Aluno e Curso antes de criar a Matricula,
 * e validar regras que envolvem ambos.
 */
@Service
@RequiredArgsConstructor
@Transactional
public class MatriculaService implements CrudOperations<MatriculaDTO, Long> {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;

    /**
     * Cria uma matrícula após:
     * 1. Verificar que o Aluno existe
     * 2. Verificar que o Curso existe
     * 3. Validar que não existe matrícula duplicada para o par aluno+curso
     */
    @Override
    public MatriculaDTO criar(MatriculaDTO dto) {
        // Busca as entidades — lança 404 se qualquer uma não existir
        Aluno aluno = alunoRepository.findById(dto.getAlunoId())
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado com ID: " + dto.getAlunoId()));

        Curso curso = cursoRepository.findById(dto.getCursoId())
                .orElseThrow(() -> new ResourceNotFoundException("Curso não encontrado com ID: " + dto.getCursoId()));

        // Regra de negócio: um aluno não pode se matricular duas vezes no mesmo curso
        if (matriculaRepository.existsByAlunoIdAndCursoId(aluno.getId(), curso.getId())) {
            throw new BusinessException(
                    "Aluno '" + aluno.getNome() + "' já está matriculado no curso '" + curso.getNome() + "'"
            );
        }

        // Monta a entidade Matricula preenchendo os campos de negócio automaticamente
        Matricula matricula = new Matricula();
        matricula.setAluno(aluno);
        matricula.setCurso(curso);
        matricula.setDataMatricula(LocalDate.now()); // data atual no momento da criação
        matricula.setStatus(StatusMatricula.ATIVA);  // toda matrícula começa ATIVA

        return toDTO(matriculaRepository.save(matricula));
    }

    @Override
    @Transactional(readOnly = true)
    public MatriculaDTO buscarPorId(Long id) {
        return toDTO(findOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MatriculaDTO> listarTodos() {
        return matriculaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    /**
     * Atualização de matrícula: permite apenas alterar o STATUS.
     * Aluno e curso não podem ser trocados — isso seria uma nova matrícula.
     */
    @Override
    public MatriculaDTO atualizar(Long id, MatriculaDTO dto) {
        Matricula matricula = findOrThrow(id);

        // Valida que o status informado não é nulo
        if (dto.getStatus() == null) {
            throw new BusinessException("Status da matrícula é obrigatório para atualização");
        }

        // Regra de negócio: uma matrícula CONCLUIDA não pode ser reativada
        if (matricula.getStatus() == StatusMatricula.CONCLUIDA) {
            throw new BusinessException("Matrícula concluída não pode ser alterada");
        }

        matricula.setStatus(dto.getStatus());
        return toDTO(matriculaRepository.save(matricula));
    }

    /**
     * Remove uma matrícula pelo ID.
     */
    @Override
    public void deletar(Long id) {
        findOrThrow(id);
        matriculaRepository.deleteById(id);
    }

    /**
     * Lista todas as matrículas de um aluno específico.
     * Endpoint extra além do CRUD padrão.
     */
    @Transactional(readOnly = true)
    public List<MatriculaDTO> listarPorAluno(Long alunoId) {
        // Valida que o aluno existe antes de listar
        if (!alunoRepository.existsById(alunoId)) {
            throw new ResourceNotFoundException("Aluno não encontrado com ID: " + alunoId);
        }
        return matriculaRepository.findByAlunoId(alunoId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    /**
     * Lista todas as matrículas de um curso específico.
     */
    @Transactional(readOnly = true)
    public List<MatriculaDTO> listarPorCurso(Long cursoId) {
        if (!cursoRepository.existsById(cursoId)) {
            throw new ResourceNotFoundException("Curso não encontrado com ID: " + cursoId);
        }
        return matriculaRepository.findByCursoId(cursoId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // -------------------------------------------------------------------------
    // Métodos privados de suporte
    // -------------------------------------------------------------------------

    private Matricula findOrThrow(Long id) {
        return matriculaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada com ID: " + id));
    }

    /**
     * Converte Matricula → MatriculaDTO.
     * Popula nomeAluno e nomeCurso para facilitar leitura sem precisar de joins extras.
     */
    private MatriculaDTO toDTO(Matricula m) {
        return MatriculaDTO.builder()
                .id(m.getId())
                .alunoId(m.getAluno().getId())
                .cursoId(m.getCurso().getId())
                .nomeAluno(m.getAluno().getNome())   // desnormalizado no DTO para conveniência
                .nomeCurso(m.getCurso().getNome())   // idem
                .dataMatricula(m.getDataMatricula())
                .status(m.getStatus())
                .build();
    }
}
