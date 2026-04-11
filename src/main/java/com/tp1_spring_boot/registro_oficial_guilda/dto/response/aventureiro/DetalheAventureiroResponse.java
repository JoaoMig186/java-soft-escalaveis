package com.tp1_spring_boot.registro_oficial_guilda.dto.response.aventureiro;


import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.ClasseAventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.UltimaMissaoResponse;

public record DetalheAventureiroResponse(

        Long id,
        String nome,
        ClasseAventureiro classe,
        Integer nivel,
        Boolean ativo,
        CompanheiroResponse companheiro,
        Long quantidadeParticipacoes,
        UltimaMissaoResponse ultimaMissao
) {}
