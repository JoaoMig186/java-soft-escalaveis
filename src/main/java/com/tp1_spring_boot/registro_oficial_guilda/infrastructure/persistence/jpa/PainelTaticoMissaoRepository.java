package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.PainelTaticoMissao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PainelTaticoMissaoRepository extends JpaRepository<PainelTaticoMissao, Long> {

    List<PainelTaticoMissao> findTop10ByUltimaAtualizacaoBetweenOrderByIndiceProntidaoDesc (
            LocalDateTime diaLimite,
            LocalDateTime hoje
    );
}
