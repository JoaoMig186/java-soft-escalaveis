package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface JpaAventureiroRepository
        extends JpaRepository<Aventureiro, Long>,
        JpaSpecificationExecutor<Aventureiro> {
}
