package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.model.Manga;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public record MangaResponse(Long id, String titulo, List<TemaResponse> temas) {
    public static MangaResponse from(Manga manga) {
        List<TemaResponse> temas = manga.getTemas().stream()
                .map(TemaResponse::from)
                .sorted(Comparator.comparing(TemaResponse::nome, String.CASE_INSENSITIVE_ORDER))
                .toList();
        return new MangaResponse(manga.getId(), manga.getTitulo(), temas);
    }
}

