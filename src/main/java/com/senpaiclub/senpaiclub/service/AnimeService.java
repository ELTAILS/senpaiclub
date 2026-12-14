package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.response.AnimeResponse;
import com.senpaiclub.senpaiclub.exceptions.anime.AnimeNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.model.Anime;
import com.senpaiclub.senpaiclub.model.Tema;
import com.senpaiclub.senpaiclub.repository.AnimeRepository;
import com.senpaiclub.senpaiclub.repository.TemaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AnimeService
{

    private final AnimeRepository animeRepository;
    private final TemaRepository temaRepository;

    public AnimeService(AnimeRepository animeRepository, TemaRepository temaRepository) {
        this.animeRepository = animeRepository;
        this.temaRepository = temaRepository;
    }

    public List<Anime> listarTodosAnimes()
    {
        return animeRepository.findAll();
    }

    public Anime buscarPorId(Long id)
    {
        return animeRepository.findById(id).orElseThrow(AnimeNotFoundException::new);
    }

    public Anime criarAnime(String titulo)
    {
        return animeRepository.save(new Anime(titulo));
    }

    public Anime atualizarAnime(Long id, String titulo)
    {
        Anime anime = buscarPorId(id);

        anime.setTitulo(titulo);

        return animeRepository.save(anime);

    }

    public void deletarAnime(Long id)
    {
        Anime anime = buscarPorId(id);

        animeRepository.delete(anime);
    }

    @Transactional                 // use o import do Spring (org.springframework.transaction.annotation)
    public Anime vincularTema(Long animeId, Long temaId) {
        Anime anime = animeRepository.findById(animeId).orElseThrow(AnimeNotFoundException::new);
        Tema tema = temaRepository.findById(temaId).orElseThrow(TemaNotFoundException::new);
        anime.adicionarTema(tema);
        return anime;              // ao fim do metodo, a transação grava a ligação
    }

}
