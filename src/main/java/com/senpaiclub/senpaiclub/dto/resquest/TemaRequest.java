package com.senpaiclub.senpaiclub.dto.resquest;

import jakarta.validation.constraints.NotBlank;

public record TemaRequest(
        @NotBlank(message = "O tema está vazio!")
        String nome
) {}
