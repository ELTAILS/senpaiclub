package com.senpaiclub.senpaiclub.dto.request;

import jakarta.validation.constraints.NotBlank;

public record TemaRequest(
        @NotBlank(message = "O tema está vazio!")
        String nome
) {}
