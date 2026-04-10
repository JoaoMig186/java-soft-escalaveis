package com.tp1_spring_boot.registro_oficial_guilda.dto.request;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.PapelMissao;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CriarParticipacaoRequest(

        @NotNull
        Long missaoId,

        @NotNull
        Long aventureiroId,

        @NotNull
        PapelMissao papel,

        @DecimalMin(value = "0.0", inclusive = true)
        BigDecimal recompensa,

        @NotNull
        Boolean destaque
) {
}
