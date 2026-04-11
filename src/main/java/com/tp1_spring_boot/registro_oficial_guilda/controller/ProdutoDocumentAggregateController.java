package com.tp1_spring_boot.registro_oficial_guilda.controller;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.ProdutoDocumentService;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch.FaixaPrecoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch.PrecoMedioProdutosResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch.ProdutosAggregationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/produtos")
@RequiredArgsConstructor
public class ProdutoDocumentAggregateController {

    private final ProdutoDocumentService produtoDocumentService;

    @GetMapping("/agregacoes/por-categoria")
    public List<ProdutosAggregationResponse> quantidadePorCategoria() throws IOException {
        return produtoDocumentService.quantidadePorCategoria("categoria", "por_categoria");
    }

    @GetMapping("/agregacoes/por-raridade")
    public List<ProdutosAggregationResponse> quantidadePorRaridade() throws IOException {
        return produtoDocumentService.quantidadePorRaridade("raridade", "por_raridade");
    }

    @GetMapping("/agregacoes/preco-medio")
    public PrecoMedioProdutosResponse precoMedio() throws IOException {
        return produtoDocumentService.precoMedioProdutos();
    }

    @GetMapping("/agregacoes/faixas-preco")
    public List<FaixaPrecoResponse> agruparPorFaixasDePreco() throws IOException {
        return produtoDocumentService.agruparPorFaixasDePreco();
    }
}
