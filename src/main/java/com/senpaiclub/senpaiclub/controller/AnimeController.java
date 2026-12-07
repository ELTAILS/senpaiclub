package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.service.AnimeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/animes")
public class AnimeController
{

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping
    public List<String> listarAnimes()
    {
        return animeService.listarTodosAnimes();
    }

    @GetMapping("/{id}")
    public Optional<String> getAnime(@PathVariable Long id)
    {
        return animeService.buscarTitulo(id);
    }

    @PostMapping("/{id}")
    public String criarAnime(@PathVariable long id, @RequestBody String titulo)
    {
        return animeService.criarAnime(id, titulo);
    }

    @PutMapping("/{id}")
    public String atualizarAnime(@PathVariable long id, @RequestBody String titulo)
    {
        return animeService.atualizarAnime(id,titulo);
    }

    @DeleteMapping("/{id}")
    public String deletarAnime(@PathVariable Long id)
    {
        return animeService.deletarAnime(id);
    }

}
