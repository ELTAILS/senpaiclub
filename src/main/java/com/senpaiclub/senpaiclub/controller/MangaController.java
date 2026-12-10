package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.MangaRequest;
import com.senpaiclub.senpaiclub.model.Manga;
import com.senpaiclub.senpaiclub.service.MangaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<List<Manga>> listarMangas()
    {
        return ResponseEntity.ok(mangaService.listarMangas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Manga> getManga(@PathVariable long id)
    {
        return ResponseEntity.ok(mangaService.buscarObra(id));
    }

    @PostMapping
    public ResponseEntity<Manga> criarManga(@Valid @RequestBody MangaRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(mangaService.criarManga(request.manga()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Manga> atualizarManga(@PathVariable long id, @Valid @RequestBody MangaRequest request)
    {
        return ResponseEntity.ok(mangaService.atualizarManga(id,request.manga()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Manga> deletarManga(@PathVariable long id)
    {
        mangaService.deletarManga(id);
        return ResponseEntity.noContent().build();
    }

}
