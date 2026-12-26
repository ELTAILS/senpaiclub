package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.exceptions.usuario.EmailJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.usuario.UsuarioNotFoundException;
import com.senpaiclub.senpaiclub.entity.Usuario;
import com.senpaiclub.senpaiclub.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarUsuarios()
    {
        return usuarioRepository.findAll();
    }

    public Usuario criarUsuario(String nome, String email)
    {
        //Caso o usuario cadastrar um email já existente vai entrar nesse if e usar o Throw personalizado dando
        // status 409 de conflito, caso tirasse a checagem do servie e deixasse unique no banco ia da erro generico http 500
        if(usuarioRepository.existsByEmail(email)) throw new EmailJaCadastradoException();

        return usuarioRepository.save(new Usuario(nome, email));
    }

    public Usuario buscarPorId(Long id)
    {
        return usuarioRepository.findById(id).orElseThrow(UsuarioNotFoundException::new);
    }

}
