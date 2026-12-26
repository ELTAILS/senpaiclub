package com.senpaiclub.senpaiclub.dto.request;

import com.senpaiclub.senpaiclub.entity.TiposEnum.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record MangaRequest(
        @NotBlank(message = "O título não pode estar vazio!")
        @Size(min = 3, message = "O título deve ter pelo menos 3 caracteres")
        String titulo,

        String sinopse,

        @Positive(message = "O ano de lançamento deve ser positivo")
        Integer anoLancamento,

        Status status,

        @PositiveOrZero(message = "A quantidade de capítulos não pode ser negativa")
        Integer capitulos,

        @Positive(message = "O ID do AniList deve ser positivo")
        Long anilistId,

        String imagemUrl,

        @PositiveOrZero(message = "A quantidade de volumes não pode ser negativa")
        Integer volumes
) {}
