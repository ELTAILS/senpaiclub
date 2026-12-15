package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.model.Anime;

import java.util.Comparator;
import java.util.List;

public record AnimeResponse(Long id, String titulo, List<TemaResponse> temas) {
    public static AnimeResponse from(Anime anime) {
        List<TemaResponse> temas = anime.getTemas().stream()
                .map(TemaResponse::from)
                .sorted(Comparator.comparing(TemaResponse::nome, String.CASE_INSENSITIVE_ORDER))
                .toList();
        return new AnimeResponse(anime.getId(), anime.getTitulo(), temas);
    }
}
