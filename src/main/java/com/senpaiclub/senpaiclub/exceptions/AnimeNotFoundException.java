package com.senpaiclub.senpaiclub.exceptions;

public class AnimeNotFoundException extends RuntimeException{
    public AnimeNotFoundException()
    {
        super("Anime não encotrado");
    }

    public AnimeNotFoundException(String message)
    {
        super(message);
    }
}
