package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.model.Manga;

public record MangaResponse(Long id, String titulo) {
    public static MangaResponse from(Manga Manga) {
        return new MangaResponse(
                Manga.getId(),
                Manga.getTitulo()
        );
    }
}

