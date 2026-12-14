package com.senpaiclub.senpaiclub.exceptions.usuario;

public class UsuarioNotFoundException extends RuntimeException {
    public UsuarioNotFoundException() { super("Usuario não encontrado"); }
    public UsuarioNotFoundException(String message) {
        super(message);
    }
}
