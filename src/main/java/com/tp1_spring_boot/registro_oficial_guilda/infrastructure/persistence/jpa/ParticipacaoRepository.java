package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Participacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.ParticipacaoId;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.RankingParticipacaoResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ParticipacaoRepository extends JpaRepository<Participacao, ParticipacaoId> {
    boolean existsByMissao_IdAndAventureiro_Id(Long missaoId, Long aventureiroId);

    Optional<Participacao> findFirstByAventureiro_IdOrderByDataRegistroDesc(Long aventureiroId);

    @Query("""
    select new com.tp1_spring_boot.registro_oficial_guilda.dto.response.RankingParticipacaoResponse(
            a.id,
            a.nome,
            count(p.id),
            coalesce(sum(p.recompensa), 0),
            sum(case when p.destaque = true then 1 else 0 end)
        )
        from Participacao p
        join p.aventureiro a
        join p.missao m
        where a.organizacao.id = :organizacaoId
        group by a.id, a.nome
        order by count(p.id) desc, coalesce(sum(p.recompensa), 0) desc
    """)
    List<RankingParticipacaoResponse> gerarRanking(Long organizacaoId);

    @Query("""
        select new com.tp1_spring_boot.registro_oficial_guilda.dto.response.RankingParticipacaoResponse(
            a.id,
            a.nome,
            count(p.id),
            coalesce(sum(p.recompensa), 0),
            sum(case when p.destaque = true then 1 else 0 end)
        )
        from Participacao p
        join p.aventureiro a
        join p.missao m
        where a.organizacao.id = :organizacaoId
          and m.status = :status
        group by a.id, a.nome
        order by count(p.id) desc, coalesce(sum(p.recompensa), 0) desc
    """)
    List<RankingParticipacaoResponse> gerarRankingPorStatus(Long organizacaoId, StatusMissao status);

    @Query("""
        select new com.tp1_spring_boot.registro_oficial_guilda.dto.response.RankingParticipacaoResponse(
            a.id,
            a.nome,
            count(p.id),
            coalesce(sum(p.recompensa), 0),
            sum(case when p.destaque = true then 1 else 0 end)
        )
        from Participacao p
        join p.aventureiro a
        join p.missao m
        where a.organizacao.id = :organizacaoId
          and p.dataRegistro >= :dataInicio
          and p.dataRegistro <= :dataFim
        group by a.id, a.nome
        order by count(p.id) desc, coalesce(sum(p.recompensa), 0) desc
    """)
    List<RankingParticipacaoResponse> gerarRankingPorPeriodo(
            Long organizacaoId,
            LocalDateTime dataInicio,
            LocalDateTime dataFim
    );

    @Query("""
        select new com.tp1_spring_boot.registro_oficial_guilda.dto.response.RankingParticipacaoResponse(
            a.id,
            a.nome,
            count(distinct p.id),
            coalesce(sum(p.recompensa), 0),
            sum(case when p.destaque = true then 1 else 0 end)
        )
        from Participacao p
        join p.aventureiro a
        join p.missao m
        where a.organizacao.id = :organizacaoId
          and m.status = :status
          and p.dataRegistro >= :dataInicio
          and p.dataRegistro <= :dataFim
        group by a.id, a.nome
        order by count(p.id) desc, coalesce(sum(p.recompensa), 0) desc
    """)
    List<RankingParticipacaoResponse> gerarRankingPorPeriodoEStatus(
            Long organizacaoId,
            StatusMissao status,
            LocalDateTime dataInicio,
            LocalDateTime dataFim
    );
}
