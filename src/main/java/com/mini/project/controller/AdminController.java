package com.mini.project.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



import com.mini.project.dto.UserDto;
import com.mini.project.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserService userService;

    public AdminController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        // Get all users
        List<UserDto> users = userService.getAllUsers();

        // Getting user with last login stamp
        long totalUsers = users.size();
        List<String> lastLogins = users.stream()
                .map(u -> u.getUsername() + ": " + u.getLastLogin())
                .toList();

        return ResponseEntity.ok(
                new StatsResponse(totalUsers, lastLogins)
        );
    }

    // Inner class for response
    public static class StatsResponse {
        private long totalUsers;
        private List<String> lastLogins;

        public StatsResponse(long totalUsers, List<String> lastLogins) {
            this.totalUsers = totalUsers;
            this.lastLogins = lastLogins;
        }

        public long getTotalUsers() { return totalUsers; }
        public List<String> getLastLogins() { return lastLogins; }
    }
}


