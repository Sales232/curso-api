package com.api.cursos.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidade que representa um curso disponível para matrícula.
 * Curso não herda de PessoaBase (não é uma pessoa), por isso implementa
 * seus próprios campos de identificação.
 */
@Entity
@Table(name = "cursos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")  // dois cursos são iguais se tiverem o mesmo ID
@ToString(exclude = "matriculas") // exclui lista para não disparar lazy load no toString
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    // Código curto e único do curso — ex: "CS101", "MKT202"
    @Column(nullable = false, unique = true)
    private String codigo;

    @Column(length = 1000) // descrição pode ser um pouco mais longa
    private String descricao;

    // Carga horária em horas inteiras — ex: 40, 80, 120
    @Column(name = "carga_horaria_horas", nullable = false)
    private Integer cargaHorariaHoras;

    /**
     * Um curso pode ter vários alunos matriculados.
     * Mesma estratégia de Aluno: LAZY + @JsonIgnore para evitar problemas de serialização.
     */
    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<Matricula> matriculas = new ArrayList<>();
}
