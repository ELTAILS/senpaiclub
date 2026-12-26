package com.senpaiclub.senpaiclub.exceptions.global;

public class HttpMessageNotReadableException extends RuntimeException {
    public HttpMessageNotReadableException() {
        super("Corpo da requisição inválido ou ilegível");
    }
}
