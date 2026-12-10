package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.MangaRequest;
import com.senpaiclub.senpaiclub.model.Manga;
import com.senpaiclub.senpaiclub.service.MangaService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mangas")
public class MangaController
{
    private final MangaService mangaService;

    public MangaController(MangaService mangaService) {
        this.mangaService = mangaService;
    }

    @GetMapping
    public List<Manga> listarMangas()
    {
        return mangaService.listarMangas();
    }

    @GetMapping("/{id}")
    public Manga getManga(@PathVariable long id)
    {
        return mangaService.buscarObra(id);
    }

    @PostMapping
    public Manga criarManga(@Valid @RequestBody MangaRequest request)
    {
        return mangaService.criarManga(request.manga());
    }

    @PutMapping("/{id}")
    public Manga atualizarManga(@PathVariable long id, @Valid @RequestBody MangaRequest request)
    {
        return mangaService.atualizarManga(id, request.manga());
    }

    @DeleteMapping("/{id}")
    public Manga deletarManga(@PathVariable long id)
    {
        return mangaService.deletarManga(id);
    }

}
