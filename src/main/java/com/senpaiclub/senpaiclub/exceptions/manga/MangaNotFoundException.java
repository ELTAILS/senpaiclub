package com.senpaiclub.senpaiclub.exceptions.manga;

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
