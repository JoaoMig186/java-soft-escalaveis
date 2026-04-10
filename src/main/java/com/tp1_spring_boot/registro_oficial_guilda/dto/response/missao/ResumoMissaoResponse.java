package com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.NivelPerigo;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;

import java.time.LocalDateTime;

public record ResumoMissaoResponse(
        Long id,
        Long organizacaoId,
        String titulo,
        NivelPerigo nivelPerigo,
        StatusMissao status,
        LocalDateTime createdAt,
        LocalDateTime dataInicio,
        LocalDateTime dataFim
) {
}
