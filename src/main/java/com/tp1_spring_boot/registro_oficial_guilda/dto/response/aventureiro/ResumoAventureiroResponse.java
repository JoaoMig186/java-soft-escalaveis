package com.tp1_spring_boot.registro_oficial_guilda.dto.response.aventureiro;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.ClasseAventureiro;

public record ResumoAventureiroResponse(

        Long id,
        String nome,
        ClasseAventureiro classe,
        Integer nivel,
        Boolean ativo

) {}