package com.tp1_spring_boot.registro_oficial_guilda.application.service;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.exception.RecursoNaoEncontradoException;
import com.tp1_spring_boot.registro_oficial_guilda.application.service.utils.UtilsService;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Companheiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Participacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Organizacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Usuario;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.ClasseAventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.Aventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.AtualizarAventureiroRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.CompanheiroRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.RegistrarAventureiroRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.aventureiro.CompanheiroResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.aventureiro.DetalheAventureiroResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.aventureiro.ResumoAventureiroResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.UltimaMissaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.AventureiroRepository;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.OrganizacaoRepository;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.ParticipacaoRepository;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.UsuarioRepository;

import com.tp1_spring_boot.registro_oficial_guilda.repository.specification.AventureiroSpecification;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AventureiroService {

    private final AventureiroRepository repository;
    private final OrganizacaoRepository organizacaoRepository;
    private final UsuarioRepository usuarioRepository;
    private final ParticipacaoRepository participacaoRepository;

    public AventureiroService(
            AventureiroRepository repository,
            OrganizacaoRepository organizacaoRepository,
            UsuarioRepository usuarioRepository,
            ParticipacaoRepository participacaoRepository
    ) {
        this.repository = repository;
        this.organizacaoRepository = organizacaoRepository;
        this.usuarioRepository = usuarioRepository;
        this.participacaoRepository = participacaoRepository;
    }

    public Long registrar(RegistrarAventureiroRequest request) {

        Organizacao organizacao = organizacaoRepository.findById(request.organizacaoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Organização não encontrada."));

        Usuario usuario = usuarioRepository.findById(request.usuarioId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));

        if (!usuario.getOrganizacao().getId().equals(organizacao.getId())) {
            throw new IllegalStateException("Usuário informado não pertence à organização selecionada.");
        }

        Aventureiro aventureiro = Aventureiro.criar(
                organizacao,
                usuario,
                request.nome(),
                request.classe(),
                request.nivel()
        );

        return repository.save(aventureiro).getId();
    }

    @Transactional(readOnly = true)
    public Page<ResumoAventureiroResponse> listar(
            Long organizacaoId,
            String nome,
            ClasseAventureiro classe,
            Boolean ativo,
            Integer nivelMinimo,
            int page,
            int size
    ) {

        if(organizacaoId == null){
            throw new IllegalArgumentException("O ID da organização é obrigatório.");
        }

        UtilsService.validarParametrosPaginacao(page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        Specification<Aventureiro> specification =
                Specification.where(AventureiroSpecification.porOrganizacaoId(organizacaoId))
                        .and(AventureiroSpecification.porClasse(classe))
                        .and(AventureiroSpecification.porAtivo(ativo))
                        .and(AventureiroSpecification.porNivelMinimo(nivelMinimo))
                        .and(AventureiroSpecification.porNomeParcial(nome));


        return repository.findAll(specification, pageable)
                .map(this::toResumoResponse);
    }

    @Transactional(readOnly = true)
    public DetalheAventureiroResponse buscarPorId(Long id) {

        Aventureiro aventureiro = buscarEntidade(id);
        Long quantidadeParticipacoes = repository.contarParticipacoesPorAventureiroId(id);

        Participacao ultimaParticipacao = participacaoRepository
                .findFirstByAventureiro_IdOrderByDataRegistroDesc(id)
                .orElse(null);
        return toDetalheResponse(aventureiro, quantidadeParticipacoes, ultimaParticipacao);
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

        Companheiro companheiro = Companheiro.criar(
                request.nome(),
                request.especie(),
                request.lealdade()
        );

        aventureiro.definirCompanheiro(companheiro);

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
                        new IllegalArgumentException(
                                "Aventureiro com id " + id + " não encontrado."
                        )
                );
    }

    private ResumoAventureiroResponse toResumoResponse(Aventureiro a) {
        return new ResumoAventureiroResponse(
                a.getId(),
                a.getNome(),
                a.getClasse(),
                a.getNivel(),
                a.getAtivo()
        );
    }

    private DetalheAventureiroResponse toDetalheResponse(Aventureiro a, Long quantidadeParticipacoes, Participacao ultimaParticipacao) {

        CompanheiroResponse companheiroResponse = null;

        if (a.getCompanheiro() != null) {
            companheiroResponse = new CompanheiroResponse(
                    a.getCompanheiro().getNome(),
                    a.getCompanheiro().getEspecie(),
                    a.getCompanheiro().getLealdade()
            );
        }

        UltimaMissaoResponse ultimaMissaoResponse = null;

        if (ultimaParticipacao != null) {
            ultimaMissaoResponse = new UltimaMissaoResponse(
                    ultimaParticipacao.getMissao().getId(),
                    ultimaParticipacao.getMissao().getTitulo(),
                    ultimaParticipacao.getMissao().getNivelPerigo(),
                    ultimaParticipacao.getMissao().getStatus(),
                    ultimaParticipacao.getDataRegistro()
            );
        }

        return new DetalheAventureiroResponse(
                a.getId(),
                a.getNome(),
                a.getClasse(),
                a.getNivel(),
                a.getAtivo(),
                companheiroResponse,
                quantidadeParticipacoes,
                ultimaMissaoResponse
        );
    }
}


