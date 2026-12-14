package com.senpaiclub.senpaiclub.exceptions.manga;

public class MangaAlreadyExistsException extends RuntimeException {
    public MangaAlreadyExistsException() {super("Essa obra já existe!");}
    public MangaAlreadyExistsException(String message) {
        super(message);
    }
}
