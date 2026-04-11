package com.tp1_spring_boot.registro_oficial_guilda.repository;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.ParticipacaoService;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Participacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.RankingParticipacaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.MissaoRepository;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.ParticipacaoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class ParticipacaoConsultaTest {

    @Autowired
    private ParticipacaoService participacaoService;

    @Autowired
    private ParticipacaoRepository participacaoRepository;

    @Autowired
    private MissaoRepository missaoRepository;

    @Test
    @DisplayName("Deve retornar a ultima participacao do aventureiro corretamente")
    void deveRetornarUltimaParticipacaoAventureiro() {
        Optional<Participacao> resultado = participacaoRepository.findFirstByAventureiro_IdOrderByDataRegistroDesc(1L);
        assertThat(resultado).isNotNull();
        assertThat(resultado).isNotEmpty();
    }

    @Test
    @DisplayName("Deve retornar ranking por período com missões concluídas")
    void deveRetornarRankingPorPeriodoComMissoesConcluidas() {

        Long organizacaoId = 2L;
        LocalDateTime dataInicio = LocalDateTime.of(2026, 4, 1, 0, 0);
        LocalDateTime dataFim = LocalDateTime.of(2026, 4, 30, 23, 59, 59);

        List<RankingParticipacaoResponse> resultado = participacaoService.gerarRankingParticipacao(
                organizacaoId,
                StatusMissao.CONCLUIDA,
                dataInicio,
                dataFim
        );

        assertThat(resultado).isNotNull();
        assertThat(resultado).isNotEmpty();

        resultado.forEach(item -> {
            assertThat(item.aventureiroId()).isNotNull();
            assertThat(item.nomeAventureiro()).isNotBlank();
            assertThat(item.totalParticipacoes()).isGreaterThanOrEqualTo(0L);
            assertThat(item.somaRecompensas()).isNotNull();
            assertThat(item.quantidadeDestaques()).isGreaterThanOrEqualTo(0L);
        });

        for (int i = 0; i < resultado.size() - 1; i++) {
            assertThat(resultado.get(i).totalParticipacoes())
                    .isGreaterThanOrEqualTo(resultado.get(i + 1).totalParticipacoes());
        }
    }
}