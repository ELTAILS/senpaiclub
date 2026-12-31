package com.senpaiclub.senpaiclub.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UsuarioUpdateRequest(
        @NotBlank(message = "O nome é obrigatório!")
        String nome,

        @NotBlank(message = "O email é obrigatório!")
        @Email(message = "Email inválido!")
        String email,

        @Pattern(regexp = "(?s).*\\S.*",
                message = "Senha invalida")
        @Size(min = 8, max = 72)
        String password
) {}
