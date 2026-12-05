package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.service.AnimeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/animes")
@ControllerAdvice
public class AnimeController
{

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping
    public List<String> listarAmines()
    {
        return animeService.listarTodosAnimes();
    }

    @GetMapping("/{id}")
    public Optional<String> getAnime(@PathVariable Long id)
    {
        return animeService.buscarTitulo(id);
    }
}
