package com.tp1_spring_boot.registro_oficial_guilda.dto.request;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.ClasseAventureiro;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import jakarta.validation.constraints.*;

public record RegistrarAventureiroRequest(

        @NotNull(message = "Organização é obrigatória")
        Long organizacaoId,

        @NotNull(message = "Usuário é obrigatório")
        Long usuarioId,

        @NotBlank(message = "Nome é obrigatório")
        @Size(min = 3, max = 120, message = "Nome deve ter entre 3 e 120 caracteres")
        String nome,

        @NotNull(message = "Classe é obrigatória")
        ClasseAventureiro classe,

        @NotNull(message = "Nível é obrigatório")
        @Min(value = 1, message = "Nível mínimo é 1")
        @Max(value = 100, message = "Nível máximo é 100")
        Integer nivel
) {}