package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.exceptions.AnimeAlreadyExistsException;
import com.senpaiclub.senpaiclub.exceptions.AnimeNotFoundException;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.*;

@Service
public class AnimeService
{
    private final Map<Long, String> animes = new HashMap<>(Map.of(
            1L, "Noragami",
            2L, "Gachiakuta",
            3L, "Cyberpunk Edgerunners 2"
    ));

    public List<String> listarTodosAnimes()
    {
        return new ArrayList<>(animes.values());
    }

    public Optional<String> buscarTitulo(Long id)
    {
        return Optional.ofNullable(animes.get(id)).orElseThrow(AnimeNotFoundException::new).describeConstable();
    }

    public String criarAnime(Long id, String titulo)
    {
        if(animes.containsKey(id)) throw new AnimeAlreadyExistsException();

        if(titulo == null || titulo.isBlank()) throw new IllegalArgumentException("O titulo do anime está vazio!");

        animes.put(id,titulo);

        return titulo;
    }

    public String atualizarAnime(Long id, String titulo)
    {
        if(!animes.containsKey(id)) throw new AnimeNotFoundException();

        if(titulo == null || titulo.isBlank()) throw new IllegalArgumentException("O titulo do anime está vazio!");

        animes.put(id,titulo);

        return titulo;
    }

    public String deletarAnime(Long id)
    {
        if(animes.remove(id) == null) throw new AnimeNotFoundException();

        return "Anime deletado com sucesso";
    }

}
