package com.api.cursos.service;

import com.api.cursos.contract.CrudOperations;
import com.api.cursos.dto.AlunoDTO;
import com.api.cursos.exception.BusinessException;
import com.api.cursos.exception.ResourceNotFoundException;
import com.api.cursos.model.Aluno;
import com.api.cursos.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Serviço responsável pelas regras de negócio relacionadas a Aluno.
 *
 * <p>Implementa {@link CrudOperations} com AlunoDTO e Long,
 * honrando o contrato definido na interface.
 *
 * <p>@Transactional garante que cada método rode dentro de uma transação:
 * se qualquer operação falhar, o banco reverte (rollback automático).
 */
@Service
@RequiredArgsConstructor // Lombok: injeta dependências pelo construtor (preferível a @Autowired)
@Transactional           // transação padrão para todos os métodos públicos desta classe
public class AlunoService implements CrudOperations<AlunoDTO, Long> {

    private final AlunoRepository alunoRepository;

    /**
     * Cria um novo aluno após validar unicidade de e-mail e matrícula acadêmica.
     */
    @Override
    public AlunoDTO criar(AlunoDTO dto) {
        // Regra de negócio: e-mail deve ser único no sistema
        if (alunoRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("E-mail já cadastrado: " + dto.getEmail());
        }

        // Regra de negócio: matrícula acadêmica deve ser única
        if (alunoRepository.existsByMatriculaAcademica(dto.getMatriculaAcademica())) {
            throw new BusinessException("Matrícula acadêmica já cadastrada: " + dto.getMatriculaAcademica());
        }

        Aluno aluno = toEntity(dto);
        Aluno salvo = alunoRepository.save(aluno); // persist + flush na transação
        return toDTO(salvo);
    }

    /**
     * Busca por ID — lança 404 se não existir.
     * readOnly = true: hint para o Hibernate não rastrear entidade (leve ganho de performance)
     */
    @Override
    @Transactional(readOnly = true)
    public AlunoDTO buscarPorId(Long id) {
        return toDTO(findOrThrow(id));
    }

    /**
     * Lista todos os alunos.
     */
    @Override
    @Transactional(readOnly = true)
    public List<AlunoDTO> listarTodos() {
        return alunoRepository.findAll()
                .stream()
                .map(this::toDTO)  // referência de método: equivale a a -> toDTO(a)
                .toList();         // Java 16+ imutável — preferível a collect(toList())
    }

    /**
     * Atualiza nome, e-mail e matrícula acadêmica de um aluno existente.
     * O ID nunca é alterado (identidade imutável).
     */
    @Override
    public AlunoDTO atualizar(Long id, AlunoDTO dto) {
        Aluno aluno = findOrThrow(id);

        // Valida unicidade do e-mail apenas se foi alterado
        if (!aluno.getEmail().equals(dto.getEmail()) && alunoRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("E-mail já em uso: " + dto.getEmail());
        }

        // Valida unicidade da matrícula acadêmica apenas se foi alterada
        if (!aluno.getMatriculaAcademica().equals(dto.getMatriculaAcademica())
                && alunoRepository.existsByMatriculaAcademica(dto.getMatriculaAcademica())) {
            throw new BusinessException("Matrícula acadêmica já em uso: " + dto.getMatriculaAcademica());
        }

        // Atualiza apenas os campos editáveis — ID e relações não são tocados
        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setMatriculaAcademica(dto.getMatriculaAcademica());

        // save() em entidade gerenciada (já tem ID) = UPDATE
        return toDTO(alunoRepository.save(aluno));
    }

    /**
     * Remove um aluno pelo ID. As matrículas associadas são deletadas
     * em cascata (CascadeType.ALL na entidade).
     */
    @Override
    public void deletar(Long id) {
        findOrThrow(id); // falha rápido antes de tentar deletar algo que não existe
        alunoRepository.deleteById(id);
    }

    // -------------------------------------------------------------------------
    // Métodos privados de suporte
    // -------------------------------------------------------------------------

    /**
     * Centraliza a busca por ID com lançamento da exceção adequada.
     * Evita duplicar o mesmo bloco orElseThrow em cada método.
     */
    private Aluno findOrThrow(Long id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aluno não encontrado com ID: " + id));
    }

    /** Converte Entity → DTO (caminho de saída: banco → cliente) */
    private AlunoDTO toDTO(Aluno aluno) {
        return AlunoDTO.builder()
                .id(aluno.getId())
                .nome(aluno.getNome())
                .email(aluno.getEmail())
                .matriculaAcademica(aluno.getMatriculaAcademica())
                .descricao(aluno.getDescricao()) // chama o método polimórfico da entidade
                .build();
    }

    /** Converte DTO → Entity (caminho de entrada: cliente → banco) */
    private Aluno toEntity(AlunoDTO dto) {
        Aluno aluno = new Aluno();
        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setMatriculaAcademica(dto.getMatriculaAcademica());
        return aluno;
    }
}
