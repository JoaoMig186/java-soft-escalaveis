package com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.net.InetAddress;
import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
@Table(name = "audit_entries", schema = "audit")
public class AuditEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organizacao_id", nullable = false)
    private Organizacao organizacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "actor_user_id")
    private Usuario actorUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "actor_api_key_id")
    private ApiKey actorApiKey;

    @Column(name= "action", nullable = false, length = 30)
    private String action;

    @Column(name = "entity_schema", nullable = false, length = 60)
    private String entitySchema;

    @Column(name = "entity_name", nullable = false, length = 80)
    private String entityName;

    @Column(name = "occurred_at", nullable = false)
    private OffsetDateTime occurredAt;

    @Column(name = "diff", columnDefinition = "jsonb")
    private String diff;

    @Column(name = "metadata", columnDefinition = "jsonb")
    private String metadata;

    @Column(name = "user_agent", nullable = false)
    private String userAgent;

    @Column(name="success", nullable = false)
    private Boolean success = true;

    @Column(name="ip", nullable = false)
    private InetAddress ip;

    @PrePersist
    public void prePersist() {
        OffsetDateTime now = OffsetDateTime.now();
        this.occurredAt = now;
    }

    protected AuditEntry () {}

    public AuditEntry(Long id, Organizacao organizacao, Usuario actorUser, ApiKey actorApiKey, String action, String entitySchema, String entityName, OffsetDateTime occurredAt, String diff, String metadata, String userAgent, Boolean success, InetAddress ip) {
        this.id = id;
        this.organizacao = organizacao;
        this.actorUser = actorUser;
        this.actorApiKey = actorApiKey;
        this.action = action;
        this.entitySchema = entitySchema;
        this.entityName = entityName;
        this.occurredAt = OffsetDateTime.now();;
        this.diff = diff;
        this.metadata = metadata;
        this.userAgent = userAgent;
        this.success = success;
        this.ip = ip;
    }
}