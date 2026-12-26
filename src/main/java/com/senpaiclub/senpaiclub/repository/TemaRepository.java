package com.senpaiclub.senpaiclub.repository;

import com.senpaiclub.senpaiclub.entity.Tema;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TemaRepository extends JpaRepository<Tema, Long> {
    boolean existsByNome(String nome);
}
