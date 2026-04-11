package com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "organizacoes", schema = "audit")
@Getter
public class Organizacao {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private Boolean ativo;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    protected Organizacao() {}

    public Organizacao(String nome, Boolean ativo) {
        this.nome = nome;
        this.ativo = ativo;
        this.createdAt = OffsetDateTime.now();
    }
}