package com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.NivelPerigo;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TopMissoesResponse(
        Long missaoId,
        String titulo,
        StatusMissao status,
        NivelPerigo nivelPerigo,
        Long organizacaoId,
        Long totalParticipantes,
        BigDecimal nivelMedioEquipe,
        BigDecimal totalRecompensa,
        Long totalMvps,
        Long participantesComCompanheiros,
        LocalDateTime ultimaAtualizacao,
        BigDecimal indiceProntidao
) {
}
