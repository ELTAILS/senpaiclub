package com.senpaiclub.senpaiclub.dto.resquest;

import jakarta.validation.constraints.NotBlank;

public record AnimeRequest(
    @NotBlank(message = "O título não pode estar vazio!")
    String titulo
) {}
