package com.api.cursos.enums;

/**
 * Representa os possíveis estados de uma matrícula no ciclo de vida acadêmico.
 * Usar enum garante que apenas valores válidos sejam persistidos no banco.
 */
public enum StatusMatricula {

    ATIVA,      // Matrícula em vigor — aluno cursando normalmente
    TRANCADA,   // Matrícula suspensa temporariamente pelo aluno
    CONCLUIDA   // Curso finalizado com sucesso pelo aluno
}
