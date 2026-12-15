package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.request.MangaRequest;
import com.senpaiclub.senpaiclub.dto.response.MangaResponse;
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
    public ResponseEntity<List<MangaResponse>> listarMangas()
    {
        return ResponseEntity.ok(mangaService.listarMangas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MangaResponse> getManga(@PathVariable Long id)
    {
        return ResponseEntity.ok(mangaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<MangaResponse> criarManga(@Valid @RequestBody MangaRequest request)
    {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mangaService.criarManga(request.titulo()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MangaResponse> atualizarManga(@PathVariable Long id, @Valid @RequestBody MangaRequest request)
    {
        return ResponseEntity.ok(mangaService.atualizarManga(id,request.titulo()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarManga(@PathVariable Long id)
    {
        mangaService.deletarManga(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{mangaId}/temas/{temaId}")
    public ResponseEntity<MangaResponse> vincularTema(@PathVariable Long mangaId, @PathVariable Long temaId) {
        return ResponseEntity.ok(mangaService.vincularTema(mangaId, temaId));
    }
}
