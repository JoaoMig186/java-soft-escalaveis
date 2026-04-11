package com.tp1_spring_boot.registro_oficial_guilda.domain.entity;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Organizacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.NivelPerigo;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "missao", schema = "operacoes")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Missao {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "missao_id_seq")
    @SequenceGenerator(
            name = "missao_id_seq",
            sequenceName = "operacoes.missao_id_seq",
            allocationSize = 1
    )
    @Column(name = "id")

    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "organizacao_id")
    private Organizacao organizacao;

    @Column(nullable = false, length = 150)
    @Size(max = 150)
    private String titulo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NivelPerigo nivelPerigo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusMissao status;

    @Column(name="data_criacao", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;

    @OneToMany(mappedBy = "missao", fetch = FetchType.LAZY)
    private List<Participacao> participacoes = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }

    public static Missao criar(
            Organizacao organizacao,
            String titulo,
            NivelPerigo nivelPerigo
    ) {
        validarTitulo(titulo);

        Missao missao = new Missao();
        missao.organizacao = organizacao;
        missao.titulo = titulo;
        missao.nivelPerigo = Objects.requireNonNull(nivelPerigo);
        missao.status = StatusMissao.PLANEJADA;

        return missao;
    }

    public void iniciar() {
        if (this.status != StatusMissao.PLANEJADA) {
            throw new IllegalStateException("Missão só pode ser iniciada se estiver planejada.");
        }

        this.status = StatusMissao.EM_ANDAMENTO;
        this.dataInicio = LocalDateTime.now();
    }

    public void concluir() {
        if (this.status != StatusMissao.EM_ANDAMENTO) {
            throw new IllegalStateException("Missão só pode ser concluída se estiver em andamento.");
        }

        this.status = StatusMissao.CONCLUIDA;
        this.dataFim = LocalDateTime.now();
    }

    public void cancelar() {
        if (this.status == StatusMissao.CONCLUIDA) {
            throw new IllegalStateException("Missão concluída não pode ser cancelada.");
        }

        this.status = StatusMissao.CANCELADA;
        this.dataFim = LocalDateTime.now();
    }

    public void adicionarParticipacao(Participacao p) {
        this.participacoes.add(p);
    }

    private static void validarTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título é obrigatório.");
        }

        if (titulo.length() > 150) {
            throw new IllegalArgumentException("Título deve ter no máximo 150 caracteres.");
        }
    }
}
