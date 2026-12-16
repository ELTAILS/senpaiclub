package com.senpaiclub.senpaiclub.repository;

import com.senpaiclub.senpaiclub.model.Anime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AnimeRepository extends JpaRepository<Anime, Long> {
    boolean existsByTituloAndIdNot(String titulo, Long id);
    @Query("""
        SELECT DISTINCT a FROM Anime a JOIN a.temas t WHERE LOWER(t.nome) = LOWER(:tema)
    """)
    List<Anime> buscarPorTema(@Param("tema") String tema);
    @Query("""
        SELECT DISTINCT a FROM Anime a JOIN a.temas t WHERE LOWER(t.nome) = LOWER(:tema)
    """)
    Page<Anime> buscarPorTema(@Param("tema") String tema, Pageable pageable);
}
