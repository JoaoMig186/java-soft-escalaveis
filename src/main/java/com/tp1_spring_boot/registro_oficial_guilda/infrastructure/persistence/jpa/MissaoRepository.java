package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Missao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.RelatorioMissaoResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface MissaoRepository extends JpaRepository<Missao, Long>, JpaSpecificationExecutor<Missao> {
    @Query("""
    select distinct m
    from Missao m
    left join fetch m.participacoes p
    left join fetch p.aventureiro a
    where m.id = :id
""")
    Optional<Missao> buscarDetalhePorId(@Param("id") Long id);

    @Query("""
        select new com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.RelatorioMissaoResponse(
            m.id,
            m.titulo,
            m.status,
            m.nivelPerigo,
            count(distinct p.id),
            coalesce(sum(p.recompensa), 0)
        )
        from Missao m
        left join m.participacoes p
        where m.organizacao.id = :organizacaoId
          and (:status is null or m.status = :status)
          and m.createdAt >= :dataInicio
          and m.createdAt <= :dataFim
        group by m.id, m.titulo, m.status, m.nivelPerigo
        order by m.createdAt desc
    """)
    List<RelatorioMissaoResponse> gerarRelatorioMissoes(
            @Param("organizacaoId") Long organizacaoId,
            @Param("status") StatusMissao status,
            @Param("dataInicio") LocalDateTime dataInicio,
            @Param("dataFim") LocalDateTime dataFim
    );
}
