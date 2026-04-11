package com.tp1_spring_boot.registro_oficial_guilda.application.service;

import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.TopMissoesResponse;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.PainelTaticoMissaoRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PainelTaticoMissaoService {

    private final PainelTaticoMissaoRepository repository;

    public PainelTaticoMissaoService(PainelTaticoMissaoRepository repository) {
        this.repository = repository;
    }

    @Cacheable(cacheNames = "topMissoes")
    public List<TopMissoesResponse> buscarTopMissoes() {
        return buscarTopMissoesPorData(LocalDateTime.now());
    }

    public List<TopMissoesResponse> buscarTopMissoesPorData(LocalDateTime hoje) {
        LocalDateTime diasLimite = hoje.minusDays(15);

        return repository
                .findTop10ByUltimaAtualizacaoBetweenOrderByIndiceProntidaoDesc(diasLimite, hoje)
                .stream()
                .map(missao -> new TopMissoesResponse(
                        missao.getMissaoId(),
                        missao.getTitulo(),
                        missao.getStatus(),
                        missao.getNivelPerigo(),
                        missao.getOrganizacaoId(),
                        missao.getTotalParticipantes(),
                        missao.getNivelMedioEquipe(),
                        missao.getTotalRecompensa(),
                        missao.getTotalMvps(),
                        missao.getParticipantesComCompanheiros(),
                        missao.getUltimaAtualizacao(),
                        missao.getIndiceProntidao()
                ))
                .toList();
    }

    @CacheEvict(
            cacheNames = "buscarTopMissoes",
            allEntries = true
    )
    public void cacheEvict() {
    }
}
