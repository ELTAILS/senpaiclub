package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.model.Manga;

import java.util.Comparator;
import java.util.Set;
import java.util.stream.Collectors;

public record MangaResponse(Long id, String titulo, Set<TemaResponse> temas) {
    public static MangaResponse from(Manga Manga) {
        return new MangaResponse(
                Manga.getId(),
                Manga.getTitulo(),
                Manga.getTemas()
                        .stream()
                        .map(TemaResponse::from)
                        .sorted(Comparator.comparing(TemaResponse::nome))
                        .collect(Collectors.toSet())
        );
    }
}

