package com.tp1_spring_boot.registro_oficial_guilda.domain.entity;

import lombok.Getter;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.*;

@Document(indexName = "guilda_loja", createIndex = false)
@Getter
@ToString
public class ProdutoDocument {
    @Id
    private String id;

    @Field(type = FieldType.Text, analyzer = "autocomplete_index", searchAnalyzer = "autocomplete_search")
    private String nome;

    @Field(name = "descricao", type = FieldType.Text, analyzer = "portuguese_custom")
    private String descricao;

    @Field(name = "categoria", type = FieldType.Keyword)
    private String categoria;

    @Field(name = "raridade", type = FieldType.Keyword)
    private String raridade;

    @Field(name = "preco", type = FieldType.Float)
    private float preco;

}