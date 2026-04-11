package com.tp1_spring_boot.registro_oficial_guilda.controller;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.MissaoService;
import com.tp1_spring_boot.registro_oficial_guilda.application.service.PainelTaticoMissaoService;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.StatusMissao;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.CriarMissaoRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.DetalheMissaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.RelatorioMissaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.ResumoMissaoResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.missao.TopMissoesResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/missoes")
public class MissaoController {

    private final MissaoService service;
    private final PainelTaticoMissaoService painelTaticoMissaoService;

    public MissaoController(MissaoService service, PainelTaticoMissaoService painelTaticoMissaoService) {
        this.service = service;
        this.painelTaticoMissaoService = painelTaticoMissaoService;
    }

    @GetMapping
    public ResponseEntity<Page<ResumoMissaoResponse>> listar(
            @RequestParam Long organizacaoId,
            @RequestParam(required = false) StatusMissao status,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dataInicio,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dataFim,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(
                service.listar(
                        organizacaoId,
                        status,
                        dataInicio,
                        dataFim,
                        page,
                        size
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalheMissaoResponse> buscarPorId(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Void> criar(
            @Valid @RequestBody CriarMissaoRequest request
    ) {
        Long id = service.criar(request);

        return ResponseEntity
                .created(URI.create("/missoes/" + id))
                .build();
    }

    @PatchMapping("/{id}/iniciar")
    public ResponseEntity<Void> iniciar(
            @PathVariable Long id
    ) {
        service.iniciar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/concluir")
    public ResponseEntity<Void> concluir(
            @PathVariable Long id
    ) {
        service.concluir(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelar(
            @PathVariable Long id
    ) {
        service.cancelar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/relatorio")
    public ResponseEntity<List<RelatorioMissaoResponse>> gerarRelatorio(
            @RequestParam Long organizacaoId,
            @RequestParam(required = false) StatusMissao status,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dataInicio,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime dataFim
    ) {
        return ResponseEntity.ok(
                service.gerarRelatorioMissoes(
                        organizacaoId,
                        status,
                        dataInicio,
                        dataFim
                )
        );
    }

    @GetMapping("/top-missoes")
    public ResponseEntity<List<TopMissoesResponse>> topMissoes() {
        return ResponseEntity.ok(
                painelTaticoMissaoService.buscarTopMissoes()
        );
    }
}
