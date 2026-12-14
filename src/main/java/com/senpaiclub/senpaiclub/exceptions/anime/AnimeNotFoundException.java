package com.senpaiclub.senpaiclub.exceptions.anime;

public class AnimeNotFoundException extends RuntimeException{
    public AnimeNotFoundException()
    {
        super("Anime não encontrado");
    }

    public AnimeNotFoundException(String message)
    {
        super(message);
    }
}
