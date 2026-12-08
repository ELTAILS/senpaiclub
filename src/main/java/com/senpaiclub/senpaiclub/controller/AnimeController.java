package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.AnimeRequest;
import com.senpaiclub.senpaiclub.model.Anime;
import com.senpaiclub.senpaiclub.service.AnimeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/animes")
public class AnimeController
{

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping
    public List<Anime> listarAnimes()
    {
        return animeService.listarTodosAnimes();
    }

    @GetMapping("/{id}")
    public Anime getAnime(@PathVariable Long id)
    {
        return animeService.buscarPorId(id);
    }

    @PostMapping
    public Anime criarAnime(@Valid @RequestBody AnimeRequest request)
    {
        return animeService.criarAnime(request.titulo());
    }

    @PutMapping("/{id}")
    public Anime atualizarAnime(@PathVariable Long id, @Valid @RequestBody AnimeRequest request)
    {
        return animeService.atualizarAnime(id,request.titulo());
    }

    @DeleteMapping("/{id}")
    public Anime deletarAnime(@PathVariable Long id)
    {
        return animeService.deletarAnime(id);
    }

}
