package com.senpaiclub.senpaiclub.repository;

import com.senpaiclub.senpaiclub.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findById(Long id);
    boolean existsByEmail(String email);
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}
