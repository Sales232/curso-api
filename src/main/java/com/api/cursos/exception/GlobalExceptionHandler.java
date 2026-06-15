package com.api.cursos.exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Intercepta exceções lançadas em qualquer Controller da aplicação.
 *
 * <p>@RestControllerAdvice = @ControllerAdvice + @ResponseBody:
 * captura exceções globalmente e serializa a resposta como JSON,
 * sem que cada Controller precise de try/catch próprio.
 *
 * <p>Benefícios:
 * - Resposta de erro padronizada para toda a API
 * - Nenhum stack trace exposto ao cliente (segurança)
 * - Código nos Controllers permanece limpo
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // DTO interno de resposta de erro — estrutura consistente para o cliente
    private Map<String, Object> buildError(HttpStatus status, String message) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());  // quando ocorreu
        body.put("status", status.value());           // código HTTP numérico
        body.put("erro", message);                    // mensagem legível
        return body;
    }

    /**
     * Captura: recurso não encontrado (ex: aluno ID 99 não existe).
     * HTTP 404 Not Found.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleNotFound(ResourceNotFoundException ex) {
        return buildError(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    /**
     * Captura: regra de negócio violada (ex: matrícula duplicada).
     * HTTP 422 Unprocessable Entity — distinto de 400 (formato inválido).
     */
    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public Map<String, Object> handleBusiness(BusinessException ex) {
        return buildError(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage());
    }

    /**
     * Captura: falhas de validação do Bean Validation (@NotBlank, @Email, etc.).
     * Monta um mapa campo → mensagem de erro para facilitar o front-end.
     * HTTP 400 Bad Request.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, Object> body = buildError(HttpStatus.BAD_REQUEST, "Erro de validação nos campos");

        // Extrai cada campo com erro e sua respectiva mensagem
        Map<String, String> campos = new HashMap<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            campos.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        body.put("campos", campos);
        return body;
    }

    /**
     * Captura: qualquer exceção não prevista pelos handlers acima.
     * Evita que stack traces cheguem ao cliente.
     * HTTP 500 Internal Server Error.
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleGeneric(Exception ex) {
        // Apenas a mensagem — nunca o stack trace completo em produção
        return buildError(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno: " + ex.getMessage());
    }
}
