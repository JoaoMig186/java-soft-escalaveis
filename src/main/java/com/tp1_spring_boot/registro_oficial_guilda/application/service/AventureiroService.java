package com.tp1_spring_boot.registro_oficial_guilda.application.service;

import com.tp1_spring_boot.registro_oficial_guilda.domain.enums.ClasseAventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.AtualizarAventureiroRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.CompanheiroRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.RegistrarAventureiroRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.CompanheiroResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.DetalheAventureiroResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.ResumoAventureiroResponse;
import com.tp1_spring_boot.registro_oficial_guilda.repository.AventureiroRepository;
import com.tp1_spring_boot.registro_oficial_guilda.application.service.exception.RecursoNaoEncontradoException;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AventureiroService {

    private final AventureiroRepository repository;

    public AventureiroService(AventureiroRepository repository) {
        this.repository = repository;
    }

    public Long registrar(RegistrarAventureiroRequest request) {

        Aventureiro aventureiro = Aventureiro.criar(
                request.nome(),
                request.classe(),
                request.nivel()
        );

        return repository.save(aventureiro).getId();
    }

    @Transactional(readOnly = true)
    public Page<ResumoAventureiroResponse> listar(
            ClasseAventureiro classe,
            Boolean ativo,
            Integer nivelMinimo,
            int page,
            int size
    ) {

        validarParametrosPaginacao(page, size);

        return repository
                .findAll(classe, ativo, nivelMinimo, page, size)
                .map(this::toResumoResponse);
    }

    @Transactional(readOnly = true)
    public DetalheAventureiroResponse buscarPorId(Long id) {

        Aventureiro aventureiro = buscarEntidade(id);
        return toDetalheResponse(aventureiro);
    }

    public void atualizar(Long id, AtualizarAventureiroRequest request) {

        Aventureiro aventureiro = buscarEntidade(id);

        aventureiro.atualizarDados(
                request.nome(),
                request.classe(),
                request.nivel()
        );

        repository.save(aventureiro);
    }

    public void encerrar(Long id) {

        Aventureiro aventureiro = buscarEntidade(id);
        aventureiro.encerrar();
        repository.save(aventureiro);
    }

    public void recrutar(Long id) {

        Aventureiro aventureiro = buscarEntidade(id);
        aventureiro.recrutar();
        repository.save(aventureiro);
    }

    public void definirCompanheiro(Long id, CompanheiroRequest request) {

        Aventureiro aventureiro = buscarEntidade(id);

        aventureiro.definirCompanheiro(
                request.nome(),
                request.especie(),
                request.lealdade()
        );

        repository.save(aventureiro);
    }

    public void removerCompanheiro(Long id) {

        Aventureiro aventureiro = buscarEntidade(id);
        aventureiro.removerCompanheiro();
        repository.save(aventureiro);
    }

    private Aventureiro buscarEntidade(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RecursoNaoEncontradoException(
                                "Aventureiro com id " + id + " não encontrado."
                        )
                );
    }

    private void validarParametrosPaginacao(int page, int size) {

        if (page < 0) {
            throw new IllegalArgumentException("page não pode ser negativo.");
        }

        if (size < 1 || size > 50) {
            throw new IllegalArgumentException("size deve estar entre 1 e 50.");
        }
    }

    private ResumoAventureiroResponse toResumoResponse(Aventureiro a) {
        return new ResumoAventureiroResponse(
                a.getId(),
                a.getNome(),
                a.getClasse(),
                a.getNivel(),
                a.isAtivo()
        );
    }

    private DetalheAventureiroResponse toDetalheResponse(Aventureiro a) {

        CompanheiroResponse companheiroResponse = null;

        if (a.getCompanheiro() != null) {
            companheiroResponse = new CompanheiroResponse(
                    a.getCompanheiro().getNome(),
                    a.getCompanheiro().getEspecie(),
                    a.getCompanheiro().getLealdade()
            );
        }

        return new DetalheAventureiroResponse(
                a.getId(),
                a.getNome(),
                a.getClasse(),
                a.getNivel(),
                a.isAtivo(),
                companheiroResponse
        );
    }
}


