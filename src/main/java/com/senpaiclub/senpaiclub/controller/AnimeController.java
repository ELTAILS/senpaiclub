package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.AnimeRequest;
import com.senpaiclub.senpaiclub.model.Anime;
import com.senpaiclub.senpaiclub.model.Manga;
import com.senpaiclub.senpaiclub.service.AnimeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<List<Anime>> listarAnimes()
    {
        return ResponseEntity.ok(animeService.listarTodosAnimes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Anime> getAnime(@PathVariable Long id)
    {
        return ResponseEntity.ok(animeService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Anime> criarAnime(@Valid @RequestBody AnimeRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(animeService.criarAnime(request.titulo()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Anime> atualizarAnime(@PathVariable Long id, @Valid @RequestBody AnimeRequest request)
    {
        return ResponseEntity.ok(animeService.atualizarAnime(id, request.titulo()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Anime> deletarAnime(@PathVariable Long id)
    {
        animeService.deletarAnime(id);
        return ResponseEntity.noContent().build();
    }

}
