package com.senpaiclub.senpaiclub.exceptions.global;

public class StatusInvalidoException extends RuntimeException {
    public StatusInvalidoException(String valorInvalido) {
        super("Valor de status " + valorInvalido + " inválido!");
    }
}
