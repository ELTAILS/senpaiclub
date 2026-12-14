package com.senpaiclub.senpaiclub.dto.resquest;

import jakarta.validation.constraints.NotBlank;

public record MangaRequest(
    @NotBlank(message = "O nome da obra está vazio!")
    String titulo
) {}
