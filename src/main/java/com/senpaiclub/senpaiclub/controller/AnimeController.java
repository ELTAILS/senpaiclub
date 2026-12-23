package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.request.AnimeRequest;
import com.senpaiclub.senpaiclub.dto.response.AnimeResponse;
import com.senpaiclub.senpaiclub.service.AnimeService;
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
@RequestMapping("/animes")
public class AnimeController
{

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping
    public ResponseEntity<Page<AnimeResponse>> listarAnimes(@RequestParam(required = false) String tema,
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
            return ResponseEntity.ok(animeService.buscarPorTema(tema, pageable));
        return ResponseEntity.ok(animeService.listarTodosAnimes(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimeResponse> getAnime(@PathVariable Long id) {
        return ResponseEntity.ok(animeService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<AnimeResponse> criarAnime(@Valid @RequestBody AnimeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(animeService.criarAnime(request.titulo()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnimeResponse> atualizarAnime(@PathVariable Long id, @Valid @RequestBody AnimeRequest request) {
        return ResponseEntity.ok(animeService.atualizarAnime(id, request.titulo()));
    }

    @PutMapping("/{animeId}/temas/{temaId}")
    public ResponseEntity<AnimeResponse> vincularTema(@PathVariable Long animeId, @PathVariable Long temaId) {
        return ResponseEntity.ok(animeService.vincularTema(animeId, temaId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<AnimeResponse> deletarAnime(@PathVariable Long id) {
        animeService.deletarAnime(id);
        return ResponseEntity.noContent().build();
    }

}
