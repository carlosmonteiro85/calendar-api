package com.model.base.api.dto.problema;

import java.time.LocalDate;
import java.util.List;

import com.model.base.domain.enuns.ProblemType;
import org.springframework.http.HttpStatus;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProblemaDTO {

    private Integer status;
    private String tipo;
    private String titulo;
    private String detalhe;
    private String menssagemUsuario;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate data;

    private List<Objecto> objects;

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Objecto {
        private String nome;
        private String menssagemUsuario;
    }

    public static ProblemaDTO criarProblemaBuilder(
            HttpStatus status,
            ProblemType tipoProblema,
            String detalhe,
            String url,
            String menssagemUsuario) {
        return ProblemaDTO.builder()
                .status(status.value())
                .tipo(url)
                .titulo(tipoProblema.getTitle())
                .detalhe(detalhe)
                .menssagemUsuario(menssagemUsuario)
                .data(LocalDate.now())
                .build();
    }
}