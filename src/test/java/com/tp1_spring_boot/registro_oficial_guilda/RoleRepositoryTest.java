package com.tp1_spring_boot.registro_oficial_guilda;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Role;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.RoleRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class RoleRepositoryTest {

    @Autowired
    private RoleRepository roleRepository;

    @Test
    void deveCarregarRolesComPermissions() {

        List<Role> roles = roleRepository.listarComPermissions();

        assertFalse(roles.isEmpty());

        Role role = roles.get(0);

        assertNotNull(role.getPermissions());
        assertFalse(role.getPermissions().isEmpty());
    }
}
