package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.entity.Tema;

public record TemaResponse(Long id, String nome) {
    public static TemaResponse from(Tema tema){
        return new TemaResponse(
                tema.getId(),
                tema.getNome()
        );
    }
}
