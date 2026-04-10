package com.tp1_spring_boot.registro_oficial_guilda.controller;

import com.tp1_spring_boot.registro_oficial_guilda.application.service.UsuarioService;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.CriarUsuarioRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.UsuarioResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<UsuarioResponse> listar() {
        return service.listarUsuariosComRoles();
    }

    @PostMapping
    public Long criar(@RequestBody CriarUsuarioRequest request) {
        return service.criarUsuario(request);
    }
}
