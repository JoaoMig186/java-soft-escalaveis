package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AventureiroRepository
        extends JpaRepository<Aventureiro, Long>,
        JpaSpecificationExecutor<Aventureiro> {

        @Query("""
            select count(p)
            from Participacao p
            where p.aventureiro.id = :aventureiroId
        """)
        Long contarParticipacoesPorAventureiroId(@Param("aventureiroId") Long aventureiroId);
}
