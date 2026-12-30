package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.request.UsuarioRequest;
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

    private Usuario buscarEntidade(Long id){
        return usuarioRepository.findById(id).orElseThrow(UsuarioNotFoundException::new);
    }

    private void aplicaDados(Usuario usuario, UsuarioRequest request){
        usuario.setNome(request.nome());
        usuario.setEmail(request.email());
        usuario.setPassword(request.password());
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll().stream().map(UsuarioResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public UsuarioResponse buscarPorId(Long id) {
        return UsuarioResponse.from(buscarEntidade(id));
    }

    @Transactional
    public UsuarioResponse criarUsuario(UsuarioRequest request) {
        String emailNormalizado = request.email().trim().toLowerCase(Locale.ROOT);
        if(usuarioRepository.existsByEmail(emailNormalizado)) throw new EmailJaCadastradoException();
        Usuario usuario = new Usuario();
        aplicaDados(usuario, request);
        return UsuarioResponse.from(usuario);
    }

    @Transactional
    public UsuarioResponse atualizarUsuario(Long id, UsuarioRequest request){
        Usuario usuario = buscarEntidade(id);
        aplicaDados(usuario, request);
        return UsuarioResponse.from(usuario);
    }

    @Transactional
    public void DeletarUsuario(Long id){
        Usuario usuario = buscarEntidade(id);
        usuarioRepository.delete(usuario);
    }

}
