package com.mini.project.service;

import com.mini.project.dto.JwtResponse;
import com.mini.project.dto.LoginRequest;
import com.mini.project.dto.RegisterRequest;
import com.mini.project.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto register(RegisterRequest request);
    JwtResponse login(LoginRequest request);
    UserDto getCurrentUser(String email);
    List<UserDto> getAllUsers();
}
