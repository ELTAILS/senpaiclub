package com.senpaiclub.senpaiclub.repository;

import com.senpaiclub.senpaiclub.model.Manga;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MangaRepository extends JpaRepository<Manga, Long> {
    boolean existsByTituloAndIdNot(String titulo, Long id);
    boolean existsByTitulo(String titulo);
}
