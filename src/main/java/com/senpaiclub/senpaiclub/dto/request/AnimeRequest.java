package com.senpaiclub.senpaiclub.dto.request;

import com.senpaiclub.senpaiclub.model.TiposEnum.Status;
import jakarta.validation.constraints.*;

public record AnimeRequest(
        @NotBlank(message = "O título não pode estar vazio!")
        @Size(min = 3, message = "O título deve ter pelo menos 3 caracteres")
        String titulo,

        String sinopse,

        @Min(value = 1900, message = "O ano de lançamento deve ser igual ou superior a 1900")
        Integer anoLancamento,

        Status status,

        @PositiveOrZero(message = "A quantidade de episódios não pode ser negativa")
        Integer episodios,

        @Positive(message = "O ID do AniList deve ser positivo")
        Long anilistId,

        String imagemUrl
) {}
