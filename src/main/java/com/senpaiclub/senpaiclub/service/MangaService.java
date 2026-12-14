package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.exceptions.anime.AnimeNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaAlreadyExistsException;
import com.senpaiclub.senpaiclub.exceptions.manga.MangaNotFoundException;
import com.senpaiclub.senpaiclub.exceptions.tema.TemaNotFoundException;
import com.senpaiclub.senpaiclub.model.Anime;
import com.senpaiclub.senpaiclub.model.Manga;
import com.senpaiclub.senpaiclub.model.Tema;
import com.senpaiclub.senpaiclub.repository.MangaRepository;
import com.senpaiclub.senpaiclub.repository.TemaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MangaService {
    private final MangaRepository mangaRepository;
    private final TemaRepository temaRepository;

    public MangaService(MangaRepository mangaRepository, TemaRepository temaRepository) {
        this.mangaRepository = mangaRepository;
        this.temaRepository = temaRepository;
    }

    public List<Manga> listarMangas()
    {
        return mangaRepository.findAll();
    }

    public Manga buscarPorId(Long id)
    {
        return mangaRepository.findById(id).orElseThrow(MangaNotFoundException::new);
    }

    public Manga criarManga(String nome)
    {
        return mangaRepository.save(new Manga(nome));
    }

    public Manga atualizarManga(Long id, String nome)
    {
        if (mangaRepository.existsByTituloAndIdNot(nome, id)) throw new MangaAlreadyExistsException();

        Manga manga = buscarPorId(id);

        manga.setTitulo(nome);
        return mangaRepository.save(manga);
    }

    public void deletarManga(Long id)
    {
        Manga manga = buscarPorId(id);

        mangaRepository.delete(manga);
    }

    @Transactional
    public Manga vincularTema(Long mangaId, Long temaId) {
        Manga manga = mangaRepository.findById(mangaId).orElseThrow(MangaNotFoundException::new);
        Tema tema = temaRepository.findById(temaId).orElseThrow(TemaNotFoundException::new);
        manga.adicionarTema(tema);
        return manga;
    }

}
