package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.dto.response.MangaResponse;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaAlreadyExistsException;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.model.Manga;
import com.senpaiclub.senpaiclub.model.Tema;
import com.senpaiclub.senpaiclub.repository.MangaRepository;
import com.senpaiclub.senpaiclub.repository.TemaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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
    public List<MangaResponse> listarMangas() {
        return mangaRepository.findAll().stream().map(MangaResponse::from).toList();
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

        if (mangaRepository.existsByTituloAndIdNot(titulo, id))
            throw new MangaAlreadyExistsException();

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

}
