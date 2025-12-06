package com.mini.project.service;


import com.mini.project.dto.RoleDto;
import com.mini.project.dto.RoleRequest;

public interface RoleService {

    RoleDto createRole(RoleRequest roleRequest);
    RoleDto assignRole(String email, String roleName);
}


