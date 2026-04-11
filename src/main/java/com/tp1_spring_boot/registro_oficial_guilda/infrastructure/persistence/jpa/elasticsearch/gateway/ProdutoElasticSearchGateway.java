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

    public SearchResponse<Void> agregarQuantidadePorCategoria() throws IOException {
        return client.search(s -> s
                        .index(INDEX_NAME)
                        .size(0)
                        .aggregations("por_categoria", a -> a
                                .terms(t -> t
                                        .field("categoria")
                                        .size(100)
                                )
                        ),
                Void.class
        );
    }
}
