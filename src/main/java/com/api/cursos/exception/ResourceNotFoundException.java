package com.api.cursos.exception;

/**
 * Exceção lançada quando um recurso solicitado não é encontrado no banco.
 * Mapeada para HTTP 404 no GlobalExceptionHandler.
 *
 * <p>Por que não usar NoSuchElementException do JDK?
 * Uma exceção própria comunica intenção de domínio de forma mais clara
 * e permite mapeamentos HTTP específicos sem ambiguidade.
 */
public class ResourceNotFoundException extends RuntimeException {

    // Recebe a mensagem descritiva de qual recurso não foi encontrado
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
