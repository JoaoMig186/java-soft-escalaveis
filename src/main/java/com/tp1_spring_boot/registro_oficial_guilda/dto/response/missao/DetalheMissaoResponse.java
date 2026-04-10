package com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.NivelPerigo;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.participacao.ParticipanteMissaoResponse;

import java.time.LocalDateTime;
import java.util.List;

public record DetalheMissaoResponse(
        Long id,
        Long organizacaoId,
        String titulo,
        NivelPerigo nivelPerigo,
        StatusMissao status,
        LocalDateTime createdAt,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        List<ParticipanteMissaoResponse> participantes
) {}
