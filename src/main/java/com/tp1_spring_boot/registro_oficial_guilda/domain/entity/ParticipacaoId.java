package com.tp1_spring_boot.registro_oficial_guilda.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Embeddable
@Getter
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class ParticipacaoId implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Column(name = "missao_id", nullable = false)
    private Long missaoId;

    @Column(name = "aventureiro_id", nullable = false)
    private Long aventureiroId;
}