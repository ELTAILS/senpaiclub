package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.response.AnimeResponse;
import com.senpaiclub.senpaiclub.exceptions.anime.AnimeAlreadyExistsException;
import com.senpaiclub.senpaiclub.exceptions.anime.AnimeNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.model.Anime;
import com.senpaiclub.senpaiclub.model.Tema;
import com.senpaiclub.senpaiclub.repository.AnimeRepository;
import com.senpaiclub.senpaiclub.repository.TemaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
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

    private Anime buscarEntidade(Long id) {
        return animeRepository.findById(id).orElseThrow(AnimeNotFoundException::new);
    }

    @Transactional(readOnly = true)
    public Page<AnimeResponse> listarTodosAnimes(Pageable pageable) {
        return animeRepository.findAll(pageable).map(AnimeResponse::from);
    }

    @Transactional(readOnly = true)
    public AnimeResponse buscarPorId(Long id) {
        return AnimeResponse.from(buscarEntidade(id));
    }

    @Transactional
    public AnimeResponse criarAnime(String titulo) {
        Anime anime = animeRepository.save(new Anime(titulo));
        return AnimeResponse.from(anime);
    }

    @Transactional
    public AnimeResponse atualizarAnime(Long id, String titulo) {
        Anime anime = buscarEntidade(id);

       if(animeRepository.existsByTituloAndIdNot(titulo,id))
           throw new AnimeAlreadyExistsException();

        anime.setTitulo(titulo);
        return AnimeResponse.from(anime);
    }

    @Transactional
    public void deletarAnime(Long id) {
        Anime anime = buscarEntidade(id);
        animeRepository.delete(anime);
    }

    @Transactional
    public AnimeResponse vincularTema(Long animeId, Long temaId) {
        Anime anime = animeRepository.findById(animeId).orElseThrow(AnimeNotFoundException::new);
        Tema tema = temaRepository.findById(temaId).orElseThrow(TemaNotFoundException::new);
        anime.adicionarTema(tema);
        return AnimeResponse.from(anime);
    }

    public Page<AnimeResponse> buscarPorTema(String tema, Pageable pageable) {
        return animeRepository.buscarPorTema(tema, pageable).map(AnimeResponse::from);
    }

}
