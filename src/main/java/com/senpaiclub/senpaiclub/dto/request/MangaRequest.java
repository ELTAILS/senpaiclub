package com.senpaiclub.senpaiclub.dto.request;

import jakarta.validation.constraints.NotBlank;

public record MangaRequest(
    @NotBlank(message = "O nome da obra está vazio!")
    String titulo
) {}
