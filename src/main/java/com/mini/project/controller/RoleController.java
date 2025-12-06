package com.mini.project.controller;

import com.mini.project.dto.RoleDto;
import com.mini.project.dto.RoleRequest;
import com.mini.project.service.RoleService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody RoleRequest request) {
        try {
            roleService.createRole(request);
            return ResponseEntity.ok("Role created with name " + request.getName());
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/assign/{email}/{roleName}")
    public ResponseEntity<?> assign(
            @PathVariable String email,
            @PathVariable String roleName) {

        try {
            RoleDto role=roleService.assignRole(email, roleName);
            return ResponseEntity.ok(roleName+" assigned to "+ email+" successfully!");
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

