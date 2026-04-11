package com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "permissions", schema = "audit")
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String descricao;

    protected Permission() {}

    public Permission(String code, String descricao) {
        this.code = code;
        this.descricao = descricao;
    }
}
