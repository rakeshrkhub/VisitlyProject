package com.mini.project.service;

import com.mini.project.dto.RoleDto;
import com.mini.project.dto.RoleRequest;
import com.mini.project.entity.Role;
import com.mini.project.entity.User;
import com.mini.project.repository.RoleRepository;
import com.mini.project.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;

    RoleServiceImpl(RoleRepository roleRepository, UserRepository userRepository) {
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
    }

    @Override
    public RoleDto createRole(RoleRequest request) {
        if(roleRepository.existsByName(request.getName())){
            throw new IllegalArgumentException("Role already present with name: " + request.getName());
        }
        Role role = new Role();
        role.setName(request.getName());
        roleRepository.save(role);
        return toDto(role);
    }

    @Override
    public RoleDto assignRole(String email, String roleName) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        user.getRoles().add(role);
        userRepository.save(user);

        return toDto(role);
    }

    private RoleDto toDto(Role role) {
        RoleDto roleDto= new RoleDto();
        roleDto.setId(role.getId());
        roleDto.setName(roleDto.getName());
        return roleDto;
    }



}
