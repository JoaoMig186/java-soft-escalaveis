package com.tp1_spring_boot.registro_oficial_guilda.domain.entity;

import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.ClasseAventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.EspecieCompanheiro;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "aventureiros")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Aventureiro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ClasseAventureiro classe;

    @Column(nullable = false)
    private Integer nivel;

    @Column(nullable = false)
    private boolean ativo;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "nome", column = @Column(name = "companheiro_nome")),
            @AttributeOverride(name = "especie", column = @Column(name = "companheiro_especie")),
            @AttributeOverride(name = "lealdade", column = @Column(name = "companheiro_lealdade"))
    })
    private Companheiro companheiro;

    public static Aventureiro criar(
            String nome,
            ClasseAventureiro classe,
            Integer nivel
    ) {

        validarNome(nome);
        validarNivel(nivel);

        Aventureiro aventureiro = new Aventureiro();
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

    public void definirCompanheiro(
            String nome,
            EspecieCompanheiro especie,
            Integer lealdade
    ) {

        garantirQueEstaAtivo();

        this.companheiro = new Companheiro(nome, especie, lealdade);
    }

    public void removerCompanheiro() {
        this.companheiro = null;
    }

    private void garantirQueEstaAtivo() {
        if (!this.ativo) {
            throw new IllegalStateException(
                    "Aventureiro inativo não pode ser alterado."
            );
        }
    }

    private static void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome é obrigatório.");
        }
    }

    private static void validarNivel(Integer nivel) {
        if (nivel == null || nivel < 1) {
            throw new IllegalArgumentException("Nível deve ser >= 1.");
        }
    }

}
