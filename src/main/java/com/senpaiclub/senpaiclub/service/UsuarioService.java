package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.request.UsuarioRequest;
import com.senpaiclub.senpaiclub.dto.request.UsuarioUpdateRequest;
import com.senpaiclub.senpaiclub.dto.response.UsuarioResponse;
import com.senpaiclub.senpaiclub.entity.TiposEnum.TipoUsuario;
import com.senpaiclub.senpaiclub.exceptions.usuario.EmailJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.usuario.UsuarioNotFoundException;
import com.senpaiclub.senpaiclub.entity.Usuario;
import com.senpaiclub.senpaiclub.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    private Usuario buscarEntidade(Long id){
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

    @Transactional
    public UsuarioResponse criarUsuario(UsuarioRequest request) {

        String emailNormalizado = request.email().trim().toLowerCase(Locale.ROOT);

        if (usuarioRepository.existsByEmail(emailNormalizado)) throw new EmailJaCadastradoException();
        Usuario usuario = new Usuario();
        usuario.setNome(request.nome());
        usuario.setEmail(emailNormalizado);
        usuario.setPassword(passwordEncoder.encode(request.password()));
        usuario.setTipoUsuario(TipoUsuario.USER);
        Usuario usuarioSalvo = usuarioRepository.save(usuario);
        return UsuarioResponse.from(usuarioSalvo);
    }

    @Transactional
    public UsuarioResponse atualizarUsuario(Long id, UsuarioUpdateRequest request) {
        Usuario usuario = buscarEntidade(id);
        String emailNormalizado = request.email().trim().toLowerCase(Locale.ROOT);

        if (usuarioRepository.existsByEmailAndIdNot(emailNormalizado, id)) throw new EmailJaCadastradoException();
        usuario.setNome(request.nome());
        usuario.setEmail(emailNormalizado);
        if (request.password() != null && !request.password().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(request.password()));
        }

        return UsuarioResponse.from(usuario);
    }

    @Transactional
    public void DeletarUsuario(Long id){
        Usuario usuario = buscarEntidade(id);
        usuarioRepository.delete(usuario);
    }

}
