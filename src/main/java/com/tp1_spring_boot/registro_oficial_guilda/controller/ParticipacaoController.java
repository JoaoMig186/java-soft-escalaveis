package com.tp1_spring_boot.registro_oficial_guilda.controller;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.ParticipacaoService;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.ParticipacaoId;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.CriarParticipacaoRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.RankingParticipacaoResponse;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/participacoes")
public class ParticipacaoController {

    private final ParticipacaoService service;

    public ParticipacaoController(ParticipacaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> criar(
            @Valid @RequestBody CriarParticipacaoRequest request
    ) {
        ParticipacaoId id = service.adicionarParticipacao(
                request.missaoId(),
                request.aventureiroId(),
                request.papel(),
                request.recompensa(),
                request.destaque()
        );

        return ResponseEntity
                .created(URI.create("/participacoes/" + id))
                .build();
    }

    @GetMapping("/ranking")
    public ResponseEntity<List<RankingParticipacaoResponse>> gerarRankingParticipacao(
            @RequestParam Long organizacaoId,
            @RequestParam(required = false) StatusMissao status,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dataInicio,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dataFim
    ) {
        return ResponseEntity.ok(
                service.gerarRankingParticipacao(
                        organizacaoId,
                        status,
                        dataInicio,
                        dataFim
                )
        );
    }
}
