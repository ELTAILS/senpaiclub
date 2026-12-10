package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.exceptions.MangaAlreadyExistsException;
import com.senpaiclub.senpaiclub.exceptions.MangaNotFoundException;
import com.senpaiclub.senpaiclub.model.Manga;
import com.senpaiclub.senpaiclub.repository.MangaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MangaService {
    private final MangaRepository mangaRepository;

    public MangaService(MangaRepository mangaRepository) {
        this.mangaRepository = mangaRepository;
    }

    public List<Manga> listarMangas()
    {
        return mangaRepository.findAll();
    }

    public Manga buscarObra(Long id)
    {
        return mangaRepository.findById(id).orElseThrow(MangaNotFoundException::new);
    }

    public Manga criarManga(String nome)
    {
        if(mangaRepository.existsByNome(nome)) throw new MangaAlreadyExistsException();

        return mangaRepository.save(new Manga(nome));
    }

    public Manga atualizarManga(Long id, String nome)
    {
        if (mangaRepository.existsByNomeAndIdNot(nome, id)) throw new MangaAlreadyExistsException();

        Manga manga = buscarObra(id);

        manga.setNome(nome);
        return mangaRepository.save(manga);
    }

    public Manga deletarManga(Long id)
    {
        Manga manga = buscarObra(id);

        mangaRepository.delete(manga);
        return manga;
    }

}
