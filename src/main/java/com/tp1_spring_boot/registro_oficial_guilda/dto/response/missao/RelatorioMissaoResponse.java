package com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.NivelPerigo;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;

import java.math.BigDecimal;

public record RelatorioMissaoResponse(
        Long missaoId,
        String titulo,
        StatusMissao status,
        NivelPerigo nivelPerigo,
        Long quantidadeParticipantes,
        BigDecimal totalRecompensas
) {
}
