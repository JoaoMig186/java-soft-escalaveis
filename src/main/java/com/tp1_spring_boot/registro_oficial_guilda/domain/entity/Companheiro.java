package com.tp1_spring_boot.registro_oficial_guilda.domain.entity;

import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.EspecieCompanheiro;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.util.Objects;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Companheiro {

    @Column(nullable = false)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EspecieCompanheiro especie;

    @Column(nullable = false)
    private Integer lealdade;

    public Companheiro(
            String nome,
            EspecieCompanheiro especie,
            Integer lealdade
    ) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do companheiro é obrigatório.");
        }

        if (lealdade == null || lealdade < 0 || lealdade > 100) {
            throw new IllegalArgumentException(
                    "Lealdade deve estar entre 0 e 100."
            );
        }

        this.nome = nome;
        this.especie = Objects.requireNonNull(especie);
        this.lealdade = lealdade;
    }
}
