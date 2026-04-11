package com.tp1_spring_boot.registro_oficial_guilda.controller;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.enums.ClasseAventureiro;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.AtualizarAventureiroRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.CompanheiroRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.RegistrarAventureiroRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.aventureiro.DetalheAventureiroResponse;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.aventureiro.ResumoAventureiroResponse;
import com.tp1_spring_boot.registro_oficial_guilda.application.service.AventureiroService;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/aventureiros")
public class AventureiroController {

    private final AventureiroService service;

    public AventureiroController(AventureiroService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> registrar(
            @Valid @RequestBody RegistrarAventureiroRequest request
    ) {

        Long id = service.registrar(request);

        return ResponseEntity
                .created(URI.create("/aventureiros/" + id))
                .build();
    }

    @GetMapping
    public ResponseEntity<Page<ResumoAventureiroResponse>> listar(
            @RequestParam Long organizacaoId,
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) ClasseAventureiro classe,
            @RequestParam(required = false) Boolean ativo,
            @RequestParam(required = false) Integer nivelMinimo,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        return ResponseEntity.ok(
                service.listar(
                        organizacaoId,
                        nome,
                        classe,
                        ativo,
                        nivelMinimo,
                        page,
                        size
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetalheAventureiroResponse> buscarPorId(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody AtualizarAventureiroRequest request
    ) {

        service.atualizar(id, request);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/encerrar")
    public ResponseEntity<Void> encerrar(@PathVariable Long id) {

        service.encerrar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/recrutar")
    public ResponseEntity<Void> recrutar(@PathVariable Long id) {

        service.recrutar(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/companheiro")
    public ResponseEntity<Void> definirCompanheiro(
            @PathVariable Long id,
            @Valid @RequestBody CompanheiroRequest request
    ) {

        service.definirCompanheiro(id, request);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/companheiro")
    public ResponseEntity<Void> removerCompanheiro(@PathVariable Long id) {

        service.removerCompanheiro(id);
        return ResponseEntity.noContent().build();
    }
}
