package com.tp1_spring_boot.registro_oficial_guilda.dto.request;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.EspecieCompanheiro;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CompanheiroRequest(

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotNull(message = "Espécie é obrigatória")
        EspecieCompanheiro especie,

        @NotNull(message = "Lealdade é obrigatória")
        @Min(value = 0, message = "Lealdade mínima é 0")
        @Max(value = 100, message = "Lealdade máxima é 100")
        Integer lealdade

) {}
