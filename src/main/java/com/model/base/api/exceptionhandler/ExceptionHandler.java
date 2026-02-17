package com.model.base.api.exceptionhandler;

import java.time.LocalDate;
import java.util.Objects;

import com.model.base.api.dto.problema.ProblemaDTO;
import com.model.base.domain.enuns.ProblemType;
import com.model.base.domain.exception.NegocioException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import org.springframework.http.HttpStatusCode;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class ExceptionHandler extends ResponseEntityExceptionHandler {

    public static final String MSG_ERRO_GENETICA = "Ocorreu um erro interno inesperado no sistema. Tente novamente e se"
            + " o problema persistir, entre em contato com o administrador do sistema";

    @Value("${problemType.url}")
    private String url;

    @org.springframework.web.bind.annotation.ExceptionHandler(NegocioException.class)
    public ResponseEntity<Object> handleNegocioException(NegocioException ex, WebRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        String detalhe = ex.getMessage();

        ProblemaDTO problem = ProblemaDTO.criarProblemaBuilder(status, ProblemType.ERRO_NEGOCIO, detalhe, url,
                detalhe);
        return handleExceptionInternal(ex, problem, new HttpHeaders(), status, request);
    }

    @Override
    @SuppressWarnings("java:S2638")
    protected ResponseEntity<Object> handleExceptionInternal(
            @NonNull Exception ex,
            Object body,
            @NonNull HttpHeaders headers,
            @NonNull HttpStatusCode status,
            @NonNull WebRequest request) {

        if (Objects.isNull(body)) {
            body = ProblemaDTO.builder()
                    .status(status.value())
                    .titulo(status.toString())
                    .menssagemUsuario(MSG_ERRO_GENETICA)
                    .data(LocalDate.now())
                    .build();
        } else if (body instanceof String string) {
            body = ProblemaDTO.builder()
                    .data(LocalDate.now())
                    .titulo(string)
                    .status(status.value())
                    .menssagemUsuario(MSG_ERRO_GENETICA)
                    .build();
        }

        return super.handleExceptionInternal(ex, body, headers, status, request);
    }
}
