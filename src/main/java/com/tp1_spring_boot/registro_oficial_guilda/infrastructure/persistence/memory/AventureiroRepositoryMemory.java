package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.memory;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.ClasseAventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.repository.AventureiroRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@Profile("memory")
public class AventureiroRepositoryMemory implements AventureiroRepository {

    private final List<Aventureiro> banco = new ArrayList<>();
    private Long sequence = 1L;

    @PostConstruct
    public void init() {
        for (int i = 1; i <= 100; i++) {
            Aventureiro a = Aventureiro.criar(
                    "Aventureiro " + i,
                    ClasseAventureiro.GUERREIRO,
                    (i % 10) + 1
            );

            setId(a);
            banco.add(a);
        }
    }

    @Override
    public Aventureiro save(Aventureiro aventureiro) {

        if (aventureiro.getId() == null) {
            setId(aventureiro);
            banco.add(aventureiro);
            return aventureiro;
        }

        banco.removeIf(a -> a.getId().equals(aventureiro.getId()));
        banco.add(aventureiro);

        return aventureiro;
    }

    @Override
    public Optional<Aventureiro> findById(Long id) {
        return banco.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    @Override
    public Page<Aventureiro> findAll(
            ClasseAventureiro classe,
            Boolean ativo,
            Integer nivelMinimo,
            int page,
            int size
    ) {

        List<Aventureiro> filtrados = banco.stream()
                .filter(a -> classe == null || a.getClasse().equals(classe))
                .filter(a -> ativo == null || a.isAtivo() == ativo)
                .filter(a -> nivelMinimo == null || a.getNivel() >= nivelMinimo)
                .toList();

        int start = page * size;
        int end = Math.min(start + size, filtrados.size());

        List<Aventureiro> conteudo;

        if (start >= filtrados.size()) {
            conteudo = List.of();
        } else {
            conteudo = filtrados.subList(start, end);
        }

        return new org.springframework.data.domain.PageImpl<>(
                conteudo,
                org.springframework.data.domain.PageRequest.of(page, size),
                filtrados.size()
        );
    }

    private void setId(Aventureiro a) {
        try {
            Field field = Aventureiro.class.getDeclaredField("id");
            field.setAccessible(true);
            field.set(a, sequence++);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}