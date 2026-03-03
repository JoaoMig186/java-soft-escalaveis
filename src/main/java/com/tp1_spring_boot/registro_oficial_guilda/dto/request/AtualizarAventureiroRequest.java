package com.tp1_spring_boot.registro_oficial_guilda.dto.request;

import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.ClasseAventureiro;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AtualizarAventureiroRequest(

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotNull(message = "Classe é obrigatória")
        ClasseAventureiro classe,

        @NotNull(message = "Nível é obrigatório")
        @Min(value = 1, message = "Nível deve ser >= 1")
        Integer nivel

) {}
