package com.tp1_spring_boot.registro_oficial_guilda.dto.response;

import java.math.BigDecimal;

public record RankingParticipacaoResponse(
        Long aventureiroId,
        String nomeAventureiro,
        Long totalParticipacoes,
        BigDecimal somaRecompensas,
        Long quantidadeDestaques
) {
}
