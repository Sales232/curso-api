package com.api.cursos.repository;

import com.api.cursos.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositório de acesso a dados para Aluno.
 *
 * <p>JpaRepository<Aluno, Long> já fornece:
 * save, findById, findAll, deleteById, count, existsById, etc.
 *
 * <p>Os métodos abaixo são "query methods" — o Spring Data deriva o SQL
 * automaticamente a partir do nome do método, sem nenhuma linha de query.
 */
@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Long> {

    // SELECT * FROM alunos WHERE email = ?
    Optional<Aluno> findByEmail(String email);

    // SELECT * FROM alunos WHERE matricula_academica = ?
    Optional<Aluno> findByMatriculaAcademica(String matriculaAcademica);

    // SELECT COUNT(*) > 0 FROM alunos WHERE email = ?
    boolean existsByEmail(String email);

    // SELECT COUNT(*) > 0 FROM alunos WHERE matricula_academica = ?
    boolean existsByMatriculaAcademica(String matriculaAcademica);
}
