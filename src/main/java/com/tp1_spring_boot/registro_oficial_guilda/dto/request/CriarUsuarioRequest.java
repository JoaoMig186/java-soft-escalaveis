package com.tp1_spring_boot.registro_oficial_guilda.dto.request;

import java.util.Set;

public record CriarUsuarioRequest(
        Long organizacaoId,
        String nome,
        String email,
        String senha,
        String status,
        Set<Long> rolesIds
) {}
