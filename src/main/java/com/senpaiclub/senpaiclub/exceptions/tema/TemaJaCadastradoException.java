package com.senpaiclub.senpaiclub.exceptions.tema;

public class TemaJaCadastradoException extends RuntimeException {
    public TemaJaCadastradoException(){ super("Esse tema já foi cadastrado!");}
    public TemaJaCadastradoException(String message) {
        super(message);
    }
}
