package com.model.base.domain.enuns;

import lombok.Getter;

@Getter
public enum ProblemType {

    DADOS_INVALIDOS("/dados-invalidos", "Dados inválidos" , "erro.dados.invalidos"),
    ACESSO_NEGADO("/acesso-negado", "Acesso negado", "erro.acesso.negado"),
    ERRO_DE_SISTEMA("/erro-de-sistema", "Erro de sistema", "erro.sistema"),
    PARAMETRO_INVALIDO("/parametro-invalido", "Parâmetro inválido",  "erro.parametro.invalido"),
    RECURSO_NAO_ENCONTRADO("/recurso-nao-encontrado", "Recurso não encontrado",  "erro.recurso.nao.encontrado"),
    ENTIDADE_EM_USO("/entidade-em-uso", "Entidade em uso",  "erro.entidade.uso"),
    ERRO_INTEGRACAO("/integracao-error", "Erro na integração",   "erro.integracao"),
    ERRO_NEGOCIO("/erro-negocio", "Violação de regra de negócio", "erro.negocio");

    private String title;
    private String path;
    private String description;

    ProblemType(String path, String title) {
        this.path = path;
        this.title = title;
    }
    ProblemType(String path, String title, String description) {
        this.path = path;
        this.title = title;
        this.description = description;
    }
}
