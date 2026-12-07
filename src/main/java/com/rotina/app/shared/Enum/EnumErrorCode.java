package com.rotina.app.shared.Enum;

import org.springframework.http.HttpStatus;

public enum EnumErrorCode {
    BAD_REQUEST(400,HttpStatus.BAD_REQUEST, "Solicitação mal formatada", "Requisição Mal Formatada"),
    UNAUTHORIZED(401, HttpStatus.UNAUTHORIZED, "Voce não tem acesso a este recurso", "Sem autorização"),
    FORBIDDEN(403, HttpStatus.FORBIDDEN, "Acesso não permitido", "Acesso negado "),
    NOT_FOUND(404, HttpStatus.NOT_FOUND, "Recurso não encontrado", "Não Encontrado"),
    CONFLICT(409, HttpStatus.CONFLICT, "Conflito encontrado", "Conflito"),
    TOO_MANY_REQUESTS(429, HttpStatus.TOO_MANY_REQUESTS, "Muitas solitações foram feitas em pouco tempo, tente novamente mais tarde", "Muitas requisições ao mesmo tempo"),
    INTERNAL_SERVER_ERROR(500, HttpStatus.INTERNAL_SERVER_ERROR, "Aconteceu um erro inesperado", "Erro Interno no servidor");

    private int code;
    private String message;
    private HttpStatus status;
    private String title;

    EnumErrorCode(int code, HttpStatus status, String message, String title) {
        this.code = code;
        this.status = status;
        this.message = message;
        this.title = title;
    }

    public int getCode() {
        return code;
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
