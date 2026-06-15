package com.api.cursos.exception;

/**
 * Exceção lançada quando uma regra de negócio é violada.
 * Exemplos: matrícula duplicada, e-mail já cadastrado.
 * Mapeada para HTTP 422 (Unprocessable Entity) no GlobalExceptionHandler.
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}
