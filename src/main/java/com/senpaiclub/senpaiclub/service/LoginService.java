package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.request.AuthenticationRequest;
import com.senpaiclub.senpaiclub.dto.response.LoginResponse;
import com.senpaiclub.senpaiclub.entity.Usuario;
import com.senpaiclub.senpaiclub.infra.Security.TokenService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    public LoginService(AuthenticationManager authenticationManager, TokenService tokenService) {
        this.authenticationManager = authenticationManager;
        this.tokenService = tokenService;
    }

    public LoginResponse login(AuthenticationRequest request){
        var usernamePassword = new UsernamePasswordAuthenticationToken(request.email(), request.password());
        var auth = authenticationManager.authenticate(usernamePassword);
        var token = tokenService.generateToken((Usuario) auth.getPrincipal());
        return new LoginResponse(token);
    }

}
