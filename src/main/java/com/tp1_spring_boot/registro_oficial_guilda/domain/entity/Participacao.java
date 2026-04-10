package com.tp1_spring_boot.registro_oficial_guilda.domain.entity;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.PapelMissao;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "participacoes",
        schema = "aventura",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"missao_id", "aventureiro_id"})
        }
)
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Participacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "missao_id")
    @NotNull
    private Missao missao;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "aventureiro_id")
    @NotNull
    private Aventureiro aventureiro;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @NotNull
    private PapelMissao papel;

    @Column(name = "recompensa")
    @DecimalMin(value = "0.0", inclusive = true)
    private BigDecimal recompensa;

    @Column(nullable = false)
    @NotNull
    private Boolean destaque;

    @Column(name = "data_registro", nullable = false, updatable = false)
    @NotNull
    private LocalDateTime dataRegistro;

    @PrePersist
    public void prePersist() {
        this.dataRegistro = LocalDateTime.now();
    }

    public static Participacao criar(
            Missao missao,
            Aventureiro aventureiro,
            PapelMissao papel,
            BigDecimal recompensa,
            Boolean destaque
    ) {
        validar(missao, aventureiro, papel, recompensa, destaque);

        Participacao p = new Participacao();
        p.missao = missao;
        p.aventureiro = aventureiro;
        p.papel = papel;
        p.recompensa = recompensa;
        p.destaque = destaque;

        return p;
    }

    private static void validar(
            Missao missao,
            Aventureiro aventureiro,
            PapelMissao papel,
            BigDecimal recompensa,
            Boolean destaque
    ) {
        if (missao == null) {
            throw new IllegalArgumentException("Missão é obrigatória.");
        }

        if (aventureiro == null) {
            throw new IllegalArgumentException("Aventureiro é obrigatório.");
        }

        if (papel == null) {
            throw new IllegalArgumentException("Papel é obrigatório.");
        }

        if (destaque == null) {
            throw new IllegalArgumentException("Destaque é obrigatório.");
        }

        if (recompensa != null && recompensa.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Recompensa não pode ser negativa.");
        }
    }
}
