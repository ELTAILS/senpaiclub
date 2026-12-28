package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.response.UsuarioResponse;
import com.senpaiclub.senpaiclub.exceptions.usuario.EmailJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.usuario.UsuarioNotFoundException;
import com.senpaiclub.senpaiclub.entity.Usuario;
import com.senpaiclub.senpaiclub.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario buscarEntidade(Long id){
        return usuarioRepository.findById(id).orElseThrow(UsuarioNotFoundException::new);
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll().stream().map(UsuarioResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscarPorId(Long id) {
        return UsuarioResponse.from(buscarEntidade(id));
    }

    @Transactional()
    public UsuarioResponse criarUsuario(String nome, String email) {
        String emailNormalizado = email.trim().toLowerCase(Locale.ROOT);
        if(usuarioRepository.existsByEmail(emailNormalizado)) throw new EmailJaCadastradoException();
        return UsuarioResponse.from(usuarioRepository.save(new Usuario(nome, email)));
    }

}
