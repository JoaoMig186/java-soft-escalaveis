package com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.memory;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.ClasseAventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.repository.AventureiroRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Profile;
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
                    i
            );
            setId(a);
            banco.add(a);
        }
    }

    @Override
    public Aventureiro save(Aventureiro aventureiro) {
        setId(aventureiro);
        banco.add(aventureiro);
        return aventureiro;
    }

    @Override
    public Optional<Aventureiro> findById(Long id) {
        return banco.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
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