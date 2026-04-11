package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.elasticsearch.gateway;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch._types.query_dsl.Query;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.ProdutoDocument;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class ProdutoElasticSearchGateway {

    private static final String INDEX_NAME = "guilda_loja";

    private final ElasticsearchClient client;

    public SearchResponse<ProdutoDocument> search(Query query) throws IOException {
        return client.search(s -> s
                        .index(INDEX_NAME)
                        .query(query),
                ProdutoDocument.class
        );
    }

    public SearchResponse<Void> agregarQuantidadePorCampo(String campo, String aggregation) throws IOException {
        return client.search(s -> s
                        .index(INDEX_NAME)
                        .size(0)
                        .aggregations(aggregation, a -> a
                                .terms(t -> t
                                        .field(campo)
                                        .size(100)
                                )
                        ),
                Void.class
        );
    }

    public SearchResponse<Void> agregarPrecoMedio() throws IOException {
        return client.search(s -> s
                        .index(INDEX_NAME)
                        .size(0)
                        .aggregations("preco_medio", a -> a
                                .avg(avg -> avg.field("preco"))
                        ),
                Void.class
        );
    }

    public SearchResponse<Void> agregarPorFaixasDePreco() throws IOException {
        return client.search(s -> s
                        .index(INDEX_NAME)
                        .size(0)
                        .aggregations("faixas_preco", a -> a
                                .range(r -> r
                                        .field("preco")
                                        .ranges(range -> range.key("Abaixo de 100").to(100.0))
                                        .ranges(range -> range.key("De 100 a 300").from(100.0).to(300.0))
                                        .ranges(range -> range.key("De 300 a 700").from(300.0).to(700.0))
                                        .ranges(range -> range.key("Acima de 700").from(700.0))
                                )
                        ),
                Void.class
        );
    }
}
