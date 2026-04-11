package com.tp1_spring_boot.registro_oficial_guilda.repository.specification;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Missao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class MissaoSpecification {
    public static Specification<Missao> porOrganizacaoId(Long organizacaoId) {
        return (root, query, criteriaBuilder) -> {
            if (organizacaoId == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(root.get("organizacao").get("id"), organizacaoId);
        };
    }

    public static Specification<Missao> porStatus(StatusMissao status) {
        return (root, query, criteriaBuilder) -> {
            if (status == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.equal(root.get("status"), status);
        };
    }

    public static Specification<Missao> porDataInicio(LocalDateTime dataInicio) {
        return (root, query, criteriaBuilder) -> {
            if (dataInicio == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.greaterThanOrEqualTo(root.get("dataInicio"), dataInicio);
        };
    }

    public static Specification<Missao> porDataFim(LocalDateTime dataFim) {
        return (root, query, criteriaBuilder) -> {
            if (dataFim == null) {
                return criteriaBuilder.conjunction();
            }

            return criteriaBuilder.lessThanOrEqualTo(root.get("dataFim"), dataFim);
        };
    }
}
