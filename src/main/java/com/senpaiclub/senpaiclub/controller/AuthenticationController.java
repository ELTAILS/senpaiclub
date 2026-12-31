package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.request.AuthenticationRequest;
import com.senpaiclub.senpaiclub.dto.request.UsuarioRequest;
import com.senpaiclub.senpaiclub.dto.response.LoginResponse;
import com.senpaiclub.senpaiclub.dto.response.UsuarioResponse;
import com.senpaiclub.senpaiclub.service.LoginService;
import com.senpaiclub.senpaiclub.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthenticationController {

    private final LoginService loginService;
    private final UsuarioService usuarioService;

    public AuthenticationController(LoginService loginService, UsuarioService usuarioService){
        this.loginService = loginService;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody AuthenticationRequest request) {
        return ResponseEntity.ok(loginService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<UsuarioResponse> register(@Valid @RequestBody UsuarioRequest request){
        UsuarioResponse response = usuarioService.criarUsuario(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
