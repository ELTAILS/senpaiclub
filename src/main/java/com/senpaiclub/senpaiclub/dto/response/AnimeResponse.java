package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.model.Anime;

import java.util.Comparator;
import java.util.Set;
import java.util.stream.Collectors;


public record AnimeResponse(Long id, String titulo, Set<TemaResponse> temas) {
    public static AnimeResponse from(Anime anime) {
        return new AnimeResponse(
                anime.getId(),
                anime.getTitulo(),
                anime.getTemas()
                        .stream()
                        .map(TemaResponse::from)
                        .sorted(Comparator.comparing(TemaResponse::nome))
                        .collect(Collectors.toSet())
        );
    }
}
