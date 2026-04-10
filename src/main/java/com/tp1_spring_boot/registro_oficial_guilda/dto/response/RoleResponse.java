package com.tp1_spring_boot.registro_oficial_guilda.dto.response;

import java.util.Set;

public record RoleResponse(
        Long id,
        String nome,
        Set<String> permissions
) {}
