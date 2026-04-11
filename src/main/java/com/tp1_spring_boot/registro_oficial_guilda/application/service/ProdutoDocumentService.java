package com.tp1_spring_boot.registro_oficial_guilda.application.service;

import co.elastic.clients.elasticsearch._types.aggregations.RangeBucket;
import co.elastic.clients.elasticsearch._types.aggregations.StringTermsBucket;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.ProdutoDocument;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch.FaixaPrecoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch.PrecoMedioProdutosResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch.ProdutoDocumentResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.elasticsearch.ProdutosAggregationResponse;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.elasticsearch.gateway.ProdutoElasticSearchGateway;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.elasticsearch.query.ProdutoElasticQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ProdutoDocumentService {

    private final ProdutoElasticSearchGateway gateway;
    private final ProdutoElasticQueryFactory queryFactory;

    public List<ProdutoDocumentResponse> buscarProdutosPorTermo(String termo) throws IOException {
        SearchResponse<ProdutoDocument> response =
                gateway.search(queryFactory.buscaPorTermo(termo));

        return toResponse(response);
    }

    public List<ProdutoDocumentResponse> buscarProdutosPorNome(String termo) throws IOException {
        SearchResponse<ProdutoDocument> response =
                gateway.search(queryFactory.buscaPorNome(termo));

        return toResponse(response);
    }

    public List<ProdutoDocumentResponse> buscarProdutosPorDescricao(String termo) throws IOException {
        SearchResponse<ProdutoDocument> response =
                gateway.search(queryFactory.buscaPorDescricao(termo));

        return toResponse(response);
    }

    public List<ProdutoDocumentResponse> buscarProdutosPorFraseExata(String termo) throws IOException {
        SearchResponse<ProdutoDocument> response =
                gateway.search(queryFactory.buscarPorFraseExata(termo));

        return toResponse(response);
    }

    public List<ProdutoDocumentResponse> buscarProdutosPorFuzzy(String termo) throws IOException {
        SearchResponse<ProdutoDocument> response =
                gateway.search(queryFactory.buscarFuzzy(termo));

        return toResponse(response);
    }

    public List<ProdutoDocumentResponse> buscarProdutosPorDescricaoEcategoria(String termo, String cat) throws IOException {
        SearchResponse<ProdutoDocument> response =
                gateway.search(queryFactory.buscaPorDescricaoECategoria(termo, cat));

        return toResponse(response);
    }

    public List<ProdutoDocumentResponse> buscaPorFaixaDePreco(double min, double max) throws IOException {
        SearchResponse<ProdutoDocument> response =
                gateway.search(queryFactory.buscaPorFaixaDePreco(min, max));

        return toResponse(response);
    }

    public List<ProdutoDocumentResponse> buscarProdutosAvancado(
            String categoria,
            String raridade,
            Double min,
            Double max
    ) throws IOException {
        SearchResponse<ProdutoDocument> response =
                gateway.search(queryFactory.buscaAvancada(categoria, raridade, min, max));

        return toResponse(response);
    }

    public List<ProdutosAggregationResponse> quantidadePorCategoria(String campo, String aggregation) throws IOException {
        SearchResponse<Void> response = gateway.agregarQuantidadePorCampo(campo,aggregation);

        List<StringTermsBucket> buckets = response.aggregations()
                .get("por_categoria")
                .sterms()
                .buckets()
                .array();

        return buckets.stream()
                .map(bucket -> new ProdutosAggregationResponse(
                        bucket.key().stringValue(),
                        bucket.docCount()
                ))
                .toList();
    }

    public List<ProdutosAggregationResponse> quantidadePorRaridade(String campo, String aggregation) throws IOException {
        SearchResponse<Void> response = gateway.agregarQuantidadePorCampo(campo,aggregation);

        List<StringTermsBucket> buckets = response.aggregations()
                .get(aggregation)
                .sterms()
                .buckets()
                .array();

        return buckets.stream()
                .map(bucket -> new ProdutosAggregationResponse(
                        bucket.key().stringValue(),
                        bucket.docCount()
                ))
                .toList();
    }

    public PrecoMedioProdutosResponse precoMedioProdutos() throws IOException {
        SearchResponse<Void> response = gateway.agregarPrecoMedio();

        Double valor = response.aggregations()
                .get("preco_medio")
                .avg()
                .value();

        return new PrecoMedioProdutosResponse(valor);
    }

    public List<FaixaPrecoResponse> agruparPorFaixasDePreco() throws IOException {
        SearchResponse<Void> response = gateway.agregarPorFaixasDePreco();

        List<RangeBucket> buckets = response.aggregations()
                .get("faixas_preco")
                .range()
                .buckets()
                .array();

        return buckets.stream()
                .map(bucket -> new FaixaPrecoResponse(bucket.key(), bucket.docCount()))
                .toList();
    }

    private List<ProdutoDocumentResponse> toResponse(SearchResponse<ProdutoDocument> response) {
        return response.hits().hits().stream()
                .map(hit -> hit.source())
                .filter(Objects::nonNull)
                .map(p -> new ProdutoDocumentResponse(
                        p.getNome(),
                        p.getDescricao(),
                        p.getCategoria(),
                        p.getRaridade(),
                        p.getPreco()
                ))
                .toList();
    }
}
