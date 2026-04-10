package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, Long> {

    @Query("""
        SELECT DISTINCT r FROM Role r
        LEFT JOIN FETCH r.permissions
    """)
    List<Role> listarComPermissions();
}