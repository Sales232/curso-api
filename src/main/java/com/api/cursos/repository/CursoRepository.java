package com.api.cursos.repository;

import com.api.cursos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositório de acesso a dados para Curso.
 */
@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

    // SELECT * FROM cursos WHERE codigo = ?
    Optional<Curso> findByCodigo(String codigo);

    // SELECT COUNT(*) > 0 FROM cursos WHERE codigo = ?
    boolean existsByCodigo(String codigo);
}
