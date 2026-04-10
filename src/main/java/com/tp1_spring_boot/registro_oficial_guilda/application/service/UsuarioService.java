package com.tp1_spring_boot.registro_oficial_guilda.application.service;

import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Organizacao;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Role;
import com.tp1_spring_boot.registro_oficial_guilda.domain.entity.audit.Usuario;
import com.tp1_spring_boot.registro_oficial_guilda.dto.request.CriarUsuarioRequest;
import com.tp1_spring_boot.registro_oficial_guilda.dto.response.UsuarioResponse;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.OrganizacaoRepository;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.RoleRepository;
import com.tp1_spring_boot.registro_oficial_guilda.infrastructure.persistence.jpa.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final OrganizacaoRepository orgRepository;
    private final RoleRepository roleRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, OrganizacaoRepository orgRepository, RoleRepository roleRepository) {
        this.usuarioRepository = usuarioRepository;
        this.orgRepository = orgRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional(readOnly = true)
    public List<UsuarioResponse> listarUsuariosComRoles() {

        return usuarioRepository.listarComRoles()
                .stream()
                .map(u -> new UsuarioResponse(
                        u.getId(),
                        u.getNome(),
                        u.getEmail(),
                        u.getStatus(),
                        u.getRoles()
                                .stream()
                                .map(Role::getNome)
                                .collect(Collectors.toSet())
                ))
                .toList();
    }

    public Long criarUsuario(CriarUsuarioRequest request) {

        Organizacao org = orgRepository.findById(request.organizacaoId())
                .orElseThrow(() -> new RuntimeException("Organização não encontrada"));

        Usuario usuario = new Usuario(
                org,
                request.nome(),
                request.email(),
                request.senha(),
                request.status()
        );

        if (request.rolesIds() != null && !request.rolesIds().isEmpty()) {
            List<Role> roles = roleRepository.findAllById(request.rolesIds());
            usuario.getRoles().addAll(roles);
        }

        return usuarioRepository.save(usuario).getId();
    }
}
