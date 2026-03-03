package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.ClasseAventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.repository.AventureiroRepository;
import com.tp1_spring_boot.registro_oficial_guilda.repository.specification.AventureiroSpecification;

import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@Profile("h2")
public class AventureiroRepositoryJpa implements AventureiroRepository {

    private final JpaAventureiroRepository jpaRepository;

    public AventureiroRepositoryJpa(JpaAventureiroRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Aventureiro save(Aventureiro aventureiro) {
        return jpaRepository.save(aventureiro);
    }

    @Override
    public Optional<Aventureiro> findById(Long id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Page<Aventureiro> findAll(
            ClasseAventureiro classe,
            Boolean ativo,
            Integer nivelMinimo,
            int page,
            int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.ASC, "id")
        );

        Specification<Aventureiro> specification =
                Specification.where(AventureiroSpecification.porClasse(classe))
                        .and(AventureiroSpecification.porAtivo(ativo))
                        .and(AventureiroSpecification.porNivelMinimo(nivelMinimo));

        return jpaRepository.findAll(specification, pageable);
    }
}
