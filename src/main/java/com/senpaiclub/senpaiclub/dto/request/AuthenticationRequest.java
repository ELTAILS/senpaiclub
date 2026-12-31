package com.senpaiclub.senpaiclub.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AuthenticationRequest(
        @NotBlank(message = "Nenhum email informado!")
        @Email(message = "Tem que ser um email!")
        String email,

        @NotBlank(message = "A senha está vazia!")
        String password
)
{}
