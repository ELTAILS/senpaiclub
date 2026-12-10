package com.senpaiclub.senpaiclub.repository;

import com.senpaiclub.senpaiclub.model.Manga;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MangaRepository extends JpaRepository<Manga, Long> {
    boolean existsByNomeAndIdNot(String nome, Long id);
    boolean existsByNome(String nome);
}
