package com.tp1_spring_boot.registro_oficial_guilda.application.service;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.exception.RecursoNaoEncontradoException;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Missao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Participacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.ParticipacaoId;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.PapelMissao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.RankingParticipacaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.AventureiroRepository;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.MissaoRepository;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.ParticipacaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ParticipacaoService {

    private final MissaoRepository missaoRepository;
    private final AventureiroRepository aventureiroRepository;
    private final ParticipacaoRepository participacaoRepository;

    public ParticipacaoService(
            MissaoRepository missaoRepository,
            AventureiroRepository aventureiroRepository,
            ParticipacaoRepository participacaoRepository
    ) {
        this.missaoRepository = missaoRepository;
        this.aventureiroRepository = aventureiroRepository;
        this.participacaoRepository = participacaoRepository;
    }

    public ParticipacaoId adicionarParticipacao(
            Long missaoId,
            Long aventureiroId,
            PapelMissao papel,
            BigDecimal recompensa,
            Boolean destaque
    ) {

        Missao missao = missaoRepository.findById(missaoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Missão não encontrada."));

        Aventureiro aventureiro = aventureiroRepository.findById(aventureiroId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aventureiro não encontrado."));

        validarRegras(missao, aventureiro);

        boolean jaExiste = participacaoRepository
                .existsByMissao_IdAndAventureiro_Id(missaoId, aventureiroId);

        if (jaExiste) {
            throw new IllegalStateException("Aventureiro já participa desta missão.");
        }

        Participacao participacao = Participacao.criar(
                missao,
                aventureiro,
                papel,
                recompensa,
                destaque
        );

        missao.adicionarParticipacao(participacao);
        aventureiro.adicionarParticipacao(participacao);

        participacaoRepository.save(participacao);

        return participacao.getId();
    }

    @Transactional(readOnly = true)
    public List<RankingParticipacaoResponse> gerarRankingParticipacao(
            Long organizacaoId,
            StatusMissao status,
            LocalDateTime dataInicio,
            LocalDateTime dataFim
    ) {
        if (organizacaoId == null) {
            throw new IllegalArgumentException("O ID da organização é obrigatório.");
        }

        if (dataInicio != null && dataFim != null && dataInicio.isAfter(dataFim)) {
            throw new IllegalArgumentException("dataInicio não pode ser maior que dataFim.");
        }

        if (status != null && dataInicio != null && dataFim != null) {
            return participacaoRepository.gerarRankingPorPeriodoEStatus(
                    organizacaoId, status, dataInicio, dataFim
            );
        }

        if (status != null) {
            return participacaoRepository.gerarRankingPorStatus(
                    organizacaoId, status
            );
        }

        if (dataInicio != null && dataFim != null) {
            return participacaoRepository.gerarRankingPorPeriodo(
                    organizacaoId, dataInicio, dataFim
            );
        }

        return participacaoRepository.gerarRanking(organizacaoId);
    }

    private void validarRegras(Missao missao, Aventureiro aventureiro) {

        if (!missao.getOrganizacao().getId()
                .equals(aventureiro.getOrganizacao().getId())) {

            throw new IllegalStateException(
                    "Aventureiro e missão devem pertencer à mesma organização."
            );
        }

        if (!aventureiro.getAtivo()) {
            throw new IllegalStateException("Aventureiro inativo não pode participar.");
        }

        if (missao.getStatus() != StatusMissao.PLANEJADA) {
            throw new IllegalStateException(
                    "Só é possível adicionar participantes em missões planejadas."
            );
        }
    }
}