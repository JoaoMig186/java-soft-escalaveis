package com.tp1_spring_boot.registro_oficial_guilda.application.service;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Permission;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.RoleResponse;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleService {

    private final RoleRepository repository;

    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<RoleResponse> listarRolesComPermissions() {

        return repository.listarComPermissions()
                .stream()
                .map(r -> new RoleResponse(
                        r.getId(),
                        r.getNome(),
                        r.getPermissions()
                                .stream()
                                .map(Permission::getCode)
                                .collect(Collectors.toSet())
                ))
                .toList();
    }
}
