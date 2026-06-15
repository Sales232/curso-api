package com.api.cursos.model;

import com.api.cursos.model.base.PessoaBase;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidade que representa um aluno cadastrado no sistema.
 * Herda id, nome e email de {@link PessoaBase}.
 */
@Entity
@Table(name = "alunos")
@Getter
@Setter
@NoArgsConstructor                        // JPA exige construtor sem argumentos
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)      // inclui campos da superclasse no equals/hashCode
@ToString(callSuper = true)
public class Aluno extends PessoaBase {

    // Código académico único — ex: "2024001"
    @Column(name = "matricula_academica", nullable = false, unique = true)
    private String matriculaAcademica;

    /**
     * Um aluno pode ter várias matrículas (em cursos diferentes).
     *
     * mappedBy = "aluno" → indica que o campo "aluno" dentro de Matricula
     *   é o "dono" da relação (é lá que a FK fica no banco).
     *
     * cascade = ALL → operações como persist/remove em Aluno
     *   se propagam para as Matriculas associadas.
     *
     * fetch = LAZY → as matrículas só são carregadas do banco quando
     *   explicitamente acessadas (evita N+1 e joins desnecessários).
     *
     * @JsonIgnore → quebra a referência circular na serialização JSON:
     *   Aluno → Matricula → Aluno → Matricula → ...
     */
    @OneToMany(mappedBy = "aluno", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Matricula> matriculas = new ArrayList<>();

    /**
     * Implementação do contrato polimórfico de PessoaBase.
     * Cada subclasse define como se apresenta — sem if/instanceof no chamador.
     */
    @Override
    public String getDescricao() {
        return "Aluno: " + getNome() + " | Matrícula Acadêmica: " + matriculaAcademica;
    }
}
