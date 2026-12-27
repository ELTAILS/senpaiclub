package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.entity.Manga;
import com.senpaiclub.senpaiclub.entity.TiposEnum.Status;

import java.util.Comparator;
import java.util.List;

public record MangaResponse(Long id, String titulo, String sinopse, Integer anoLancamento, Status status,
                            Integer capitulos, Long anilistId, String imagemUrl, Integer volumes, List<TemaResponse> temas) {
    public static MangaResponse from(Manga manga) {
        List<TemaResponse> temas = manga.getTemas().stream()
                .map(TemaResponse::from)
                .sorted(Comparator.comparing(TemaResponse::nome, String.CASE_INSENSITIVE_ORDER))
                .toList();
        return new MangaResponse(manga.getId(), manga.getTitulo(), manga.getSinopse(), manga.getAnoLancamento(),
                manga.getStatus(), manga.getCapitulos(), manga.getAnilistId(),  manga.getImagemUrl(), manga.getVolumes(),
                temas);
    }
}

