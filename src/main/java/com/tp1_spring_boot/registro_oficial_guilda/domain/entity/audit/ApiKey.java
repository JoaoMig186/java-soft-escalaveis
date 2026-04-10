package com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "api_keys", schema = "audit")
@Getter
public class ApiKey {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "organizacao_id", nullable = false)
    private Organizacao organizacao;

    @Column(nullable = false)
    private String nome;

    @Column(name = "key_hash", nullable = false, length = 255)
    private String keyHash;

    @Column(nullable = false)
    private Boolean ativo = true;

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "last_used_at", nullable = false)
    private OffsetDateTime lastUsedAt;

    @PrePersist
    public void prePersist() {
        OffsetDateTime now = OffsetDateTime.now();
        this.createdAt = now;
        this.lastUsedAt = now;
    }

    @PreUpdate
    public void preUpdate() {
        this.lastUsedAt = OffsetDateTime.now();
    }

    protected ApiKey() {}

    public ApiKey(Long id, Organizacao organizacao, String nome, String keyHash, Boolean ativo) {
        this.id = id;
        this.organizacao = organizacao;
        this.nome = nome;
        this.keyHash = keyHash;
        this.ativo = ativo;
        this.createdAt =  OffsetDateTime.now();
    }
}
