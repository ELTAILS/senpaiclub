package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.UsuarioRequest;
import com.senpaiclub.senpaiclub.model.Usuario;
import com.senpaiclub.senpaiclub.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/{id}")
    public Usuario mostrarUsuario(@PathVariable Long id)
    {
        return usuarioService.buscarPorId(id);
    }

    @PostMapping()
    public Usuario criarNovoUsuario(@Valid @RequestBody UsuarioRequest user)
    {
        return usuarioService.criarUsuario(user.nome(), user.email());
    }

}
