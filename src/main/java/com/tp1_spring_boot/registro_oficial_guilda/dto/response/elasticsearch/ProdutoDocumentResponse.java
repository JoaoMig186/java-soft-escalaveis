package com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch;

public record ProdutoDocumentResponse(
        String nome,
        String descricao,
        String categoria,
        String raridade,
        Float preco
) {
}
