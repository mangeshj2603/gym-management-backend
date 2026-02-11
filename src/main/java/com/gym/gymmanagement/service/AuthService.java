package com.gym.gymmanagement.service;

import com.gym.gymmanagement.Repository.UserRepository;
import com.gym.gymmanagement.dto.requestDTO.AuthRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.AuthResponseDTO;
import com.gym.gymmanagement.entity.User;

import com.gym.gymmanagement.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // Register
    public String register(AuthRequestDTO dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword())); // ✅ encode
        user.setRole("ADMIN");

        userRepository.save(user);
        return "User registered successfully";
    }


    // Login
    public AuthResponseDTO login(AuthRequestDTO dto) {

        User user = userRepository.findByUsername(dto.getUsername());

        if (user == null ||
                !passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return new AuthResponseDTO(token, user.getRole());


    }

}
