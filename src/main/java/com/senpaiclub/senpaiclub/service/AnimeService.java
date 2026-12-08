package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.exceptions.AnimeNotFoundException;
import com.senpaiclub.senpaiclub.model.Anime;
import com.senpaiclub.senpaiclub.repository.AnimeRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AnimeService
{

    private final AnimeRepository animeRepository;

    public AnimeService(AnimeRepository animeRepository) {
        this.animeRepository = animeRepository;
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

    public Anime deletarAnime(Long id)
    {
        Anime anime = buscarPorId(id);

        animeRepository.delete(anime);
        return anime;
    }

}
