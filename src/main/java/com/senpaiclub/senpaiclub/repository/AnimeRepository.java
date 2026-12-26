package com.senpaiclub.senpaiclub.repository;

import com.senpaiclub.senpaiclub.entity.Anime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AnimeRepository extends JpaRepository<Anime, Long> {
    boolean existsByAnilistId(Long anilistId);
    boolean existsByAnilistIdAndIdNot(Long anilistId, Long id);
    @Query("SELECT a FROM Anime a WHERE EXISTS (SELECT t FROM a.temas t WHERE LOWER(t.nome) = LOWER(:tema))")

    Page<Anime> buscarPorTema(@Param("tema") String tema, Pageable pageable);
}
