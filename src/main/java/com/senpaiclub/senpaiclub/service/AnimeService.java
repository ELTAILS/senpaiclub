package com.senpaiclub.senpaiclub.service;

import com.senpaiclub.senpaiclub.exceptions.AnimeNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.Optional;

@Service
public class AnimeService
{
    private final Map<Long,String> animes = Map.of(
            1L, "Noragami",
            2L, "Gachiakuta",
            3L, "Cyberpunk Edgerunners 2"
    );

    public Optional<String> buscarTitulo(Long id)
    {

        return Optional.ofNullable(animes.get(id)).orElseThrow(AnimeNotFoundException::new).describeConstable();
    }

}
