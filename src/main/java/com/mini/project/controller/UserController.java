package com.mini.project.controller;

import com.mini.project.dto.RegisterRequest;
import com.mini.project.dto.UserDto;
import com.mini.project.dto.UserResponse;
import com.mini.project.entity.User;
import com.mini.project.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        try{
            userService.register(request);
            return ResponseEntity.ok("User registered with username/email: "+request.getUsername()+"/"+request.getEmail());
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }


    }

    @GetMapping("/{email}")
    public ResponseEntity<?> getUser(@PathVariable String email) {
        try{
            UserDto dto =userService.getCurrentUser(email);
            return ResponseEntity.ok(dto);
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }
}

