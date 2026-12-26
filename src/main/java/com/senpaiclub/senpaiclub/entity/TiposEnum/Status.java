package com.senpaiclub.senpaiclub.entity.TiposEnum;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.senpaiclub.senpaiclub.exceptions.global.StatusInvalidoException;

import java.util.Arrays;

public enum Status {
    ANUNCIADO, EM_ANDAMENTO, FINALIZADO, CANCELADO, HIATO;

    @JsonCreator
    public static Status fromString(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new StatusInvalidoException(valor);
        }

        return Arrays.stream(Status.values())
                .filter(status -> status.name().equalsIgnoreCase(valor.trim()))
                .findFirst()
                .orElseThrow(() -> new StatusInvalidoException(valor));
    }
}
