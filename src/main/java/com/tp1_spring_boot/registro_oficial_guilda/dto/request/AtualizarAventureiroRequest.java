package com.tp1_spring_boot.registro_oficial_guilda.dto.request;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.ClasseAventureiro;
import jakarta.validation.constraints.*;

public record AtualizarAventureiroRequest(

        @NotBlank(message = "Nome é obrigatório")
        @Size(max = 120, message = "Nome deve ter no máximo 120 caracteres")
        String nome,

        @NotNull(message = "Classe é obrigatória")
        ClasseAventureiro classe,

        @NotNull(message = "Nível é obrigatório")
        @Min(value = 1, message = "Nível deve ser >= 1")
        @Max(value = 100, message = "Nível máximo é 100")
        Integer nivel

) {}
