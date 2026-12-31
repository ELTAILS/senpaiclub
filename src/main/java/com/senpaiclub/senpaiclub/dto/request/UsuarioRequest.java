package com.senpaiclub.senpaiclub.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(
        @NotBlank(message = "O nome é obrigatório!")
        String nome,

        @NotBlank(message = "O email é obrigatório!")
        @Email(message = "Email inválido!")
        String email,

        @NotBlank(message = "A senha é obrigatória!")
        @Size(min = 8, message = "Deve ter no mínimo 8 caracteres!")
        @Size(max = 72, message = "Deve ser no maximo 72 caracteres!")
        @Pattern(regexp = "(?s).*\\S.*",
                message = "Senha invalida")
        String password
) {
}
