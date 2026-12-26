package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.entity.Manga;

import java.util.Comparator;
import java.util.List;

public record MangaResponse(Long id, String titulo, List<TemaResponse> temas) {
    public static MangaResponse from(Manga manga) {
        List<TemaResponse> temas = manga.getTemas().stream()
                .map(TemaResponse::from)
                .sorted(Comparator.comparing(TemaResponse::nome, String.CASE_INSENSITIVE_ORDER))
                .toList();
        return new MangaResponse(manga.getId(), manga.getTitulo(), temas);
    }
}

