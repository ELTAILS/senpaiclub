package com.senpaiclub.senpaiclub.dto.request;

import com.senpaiclub.senpaiclub.entity.TiposEnum.Status;
import jakarta.validation.constraints.*;

public record MangaRequest(
        @NotBlank(message = "O título não pode estar vazio!")
        @Size(max = 255, message = "O título deve ter no máximo 255 caracteres")
        String titulo,

        @Size(max = 5000, message = "A sinopse deve ter no máximo 5000 caracteres")
        String sinopse,

        @Min(value = 1900, message = "O ano de lançamento deve ser igual ou superior a 1900")
        @Max(value = 2100, message = "O ano de lançamento deve ser igual ou inferior a 2100")
        Integer anoLancamento,

        Status status,

        @PositiveOrZero(message = "A quantidade de capítulos não pode ser negativa")
        Integer capitulos,

        @Positive(message = "O ID do AniList deve ser positivo")
        Long anilistId,

        @Size(max = 2000, message = "A URL da imagem deve ter no máximo 2000 caracteres")
        @Pattern(regexp = "^https://.+", message = "A URL da imagem deve começar com https://")
        String imagemUrl,

        @PositiveOrZero(message = "A quantidade de volumes não pode ser negativa")
        Integer volumes
) {}
