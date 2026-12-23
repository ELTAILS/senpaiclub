package com.senpaiclub.senpaiclub.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AnimeRequest(
    @NotBlank(message = "O título não pode estar vazio!")
    @Size(min = 3, message = "O título deve ter pelo menos 3 caracteres")
    String titulo
) {}
