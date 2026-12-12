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

    public Manga buscarPorId(Long id)
    {
        return mangaRepository.findById(id).orElseThrow(MangaNotFoundException::new);
    }

    public Manga criarManga(String nome)
    {
        if(mangaRepository.existsByTitulo(nome)) throw new MangaAlreadyExistsException();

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

}
