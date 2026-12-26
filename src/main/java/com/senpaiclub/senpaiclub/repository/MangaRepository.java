package com.senpaiclub.senpaiclub.repository;

import com.senpaiclub.senpaiclub.entity.Manga;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MangaRepository extends JpaRepository<Manga, Long> {
    boolean existsByAnilistId(Long anilistId);
    boolean existsByAnilistIdAndIdNot(Long anilistId, Long id);
    @Query("SELECT a FROM Manga a WHERE EXISTS (SELECT t FROM a.temas t WHERE LOWER(t.nome) = LOWER(:tema))")
    Page<Manga> buscarPorTema(@Param("tema") String tema, Pageable pageable);
}
