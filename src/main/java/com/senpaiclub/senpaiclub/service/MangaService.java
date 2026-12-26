package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.response.MangaResponse;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.entity.Manga;
import com.senpaiclub.senpaiclub.entity.Tema;
import com.senpaiclub.senpaiclub.repository.MangaRepository;
import com.senpaiclub.senpaiclub.repository.TemaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MangaService {
    private final MangaRepository mangaRepository;
    private final TemaRepository temaRepository;

    public MangaService(MangaRepository mangaRepository, TemaRepository temaRepository) {
        this.mangaRepository = mangaRepository;
        this.temaRepository = temaRepository;
    }

    private Manga buscarEntidade(Long id) {
        return mangaRepository.findById(id).orElseThrow(MangaNotFoundException::new);
    }

    @Transactional(readOnly = true)
    public Page<MangaResponse> listarMangas(Pageable pageable) {
        return mangaRepository.findAll(pageable).map(MangaResponse::from);
    }

    @Transactional(readOnly = true)
    public MangaResponse buscarPorId(Long id) {
        return MangaResponse.from(buscarEntidade(id));
    }

    @Transactional
    public MangaResponse criarManga(String titulo) {
        Manga manga = mangaRepository.save(new Manga(titulo));
        return MangaResponse.from(manga);
    }

    @Transactional
    public MangaResponse atualizarManga(Long id, String titulo) {
        Manga manga = buscarEntidade(id);

        manga.setTitulo(titulo);
        return MangaResponse.from(manga);
    }

    @Transactional
    public void deletarManga(Long id) {
        Manga manga = buscarEntidade(id);
        mangaRepository.delete(manga);
    }

    @Transactional
    public MangaResponse vincularTema(Long mangaId, Long temaId) {
        Manga manga = buscarEntidade(mangaId);
        Tema tema = temaRepository.findById(temaId).orElseThrow(TemaNotFoundException::new);
        manga.adicionarTema(tema);
        return MangaResponse.from(manga);
    }

    @Transactional(readOnly = true)
    public Page<MangaResponse> buscarPorTema(String tema, Pageable pageable){
        return mangaRepository.buscarPorTema(tema,pageable).map(MangaResponse::from);
    }

}
