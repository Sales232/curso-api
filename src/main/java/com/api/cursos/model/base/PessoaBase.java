package com.api.cursos.model.base;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Classe abstrata que representa uma pessoa no domínio da aplicação.
 *
 * <p>Por que abstrata? Nunca queremos instanciar uma "PessoaBase" diretamente —
 * ela existe apenas como contrato e repositório de atributos comuns.
 *
 * <p>@MappedSuperclass instrui o JPA a mapear os campos desta classe
 * diretamente nas tabelas das subclasses, sem criar uma tabela própria para PessoaBase.
 */
@MappedSuperclass
@Getter
@Setter
public abstract class PessoaBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto-incremento no banco
    private Long id;

    @Column(nullable = false) // NOT NULL no DDL gerado
    private String nome;

    @Column(nullable = false, unique = true) // UNIQUE + NOT NULL no DDL
    private String email;

    /**
     * Método abstrato — cada subclasse define sua própria apresentação textual.
     * Este é o ponto de polimorfismo: o chamador invoca getDescricao() sem saber
     * o tipo concreto em tempo de compilação.
     */
    public abstract String getDescricao();
}
