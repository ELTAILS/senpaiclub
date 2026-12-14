package com.senpaiclub.senpaiclub.exceptions.tema;

public class TemaNotFoundException extends RuntimeException {
    public TemaNotFoundException() {
      super("Tema não encontrado!");
    }
    public TemaNotFoundException(String message) {
        super(message);
    }
}
