package com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch;

public record ProdutosAggregationResponse(
        String campoAgregado,
        Long quantidade
) {
}