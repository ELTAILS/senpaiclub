package com.senpaiclub.senpaiclub.controller;

import com.senpaiclub.senpaiclub.dto.request.TemaRequest;
import com.senpaiclub.senpaiclub.dto.response.TemaResponse;
import com.senpaiclub.senpaiclub.model.Tema;
import com.senpaiclub.senpaiclub.service.TemaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/temas")
public class TemaController {

    private TemaService temaService;

    public TemaController(TemaService temaService) {
        this.temaService = temaService;
    }

    @GetMapping
    public ResponseEntity<List<TemaResponse>> listarTemas(){
        return ResponseEntity.ok(temaService.listarTemas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TemaResponse> getTema(@PathVariable Long id) {
        return ResponseEntity.ok(temaService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<TemaResponse> criarTema(@Valid @RequestBody TemaRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(temaService.criarTema(request.nome()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TemaResponse> atualizarTema(@PathVariable Long id, @Valid @RequestBody TemaRequest request){
        return ResponseEntity.ok(temaService.editarTema(id,request.nome()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTema(@PathVariable Long id){
        temaService.deletarTema(id);
        return ResponseEntity.noContent().build();
    }
}
