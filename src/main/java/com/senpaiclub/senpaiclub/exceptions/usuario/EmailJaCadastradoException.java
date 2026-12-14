package com.senpaiclub.senpaiclub.exceptions.usuario;

public class EmailJaCadastradoException extends RuntimeException {
    public EmailJaCadastradoException(){ super("E-mail já cadastrado"); }
    public EmailJaCadastradoException(String message) {
        super(message);
    }
}
