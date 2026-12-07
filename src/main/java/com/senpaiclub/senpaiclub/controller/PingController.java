package com.senpaiclub.senpaiclub.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
@RestController + @GetMapping
A classe marcada com @RestController recebe requisições HTTP e devolve dados (JSON ou texto), não páginas.
@GetMapping("/ping") liga o metodo a GET /ping. É a recepção do prédio: atende o pedido e entrega a resposta.
*/
@RestController
@RequestMapping("/ping")
public class PingController
{
    @GetMapping
    public String ping() {
        return "pong"; // resposta do endpoint
    }

}
