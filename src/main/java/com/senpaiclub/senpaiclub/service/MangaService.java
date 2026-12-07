package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.exceptions.MangaNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class MangaService {
    private final Map<Long, String> mangas = new HashMap<>(Map.of(
            1L, "tokyo ghoul",
            2L, "sousou no frieren"
    ));

    public List<String> listarTodosMangas()
    {
        return new ArrayList<>(mangas.values());
    }

    public Optional<String> buscarObra(Long id)
    {
        return Optional.ofNullable(mangas.get(id)).orElseThrow(MangaNotFoundException::new).describeConstable();
    }

}
