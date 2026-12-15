package com.senpaiclub.senpaiclub.dto.request;

import jakarta.validation.constraints.NotBlank;

public record AnimeRequest(
    @NotBlank(message = "O título não pode estar vazio!")
    String titulo
) {}
