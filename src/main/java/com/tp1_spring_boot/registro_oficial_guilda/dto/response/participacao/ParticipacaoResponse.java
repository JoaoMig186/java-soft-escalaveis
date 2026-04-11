package com.tp1_spring_boot.registro_oficial_guilda.dto.response.participacao;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.PapelMissao;

import java.math.BigDecimal;

public record ParticipacaoResponse(
        Long id,
        Long missaoId,
        Long aventureiroId,
        PapelMissao papel,
        BigDecimal recompensa,
        Boolean destaque
) {
}
