package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    @Query("""
        SELECT u FROM Usuario u
        LEFT JOIN FETCH u.roles
        WHERE u.id = :id
    """)
    Optional<Usuario> buscarComRoles(Long id);

    @Query("""
        SELECT DISTINCT u FROM Usuario u
        LEFT JOIN FETCH u.roles
    """)
    List<Usuario> listarComRoles();
}