package com.senpaiclub.senpaiclub.exceptions.manga;

public class MangaJaCadastradoException extends RuntimeException {
    public MangaJaCadastradoException() {
        super("Já existe um manga com esse ID da AniList");
    }
}
