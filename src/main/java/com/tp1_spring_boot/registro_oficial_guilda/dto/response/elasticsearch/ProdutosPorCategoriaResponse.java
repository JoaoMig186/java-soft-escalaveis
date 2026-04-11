package com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch;

public record ProdutosPorCategoriaResponse(
        String categoria,
        Long quantidade
) {
}