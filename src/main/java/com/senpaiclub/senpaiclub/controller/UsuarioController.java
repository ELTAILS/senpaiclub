package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.UsuarioRequest;
import com.senpaiclub.senpaiclub.model.Usuario;
import com.senpaiclub.senpaiclub.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioRequest>> listarUsuarios() {
        List<UsuarioRequest> resposta = usuarioService.listarUsuarios()
                .stream()
                .map(usuario -> new UsuarioRequest(
                        usuario.getId(),
                        usuario.getNome(),
                        usuario.getEmail()
                ))
                .toList();

        return ResponseEntity.ok(resposta);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioRequest> buscarUsuario(@PathVariable Long id) {
        Usuario usuario = usuarioService.buscarPorId(id);

        UsuarioRequest resposta = new UsuarioRequest(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail()
        );

        return ResponseEntity.ok(resposta);
    }

    @PostMapping()
    public ResponseEntity<Usuario> criarNovoUsuario(@Valid @RequestBody UsuarioRequest user)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.criarUsuario(user.nome(), user.email()));
    }

}
