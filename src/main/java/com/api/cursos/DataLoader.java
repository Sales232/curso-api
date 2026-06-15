package com.api.cursos;

import com.api.cursos.enums.StatusMatricula;
import com.api.cursos.model.Aluno;
import com.api.cursos.model.Curso;
import com.api.cursos.model.Matricula;
import com.api.cursos.repository.AlunoRepository;
import com.api.cursos.repository.CursoRepository;
import com.api.cursos.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * Carga de dados de exemplo executada automaticamente ao subir a aplicação.
 *
 * <p>CommandLineRunner: interface Spring que executa o método run()
 * após o contexto estar completamente inicializado.
 *
 * <p>@Slf4j: Lombok gera automaticamente um logger (log.info, log.error, etc.)
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;

    @Override
    public void run(String... args) {
        log.info("=== Iniciando carga de dados de exemplo ===");

        // Criação de alunos de exemplo
        Aluno aluno1 = new Aluno();
        aluno1.setNome("Maria Oliveira");
        aluno1.setEmail("maria@email.com");
        aluno1.setMatriculaAcademica("2024001");
        alunoRepository.save(aluno1);

        Aluno aluno2 = new Aluno();
        aluno2.setNome("Carlos Pereira");
        aluno2.setEmail("carlos@email.com");
        aluno2.setMatriculaAcademica("2024002");
        alunoRepository.save(aluno2);

        Aluno aluno3 = new Aluno();
        aluno3.setNome("Ana Costa");
        aluno3.setEmail("ana@email.com");
        aluno3.setMatriculaAcademica("2024003");
        alunoRepository.save(aluno3);

        // Criação de cursos de exemplo
        Curso curso1 = new Curso();
        curso1.setNome("Desenvolvimento de Software com Java");
        curso1.setCodigo("CS101");
        curso1.setDescricao("Fundamentos e boas práticas de desenvolvimento back-end com Java e Spring Boot");
        curso1.setCargaHorariaHoras(80);
        cursoRepository.save(curso1);

        Curso curso2 = new Curso();
        curso2.setNome("Banco de Dados Relacional");
        curso2.setCodigo("DB201");
        curso2.setDescricao("Modelagem, SQL avançado e otimização de queries");
        curso2.setCargaHorariaHoras(60);
        cursoRepository.save(curso2);

        Curso curso3 = new Curso();
        curso3.setNome("Marketing Digital");
        curso3.setCodigo("MKT101");
        curso3.setDescricao("Estratégias de marketing em canais digitais");
        curso3.setCargaHorariaHoras(40);
        cursoRepository.save(curso3);

        // Criação de matrículas de exemplo
        Matricula m1 = new Matricula();
        m1.setAluno(aluno1);
        m1.setCurso(curso1);
        m1.setDataMatricula(LocalDate.now().minusDays(30));
        m1.setStatus(StatusMatricula.ATIVA);
        matriculaRepository.save(m1);

        Matricula m2 = new Matricula();
        m2.setAluno(aluno1);
        m2.setCurso(curso2);
        m2.setDataMatricula(LocalDate.now().minusDays(15));
        m2.setStatus(StatusMatricula.ATIVA);
        matriculaRepository.save(m2);

        Matricula m3 = new Matricula();
        m3.setAluno(aluno2);
        m3.setCurso(curso1);
        m3.setDataMatricula(LocalDate.now().minusDays(10));
        m3.setStatus(StatusMatricula.TRANCADA);
        matriculaRepository.save(m3);

        Matricula m4 = new Matricula();
        m4.setAluno(aluno3);
        m4.setCurso(curso3);
        m4.setDataMatricula(LocalDate.now().minusDays(5));
        m4.setStatus(StatusMatricula.ATIVA);
        matriculaRepository.save(m4);

        log.info("=== Dados carregados: {} alunos | {} cursos | {} matrículas ===",
                alunoRepository.count(),
                cursoRepository.count(),
                matriculaRepository.count());
    }
}
