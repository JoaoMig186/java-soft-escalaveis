package com.tp1_spring_boot.registro_oficial_guilda.repository.specification;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.ClasseAventureiro;
import org.springframework.data.jpa.domain.Specification;

public class AventureiroSpecification {

    public static Specification<Aventureiro> porOrganizacaoId(Long organizacaoId) {
        return (root, query, criteriaBuilder) -> {
            if (organizacaoId == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(root.get("organizacao").get("id"), organizacaoId);
        };
    }

    public static Specification<Aventureiro> porClasse(ClasseAventureiro classe) {
        return (root, query, criteriaBuilder) -> {
            if (classe == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(root.get("classe"), classe);
        };
    }

    public static Specification<Aventureiro> porAtivo(Boolean ativo) {
        return (root, query, criteriaBuilder) -> {
            if (ativo == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(root.get("ativo"), ativo);
        };
    }

    public static Specification<Aventureiro> porNivelMinimo(Integer nivelMinimo) {
        return (root, query, criteriaBuilder) -> {
            if (nivelMinimo == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.greaterThanOrEqualTo(root.get("nivel"), nivelMinimo);
        };
    }

    public static Specification<Aventureiro> porNomeParcial(String nome) {
        return (root, query, criteriaBuilder) -> {
            if (nome == null || nome.isBlank()) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.like(
                    criteriaBuilder.lower(root.get("nome")),
                    "%" + nome.toLowerCase() + "%"
            );
        };
    }
}
