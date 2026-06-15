package com.api.cursos.model;

import com.api.cursos.enums.StatusMatricula;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Entidade de junção explícita entre Aluno e Curso.
 *
 * <p>Por que não usar @ManyToMany puro?
 * Porque esta entidade carrega atributos próprios da relação (dataMatricula, status).
 * @ManyToMany puro não permite isso — só modela a tabela pivot sem atributos extras.
 */
@Entity
@Table(
    name = "matriculas",
    uniqueConstraints = @UniqueConstraint(
        name = "uk_aluno_curso",
        columnNames = {"aluno_id", "curso_id"} // um aluno não pode se matricular duas vezes no mesmo curso
    )
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@ToString(exclude = {"aluno", "curso"}) // evita referência circular no toString
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * @ManyToOne é o "lado dono" da relação — é aqui que a FK fica no banco.
     * LAZY: só carrega o Aluno do banco quando o campo for acessado.
     * @JoinColumn: define o nome da coluna de FK na tabela matriculas.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id", nullable = false)
    private Aluno aluno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;

    // Data em que o aluno se matriculou — preenchida automaticamente no Service
    @Column(name = "data_matricula", nullable = false)
    private LocalDate dataMatricula;

    /**
     * @Enumerated(STRING) → persiste o nome do enum como texto ("ATIVA", "TRANCADA", "CONCLUIDA").
     * Preferível a ORDINAL porque mudanças na ordem do enum não corrompem dados históricos.
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusMatricula status;
}
