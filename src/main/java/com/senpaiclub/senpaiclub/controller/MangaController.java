package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.request.MangaRequest;
import com.senpaiclub.senpaiclub.dto.response.MangaResponse;
import com.senpaiclub.senpaiclub.service.MangaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mangas")
public class MangaController
{

    private final MangaService mangaService;

    public MangaController(MangaService mangaService) {
        this.mangaService = mangaService;
    }

    @GetMapping
    public ResponseEntity<Page<MangaResponse>> listarMangas(@RequestParam(required = false) String tema,
                                                            @RequestParam(defaultValue = "0") @Min(value = 0, message =
                                                                    "page deve ser maior que ou igual à 0") int page,
                                                            @RequestParam(defaultValue = "10") @Min(value = 1, message =
                                                                    "size: deve ser maior que ou igual à 1") @Max(50) int size) {
        Sort sort = Sort.by(
                Sort.Order.asc("titulo").ignoreCase(),
                Sort.Order.asc("id")
        );

        Pageable pageable = PageRequest.of(page, size, sort);

        if (tema != null && !tema.isBlank())
            return ResponseEntity.ok(mangaService.buscarPorTema(tema, pageable));
        return ResponseEntity.ok(mangaService.listarMangas(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MangaResponse> getManga(@PathVariable Long id) {
        return ResponseEntity.ok(mangaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<MangaResponse> criarManga(@Valid @RequestBody MangaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(mangaService.criarManga(request.titulo()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MangaResponse> atualizarManga(@PathVariable Long id, @Valid @RequestBody MangaRequest request) {
        return ResponseEntity.ok(mangaService.atualizarManga(id,request.titulo()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarManga(@PathVariable Long id) {
        mangaService.deletarManga(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{mangaId}/temas/{temaId}")
    public ResponseEntity<MangaResponse> vincularTema(@PathVariable Long mangaId, @PathVariable Long temaId) {
        return ResponseEntity.ok(mangaService.vincularTema(mangaId, temaId));
    }
}
