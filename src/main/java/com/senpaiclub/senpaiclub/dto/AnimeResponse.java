package com.senpaiclub.senpaiclub.dto;

import com.senpaiclub.senpaiclub.model.Anime;

public record AnimeResponse(Long id, String titulo) {

    public static AnimeResponse from(Anime anime) {
        return new AnimeResponse(
                anime.getId(),
                anime.getTitulo()
        );
    }
}
