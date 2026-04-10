package com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.NivelPerigo;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;

import java.time.LocalDateTime;

public record UltimaMissaoResponse(
        Long id,
        String titulo,
        NivelPerigo nivelPerigo,
        StatusMissao status,
        LocalDateTime dataRegistroParticipacao
) {
}
