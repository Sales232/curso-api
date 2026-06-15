package com.api.cursos.contract;

import java.util.List;

/**
 * Contrato genérico que define as operações básicas de CRUD.
 *
 * <p>Por que interface aqui?
 * Garante que todo Service que a implemente exponha exatamente
 * as mesmas assinaturas, facilitando testes, mocks e substituição de implementações.
 *
 * @param <T>  tipo do DTO de entrada/saída (ex: AlunoDTO)
 * @param <ID> tipo do identificador da entidade (ex: Long)
 */
public interface CrudOperations<T, ID> {

    /** Cria e persiste um novo recurso. Retorna o DTO com ID gerado. */
    T criar(T dto);

    /** Busca um recurso pelo ID. Lança exceção se não encontrado. */
    T buscarPorId(ID id);

    /** Retorna todos os recursos cadastrados. */
    List<T> listarTodos();

    /** Atualiza os dados de um recurso existente. */
    T atualizar(ID id, T dto);

    /** Remove o recurso. Não retorna corpo (HTTP 204). */
    void deletar(ID id);
}
