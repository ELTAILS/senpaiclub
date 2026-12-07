package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.service.MangaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/mangas")
public class MangaController
{
    private final MangaService mangaService;

    public MangaController(MangaService mangaService) {
        this.mangaService = mangaService;
    }

    @GetMapping
    public List<String> listarMangas()
    {
        return mangaService.listarTodosMangas();
    }

    @GetMapping("/{id}")
    public Optional<String> getManga(@PathVariable long id)
    {
        return mangaService.buscarObra(id);
    }

}
