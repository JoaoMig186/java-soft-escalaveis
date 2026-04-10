package com.tp1_spring_boot.registro_oficial_guilda.application.service;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.exception.RecursoNaoEncontradoException;
import com.tp1_spring_boot.registro_oficial_guilda.application.service.utils.UtilsService;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Missao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Participacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Organizacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.CriarMissaoRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.DetalheMissaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.RelatorioMissaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.ResumoMissaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.participacao.ParticipanteMissaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.MissaoRepository;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.OrganizacaoRepository;
import com.tp1_spring_boot.registro_oficial_guilda.repository.specification.MissaoSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class MissaoService {

    private final MissaoRepository repository;
    private final OrganizacaoRepository organizacaoRepository;

    public MissaoService(
            MissaoRepository repository,
            OrganizacaoRepository organizacaoRepository
    ) {
        this.repository = repository;
        this.organizacaoRepository = organizacaoRepository;
    }

    public Long criar(CriarMissaoRequest request) {

        Organizacao organizacao = organizacaoRepository.findById(request.organizacaoId())
                .orElseThrow(() -> new IllegalArgumentException("Organização não encontrada."));

        Missao missao = Missao.criar(
                organizacao,
                request.titulo(),
                request.nivelPerigo()
        );

        return repository.save(missao).getId();
    }

    @Transactional(readOnly = true)
    public Page<ResumoMissaoResponse> listar(
            Long organizacaoId,
            StatusMissao status,
            LocalDateTime dataInicio,
            LocalDateTime dataFim,
            int page,
            int size
    ) {

        if (organizacaoId == null) {
            throw new IllegalArgumentException("O ID da organização é obrigatório.");
        }

        if (dataInicio != null && dataFim != null && dataInicio.isAfter(dataFim)) {
            throw new IllegalArgumentException("dataInicio não pode ser maior que dataFim.");
        }

        UtilsService.validarParametrosPaginacao(page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        Specification<Missao> specification =
                Specification.where(MissaoSpecification.porOrganizacaoId(organizacaoId))
                        .and(MissaoSpecification.porStatus(status))
                        .and(MissaoSpecification.porDataInicio(dataInicio))
                        .and(MissaoSpecification.porDataFim(dataFim));

        return repository.findAll(specification, pageable)
                .map(this::toResumoResponse);
    }

    @Transactional(readOnly = true)
    public DetalheMissaoResponse buscarPorId(Long id) {

        Missao missao = repository.buscarDetalhePorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Missão não encontrada."));

        return toDetalheResponse(missao);
    }

    @Transactional(readOnly = true)
    public Missao buscarEntidade(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Missão não encontrada."));
    }

    @Transactional(readOnly = true)
    public List<RelatorioMissaoResponse> gerarRelatorioMissoes(
            Long organizacaoId,
            StatusMissao status,
            LocalDateTime dataInicio,
            LocalDateTime dataFim
    ) {
        if (organizacaoId == null) {
            throw new IllegalArgumentException("O ID da organização é obrigatório.");
        }

        if (dataInicio == null || dataFim == null) {
            throw new IllegalArgumentException("dataInicio e dataFim são obrigatórias.");
        }

        if (dataInicio.isAfter(dataFim)) {
            throw new IllegalArgumentException("dataInicio não pode ser maior que dataFim.");
        }

        return repository.gerarRelatorioMissoes(
                organizacaoId,
                status,
                dataInicio,
                dataFim
        );
    }

    public void iniciar(Long id) {

        Missao missao = buscarEntidade(id);
        missao.iniciar();
        repository.save(missao);
    }

    public void concluir(Long id) {

        Missao missao = buscarEntidade(id);
        missao.concluir();
        repository.save(missao);
    }

    public void cancelar(Long id) {

        Missao missao = buscarEntidade(id);
        missao.cancelar();
        repository.save(missao);
    }

    private ResumoMissaoResponse toResumoResponse(Missao a) {

        return new ResumoMissaoResponse(
                a.getId(),
                a.getOrganizacao().getId(),
                a.getTitulo(),
                a.getNivelPerigo(),
                a.getStatus(),
                a.getCreatedAt(),
                a.getDataInicio(),
                a.getDataFim()
        );
    }

    private DetalheMissaoResponse toDetalheResponse(Missao missao) {

        List<ParticipanteMissaoResponse> participantes = missao.getParticipacoes()
                .stream()
                .map(this::toParticipanteResponse)
                .toList();

        return new DetalheMissaoResponse(
                missao.getId(),
                missao.getOrganizacao().getId(),
                missao.getTitulo(),
                missao.getNivelPerigo(),
                missao.getStatus(),
                missao.getCreatedAt(),
                missao.getDataInicio(),
                missao.getDataFim(),
                participantes
        );
    }

    private ParticipanteMissaoResponse toParticipanteResponse(Participacao participacao) {
        return new ParticipanteMissaoResponse(
                participacao.getAventureiro().getId(),
                participacao.getAventureiro().getNome(),
                participacao.getPapel(),
                participacao.getRecompensa(),
                participacao.getDestaque()
        );
    }
}
