package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.entity.Anime;
import com.senpaiclub.senpaiclub.entity.TiposEnum.Status;

import java.util.Comparator;
import java.util.List;

public record AnimeResponse(Long id, String titulo, String sinopse, Integer anoLancamento, Status status,
                            Integer episodios, Long anilistId, String imagemUrl, List<TemaResponse> temas) {
    public static AnimeResponse from(Anime anime) {
        List<TemaResponse> temas = anime.getTemas().stream()
                .map(TemaResponse::from)
                .sorted(Comparator.comparing(TemaResponse::nome, String.CASE_INSENSITIVE_ORDER))
                .toList();
        return new AnimeResponse(anime.getId(), anime.getTitulo(), anime.getSinopse(), anime.getAnoLancamento(),
                anime.getStatus(), anime.getEpisodios(), anime.getAnilistId(), anime.getImagemUrl(),temas);
    }
}
