package com.tp1_spring_boot.registro_oficial_guilda.dto.response.aventureiro;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.EspecieCompanheiro;

public record CompanheiroResponse(

        String nome,
        EspecieCompanheiro especie,
        Integer lealdade

        ) {}
