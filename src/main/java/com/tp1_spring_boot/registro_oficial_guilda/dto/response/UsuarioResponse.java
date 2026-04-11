package com.tp1_spring_boot.registro_oficial_guilda.dto.response;

import java.util.Set;

public record UsuarioResponse(
        Long id,
        String nome,
        String email,
        String status,
        Set<String> roles
) {}
