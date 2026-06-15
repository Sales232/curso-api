package com.api.cursos.repository;

import com.api.cursos.enums.StatusMatricula;
import com.api.cursos.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositório de acesso a dados para Matricula.
 */
@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    // Todas as matrículas de um aluno específico
    List<Matricula> findByAlunoId(Long alunoId);

    // Todas as matrículas de um curso específico
    List<Matricula> findByCursoId(Long cursoId);

    /**
     * Verifica se já existe matrícula para o par aluno+curso.
     * Usado para evitar duplicidade antes de persistir.
     * Derivado automaticamente: EXISTS (SELECT ... WHERE aluno_id=? AND curso_id=?)
     */
    boolean existsByAlunoIdAndCursoId(Long alunoId, Long cursoId);

    /**
     * JPQL explícito: busca matrículas de um aluno filtrando por status.
     * Útil para listar apenas cursos ATIVOS ou CONCLUÍDOS de um aluno.
     *
     * @param alunoId ID do aluno
     * @param status  status desejado (ATIVA, TRANCADA, CONCLUIDA)
     */
    @Query("SELECT m FROM Matricula m WHERE m.aluno.id = :alunoId AND m.status = :status")
    List<Matricula> findByAlunoIdAndStatus(
            @Param("alunoId") Long alunoId,
            @Param("status") StatusMatricula status
    );

    // Conta quantos alunos estão ATIVOS em um curso — usado para popular totalAlunosAtivos no CursoDTO
    long countByCursoIdAndStatus(Long cursoId, StatusMatricula status);
}
