package com.rotina.app.shared.Enum;

import org.springframework.http.HttpStatus;

public enum EnumErrorCode {
    BAD_REQUEST(HttpStatus.BAD_REQUEST, "Solicitação mal formatada", "Requisição Mal Formatada"),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "Voce não tem acesso a este recurso", "Sem autorização"),
    FORBIDDEN(HttpStatus.FORBIDDEN, "Acesso não permitido", "Acesso negado "),
    NOT_FOUND(HttpStatus.NOT_FOUND, "Recurso não encontrado", "Não Encontrado"),
    CONFLICT(HttpStatus.CONFLICT, "Conflito encontrado", "Conflito"),
    TOO_MANY_REQUESTS(HttpStatus.TOO_MANY_REQUESTS, "Muitas solitações foram feitas em pouco tempo, tente novamente mais tarde", "Muitas requisições ao mesmo tempo"),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Aconteceu um erro inesperado", "Erro Interno no servidor");

    private String message;
    private HttpStatus status;
    private String title;

    EnumErrorCode(HttpStatus status, String message, String title) {

        this.status = status;
        this.message = message;
        this.title = title;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getTitle() {
        return title;
    }
}
