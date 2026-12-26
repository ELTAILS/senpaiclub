package com.senpaiclub.senpaiclub.exceptions.anime;

public class AnimeJaCadastradoException extends RuntimeException {
    public AnimeJaCadastradoException(){
        super("Já existe um anime com esse ID da AniList");
    }

}
