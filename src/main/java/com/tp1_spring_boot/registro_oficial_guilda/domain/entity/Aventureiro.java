package com.tp1_spring_boot.registro_oficial_guilda.domain.entity;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Organizacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Usuario;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.ClasseAventureiro;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "aventureiro", schema = "operacoes")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Aventureiro {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "aventureiro_id_seq")
    @SequenceGenerator(
            name = "aventureiro_id_seq",
            sequenceName = "operacoes.aventureiro_id_seq",
            allocationSize = 1
    )
    @Column(name = "id")
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "organizacao_id")
    private Organizacao organizacao;

    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_cadastro_id")
    private Usuario usuario;

    @NotNull
    @Column(nullable = false, length = 120)
    @Size(max = 120)
    private String nome;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClasseAventureiro classe;

    @NotNull
    @Column(nullable = false)
    private Integer nivel;

    @NotNull
    @Column(nullable = false)
    private Boolean ativo;

    @OneToOne(mappedBy = "aventureiro", cascade = CascadeType.ALL, orphanRemoval = true)
    private Companheiro companheiro;

    @NotNull
    @Column(name="data_criacao", nullable = false)
    private LocalDateTime createdAt;

    @NotNull
    @Column(name="data_atualizacao", nullable = false)
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "aventureiro", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Participacao> participacoes = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public static Aventureiro criar(
            Organizacao organizacao,
            Usuario usuario,
            String nome,
            ClasseAventureiro classe,
            Integer nivel
    ) {
        validarNome(nome);
        validarNivel(nivel);

        Aventureiro aventureiro = new Aventureiro();
        aventureiro.organizacao = organizacao;
        aventureiro.usuario = usuario;
        aventureiro.nome = nome;
        aventureiro.classe = classe;
        aventureiro.nivel = nivel;
        aventureiro.ativo = true;

        return aventureiro;
    }

    public void atualizarDados(
            String nome,
            ClasseAventureiro classe,
            Integer nivel
    ) {

        garantirQueEstaAtivo();

        validarNome(nome);
        validarNivel(nivel);

        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
    }

    public void encerrar() {
        if (!this.ativo) {
            throw new IllegalStateException("Aventureiro já está inativo.");
        }

        this.ativo = false;
    }

    public void recrutar() {
        if (this.ativo) {
            throw new IllegalStateException("Aventureiro já está ativo.");
        }

        this.ativo = true;
    }

    public void definirCompanheiro(Companheiro companheiro) {
        garantirQueEstaAtivo();
        garantirApenasUmCompanheiro();
        this.companheiro = companheiro;
        companheiro.setAventureiro(this);
    }

    public void removerCompanheiro() {
        this.companheiro = null;
    }

    public void adicionarParticipacao(Participacao p) {
        this.participacoes.add(p);
    }

    private void garantirQueEstaAtivo() {
        if (!this.ativo) {
            throw new IllegalStateException(
                    "Aventureiro inativo não pode ser alterado."
            );
        }
    }

    private void garantirApenasUmCompanheiro() {
        if (this.companheiro != null) {
            throw new IllegalStateException("Aventureiro já possui companheiro.");
        }
    }

    private static void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }

        if (nome.length() > 120) {
            throw new IllegalArgumentException("Nome deve ter no máximo 120 caracteres.");
        }
    }

    private static void validarNivel(Integer nivel) {
        if (nivel == null || nivel < 1) {
            throw new IllegalArgumentException("Nível deve ser >= 1.");
        }
    }
}
