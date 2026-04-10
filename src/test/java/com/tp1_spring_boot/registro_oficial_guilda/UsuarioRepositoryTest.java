package com.tp1_spring_boot.registro_oficial_guilda;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Usuario;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UsuarioRepositoryTest {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void deveCarregarUsuarioComRoles() {

        Optional<Usuario> usuarioOpt = usuarioRepository.buscarComRoles(1L);

        assertTrue(usuarioOpt.isPresent());

        Usuario usuario = usuarioOpt.get();

        assertNotNull(usuario.getRoles());
        assertFalse(usuario.getRoles().isEmpty());
    }

    @Test
    void deveTerOrganizacaoAssociada() {

        Usuario usuario = usuarioRepository.findById(1L).orElseThrow();

        assertNotNull(usuario.getOrganizacao());
        assertNotNull(usuario.getOrganizacao().getId());
    }
}
