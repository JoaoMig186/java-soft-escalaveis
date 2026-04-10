package com.tp1_spring_boot.registro_oficial_guilda.dto.request;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.NivelPerigo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CriarMissaoRequest(

        @NotNull
        Long organizacaoId,

        @NotBlank
        @Size(max = 150)
        String titulo,

        @NotNull
        NivelPerigo nivelPerigo
) {}
