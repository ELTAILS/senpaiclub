package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.request.AnimeRequest;
import com.senpaiclub.senpaiclub.dto.response.AnimeResponse;
import com.senpaiclub.senpaiclub.exceptions.anime.AnimeJaCadastradoException;
import com.senpaiclub.senpaiclub.exceptions.anime.AnimeNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.entity.Anime;
import com.senpaiclub.senpaiclub.entity.Tema;
import com.senpaiclub.senpaiclub.repository.AnimeRepository;
import com.senpaiclub.senpaiclub.repository.TemaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AnimeService {
    private final AnimeRepository animeRepository;
    private final TemaRepository temaRepository;

    public AnimeService(AnimeRepository animeRepository, TemaRepository temaRepository) {
        this.animeRepository = animeRepository;
        this.temaRepository = temaRepository;
    }

    private Anime buscarEntidade(Long id) {
        return animeRepository.findById(id).orElseThrow(AnimeNotFoundException::new);
    }

    private void validarAnilistIdDisponivel(Long anilistId, Long idAtual) {
        if (anilistId == null) return;
        boolean existe = (idAtual == null) ? animeRepository.existsByAnilistId(anilistId)
                : animeRepository.existsByAnilistIdAndIdNot(anilistId, idAtual);
        if (existe) throw new AnimeJaCadastradoException();
    }

    private void aplicarDados(Anime anime, AnimeRequest request) {
        anime.setTitulo(request.titulo());
        anime.setSinopse(request.sinopse());
        anime.setAnoLancamento(request.anoLancamento());
        anime.setStatus(request.status());
        anime.setEpisodios(request.episodios());
        anime.setAnilistId(request.anilistId());
        anime.setImagemUrl(request.imagemUrl());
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
    public AnimeResponse criarAnime(AnimeRequest request) {
        validarAnilistIdDisponivel(request.anilistId(), null);
        Anime anime = new Anime(request.titulo());
        aplicarDados(anime, request);
        return AnimeResponse.from(animeRepository.save(anime));
    }

    @Transactional
    public AnimeResponse atualizarAnime(Long id, AnimeRequest request) {
        Anime anime = buscarEntidade(id);
        validarAnilistIdDisponivel(request.anilistId(), id);
        aplicarDados(anime, request);
        return AnimeResponse.from(anime);
    }

    @Transactional
    public void deletarAnime(Long id) {
        Anime anime = buscarEntidade(id);
        animeRepository.delete(anime);
    }

    @Transactional
    public AnimeResponse vincularTema(Long animeId, Long temaId) {
        Anime anime = buscarEntidade(animeId);
        Tema tema = temaRepository.findById(temaId).orElseThrow(TemaNotFoundException::new);
        anime.adicionarTema(tema);
        return AnimeResponse.from(anime);
    }

    @Transactional(readOnly = true)
    public Page<AnimeResponse> buscarPorTema(String tema, Pageable pageable) {
        return animeRepository.buscarPorTema(tema, pageable).map(AnimeResponse::from);
    }

}
