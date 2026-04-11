package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.elasticsearch.query;

import co.elastic.clients.elasticsearch._types.FieldValue;
import co.elastic.clients.elasticsearch._types.query_dsl.*;
import org.springframework.stereotype.Component;

@Component
public class ProdutoElasticQueryFactory {

    public Query buscaPorTermo(String termo) {
        return MultiMatchQuery.of(mm -> mm
                .fields("nome", "descricao", "categoria", "raridade")
                .query(termo)
        )._toQuery();
    }

    public Query buscaPorNome(String nome) {
        return MatchQuery.of(mm -> mm
                .field("nome")
                .query(nome)
        )._toQuery();
    }

    public Query buscaPorDescricao(String desc) {
        return MatchQuery.of(mm -> mm
                .field("descricao")
                .query(desc)
        )._toQuery();
    }

    public Query buscarPorFraseExata(String frase) {
        return MatchPhraseQuery.of(mm -> mm
                .field("descricao")
                .query(frase)
        )._toQuery();
    }

    public Query buscarFuzzy(String nome) {
        return FuzzyQuery.of(mm -> mm
                .field("nome")
                .value(nome)
                .fuzziness("AUTO")
        )._toQuery();
    }

    public Query buscaPorRaridade(String raridade) {
        return TermQuery.of(t -> t
                .field("raridade")
                .value(FieldValue.of(raridade))
        )._toQuery();
    }

    public Query buscaPorCategoria(String categoria) {
        return TermQuery.of(t -> t
                .field("categoria")
                .value(FieldValue.of(categoria))
        )._toQuery();
    }

    public Query buscaPorDescricaoECategoria(String descricao, String categoria) {
        return Query.of(q -> q
                .bool(b -> b
                        .must(buscaPorDescricao(descricao))
                        .filter(buscaPorCategoria(categoria))
                )
        );
    }

    public Query buscaPorFaixaDePreco(double min, double max) {
        if (min > max) {
            throw new IllegalArgumentException("O valor mínimo não pode ser maior que o máximo.");
        }

        return Query.of(q -> q
                .range(r -> r
                        .number(n -> n
                                .field("preco")
                                .gte(min)
                                .lte(max)
                        )
                )
        );
    }

    public Query buscaAvancada(String categoria, String raridade, Double min, Double max) {
        return Query.of(q -> q
                .bool(b -> {
                    if (categoria != null && !categoria.isBlank()) {
                        b.filter(buscaPorCategoria(categoria));
                    }

                    if (raridade != null && !raridade.isBlank()) {
                        b.filter(buscaPorRaridade(raridade));
                    }

                    if (min != null && max != null) {
                        b.filter(buscaPorFaixaDePreco(min, max));
                    } else if (min != null) {
                        b.filter(
                                RangeQuery.of(r -> r
                                        .number(n -> n
                                                .field("preco")
                                                .gte(min)
                                        )
                                )._toQuery()
                        );
                    } else if (max != null) {
                        b.filter(
                                RangeQuery.of(r -> r
                                        .number(n -> n
                                                .field("preco")
                                                .lte(max)
                                        )
                                )._toQuery()
                        );
                    }
                    return b;
                })
        );
    }


}
