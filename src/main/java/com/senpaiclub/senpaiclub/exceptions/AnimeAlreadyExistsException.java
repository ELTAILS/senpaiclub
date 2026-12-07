package com.senpaiclub.senpaiclub.exceptions;

public class AnimeAlreadyExistsException extends RuntimeException {

    public AnimeAlreadyExistsException()
    {
        super("Já existe um anime com esse ID");
    }

    public AnimeAlreadyExistsException(String message) {
        super(message);
    }
}
