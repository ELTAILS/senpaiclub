package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.request.UsuarioRequest;
import com.senpaiclub.senpaiclub.dto.request.UsuarioUpdateRequest;
import com.senpaiclub.senpaiclub.dto.response.UsuarioResponse;
import com.senpaiclub.senpaiclub.entity.Usuario;
import com.senpaiclub.senpaiclub.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> listarUsuarios() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponse> buscarUsuario(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<String> criarNovoUsuario(@Valid @RequestBody UsuarioRequest request) {
        usuarioService.criarUsuario(request);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuário criado com sucesso!");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> editarUsuario(@PathVariable Long id, @Valid @RequestBody UsuarioUpdateRequest request){
        usuarioService.atualizarUsuario(id, request);
        return ResponseEntity.ok().body("Perfil de usuario Atualizado com sucesso!");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarUsuario(@PathVariable Long id){
        usuarioService.DeletarUsuario(id);
        return ResponseEntity.noContent().build();
    }

    /*aqui fica aonde o usuario se controla e atualiza o de cima é para o admin*/
    @GetMapping("/me")
    public ResponseEntity<UsuarioResponse> meuPerfil(@AuthenticationPrincipal Usuario usuario){
        return ResponseEntity.ok(usuarioService.buscarPorId(usuario.getId()));
    }

    @PutMapping("/me")
    public ResponseEntity<String> editarMeuPerfil(@AuthenticationPrincipal Usuario usuario, @Valid @RequestBody
    UsuarioUpdateRequest request){
        usuarioService.atualizarUsuario(usuario.getId(),request);
        return ResponseEntity.ok().body("Seu perfil foi atualizado com sucesso");
    }

}
