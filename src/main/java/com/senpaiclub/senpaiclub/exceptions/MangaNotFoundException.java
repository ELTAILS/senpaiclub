package com.senpaiclub.senpaiclub.exceptions;

public class MangaNotFoundException extends RuntimeException
{
    public MangaNotFoundException()
    {
         super("Manga Não encontrado");
    }

    public MangaNotFoundException(String message) {
        super(message);
    }
}
