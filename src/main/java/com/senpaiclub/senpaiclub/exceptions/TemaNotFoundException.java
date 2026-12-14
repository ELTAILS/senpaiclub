package com.senpaiclub.senpaiclub.exceptions;

public class TemaNotFoundException extends RuntimeException {
    public TemaNotFoundException() {
      super("Tema não encontrado!");
    }
    public TemaNotFoundException(String message) {
        super(message);
    }
}
