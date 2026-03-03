package com.tp1_spring_boot.registro_oficial_guilda.dto.response;


import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.ClasseAventureiro;

public record DetalheAventureiroResponse(

        Long id,
        String nome,
        ClasseAventureiro classe,
        Integer nivel,
        Boolean ativo,
        CompanheiroResponse companheiro

) {}
