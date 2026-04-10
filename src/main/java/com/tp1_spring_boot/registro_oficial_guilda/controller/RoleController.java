package com.tp1_spring_boot.registro_oficial_guilda.controller;
import com.tp1_spring_boot.registro_oficial_guilda.application.service.RoleService;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.RoleResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/roles")
public class RoleController {

    private final RoleService service;

    public RoleController(RoleService service) {
        this.service = service;
    }

    @GetMapping
    public List<RoleResponse> listar() {
        return service.listarRolesComPermissions();
    }
}
