package com.senpaiclub.senpaiclub.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest(
        Long id,

        @NotBlank(message = "O nome é obrigatório!")
        String nome,

        @NotBlank(message = "O email é obrigatório!")
        @Email(message = "Email inválido!")
        String email,

        @NotBlank(message = "A senha é obrigatório!")
        @Min(value = 8, message = "Deve ter no minimo 8 caracteres!")
        String password
) {
}
