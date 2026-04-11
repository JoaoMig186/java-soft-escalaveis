package com.tp1_spring_boot.registro_oficial_guilda.domain.entity;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.EspecieCompanheiro;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

@Entity
@Table(name = "companheiro", schema = "operacoes")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Companheiro {

    @Id
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "aventureiro_id")
    private Aventureiro aventureiro;

    @Column(nullable = false, length = 120)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EspecieCompanheiro especie;

    @Column(name= "indice_lealdade", nullable = false)
    @Min(0)
    @Max(100)
    private Integer lealdade;

    public Companheiro(
            String nome,
            EspecieCompanheiro especie,
            Integer lealdade
    ) {
        validar(nome, especie, lealdade);

        this.nome = nome;
        this.especie = especie;
        this.lealdade = lealdade;
    }

    public void setAventureiro(Aventureiro aventureiro) {
        this.aventureiro = aventureiro;
    }

    public static Companheiro criar(
            String nome,
            EspecieCompanheiro especie,
            Integer lealdade
    ) {
        return new Companheiro(nome, especie, lealdade);
    }

    private void validar(
            String nome,
            EspecieCompanheiro especie,
            Integer lealdade
    ) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do companheiro é obrigatório.");
        }

        if (nome.length() > 120) {
            throw new IllegalArgumentException("Nome deve ter no máximo 120 caracteres.");
        }

        if (especie == null) {
            throw new IllegalArgumentException("Espécie é obrigatória.");
        }

        if (lealdade == null || lealdade < 0 || lealdade > 100) {
            throw new IllegalArgumentException("Lealdade deve estar entre 0 e 100.");
        }
    }
}
