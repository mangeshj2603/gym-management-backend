package com.gym.gymmanagement.controller;

import com.gym.gymmanagement.dto.requestDTO.AuthRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.AuthResponseDTO;
import com.gym.gymmanagement.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequestDTO dto) {
        return service.register(dto);
    }

    @PostMapping("/login")
    public AuthResponseDTO login(@RequestBody AuthRequestDTO dto) {
        return service.login(dto);
    }
}
