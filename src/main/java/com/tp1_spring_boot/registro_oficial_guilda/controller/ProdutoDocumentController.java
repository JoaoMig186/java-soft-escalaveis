package com.tp1_spring_boot.registro_oficial_guilda.controller;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.ProdutoDocumentService;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch.ProdutoDocumentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping(value = "/produtos")
@RequiredArgsConstructor
public class ProdutoDocumentController {

    private final ProdutoDocumentService produtoDocumentService;

    @GetMapping("/busca/multicampos")
    public List<ProdutoDocumentResponse> buscar(@RequestParam String termo) throws IOException {
        return produtoDocumentService.buscarProdutosPorTermo(termo);
    }

    @GetMapping("/busca/nome")
    public List<ProdutoDocumentResponse> buscarPorNome(@RequestParam String termo) throws IOException {
        return produtoDocumentService.buscarProdutosPorNome(termo);
    }

    @GetMapping("/busca/descricao")
    public List<ProdutoDocumentResponse> buscarPorDescricao(@RequestParam String termo) throws IOException {
        return produtoDocumentService.buscarProdutosPorDescricao(termo);
    }

    @GetMapping("/busca/frase")
    public List<ProdutoDocumentResponse> buscarPorFraseExata(@RequestParam String termo) throws IOException {
        return produtoDocumentService.buscarProdutosPorFraseExata(termo);
    }

    @GetMapping("/busca/fuzzy")
    public List<ProdutoDocumentResponse> buscarFuzzy(@RequestParam String termo) throws IOException {
        return produtoDocumentService.buscarProdutosPorFuzzy(termo);
    }

    @GetMapping("/busca/fillter")
    public List<ProdutoDocumentResponse> buscarDescricaoCategoria(@RequestParam String termo, @RequestParam String cat) throws IOException {
        return produtoDocumentService.buscarProdutosPorDescricaoEcategoria(termo, cat);
    }

    @GetMapping("/busca/faixa-preco")
    public List <ProdutoDocumentResponse> buscarFaixaPreco(@RequestParam double min, @RequestParam double max) throws IOException {
        return produtoDocumentService.buscaPorFaixaDePreco(min, max);
    }

    @GetMapping("/busca/avancada")
    public List<ProdutoDocumentResponse> buscaAvancada(
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String raridade,
            @RequestParam(required = false) Double min,
            @RequestParam(required = false) Double max
    ) throws IOException {
        return produtoDocumentService.buscarProdutosAvancado(categoria, raridade, min, max);
    }

 }
