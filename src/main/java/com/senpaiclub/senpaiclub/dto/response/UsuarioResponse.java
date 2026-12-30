package com.senpaiclub.senpaiclub.dto.response;

import com.senpaiclub.senpaiclub.entity.TiposEnum.TipoUsuario;
import com.senpaiclub.senpaiclub.entity.Usuario;

public record UsuarioResponse(Long id, String nome, String email, TipoUsuario tipoUsuario) {
    public static UsuarioResponse from(Usuario usuario){
        return new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getEmail(), usuario.getTipoUsuario());
    }
}
