package com.tp1_spring_boot.registro_oficial_guilda.dto.response.participacao;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.PapelMissao;

import java.math.BigDecimal;

public record ParticipanteMissaoResponse(
        Long aventureiroId,
        String nomeAventureiro,
        PapelMissao papel,
        BigDecimal recompensa,
        Boolean destaque

) {
}