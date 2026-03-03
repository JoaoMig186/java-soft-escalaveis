package com.tp1_spring_boot.registro_oficial_guilda.repository;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.ClasseAventureiro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.Optional;

public interface AventureiroRepository {

    Aventureiro save(Aventureiro aventureiro);

    Optional<Aventureiro> findById(Long id);

    Page<Aventureiro> findAll(
            ClasseAventureiro classe,
            Boolean ativo,
            Integer nivelMinimo,
            int page,
            int size
    );
}



