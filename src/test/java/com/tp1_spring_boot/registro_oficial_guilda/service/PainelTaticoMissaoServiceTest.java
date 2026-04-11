package com.tp1_spring_boot.registro_oficial_guilda.service;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.PainelTaticoMissaoService;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.PainelTaticoMissao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.NivelPerigo;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.TopMissoesResponse;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.PainelTaticoMissaoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PainelTaticoMissaoServiceTest {

    @Mock
    private PainelTaticoMissaoRepository repository;

    @InjectMocks
    private PainelTaticoMissaoService service;

    @Test
    @DisplayName("Deve buscar top 10 missões considerando uma data fixa")
    void deveBuscarTopMissoesComDataFixa() {
        LocalDateTime hoje = LocalDateTime.of(2026, 4, 10, 14, 0, 0);
        LocalDateTime diasLimite = hoje.minusDays(15);

        PainelTaticoMissao missao = mock(PainelTaticoMissao.class);
        when(missao.getMissaoId()).thenReturn(1L);
        when(missao.getTitulo()).thenReturn("Recuperar artefato");
        when(missao.getStatus()).thenReturn(StatusMissao.PLANEJADA);
        when(missao.getNivelPerigo()).thenReturn(NivelPerigo.ALTO);
        when(missao.getOrganizacaoId()).thenReturn(100L);
        when(missao.getTotalParticipantes()).thenReturn(4L);
        when(missao.getNivelMedioEquipe()).thenReturn(new BigDecimal("8.50"));
        when(missao.getTotalRecompensa()).thenReturn(new BigDecimal("1500.00"));
        when(missao.getTotalMvps()).thenReturn(2L);
        when(missao.getParticipantesComCompanheiros()).thenReturn(1L);
        when(missao.getUltimaAtualizacao()).thenReturn(LocalDateTime.of(2026, 4, 8, 10, 0, 0));
        when(missao.getIndiceProntidao()).thenReturn(new BigDecimal("95.70"));

        when(repository.findTop10ByUltimaAtualizacaoBetweenOrderByIndiceProntidaoDesc(diasLimite, hoje))
                .thenReturn(List.of(missao));

        List<TopMissoesResponse> resultado = service.buscarTopMissoesPorData(hoje);

        assertEquals(1, resultado.size());
        assertEquals(1L, resultado.get(0).missaoId());
        assertEquals("Recuperar artefato", resultado.get(0).titulo());

        verify(repository).findTop10ByUltimaAtualizacaoBetweenOrderByIndiceProntidaoDesc(diasLimite, hoje);
    }
}