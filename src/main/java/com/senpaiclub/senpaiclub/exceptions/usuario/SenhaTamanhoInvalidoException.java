package com.senpaiclub.senpaiclub.exceptions.usuario;

public class SenhaTamanhoInvalidoException extends RuntimeException {
    public SenhaTamanhoInvalidoException() {
        super("A senha está muito longa");
    }
}
