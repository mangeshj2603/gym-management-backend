package com.gym.gymmanagement.service;

import com.gym.gymmanagement.entity.User;
import com.gym.gymmanagement.Repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DataLoader {

    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void createAdmin() {

        System.out.println("DataLoader running...");

        User existing = userRepository.findByUsername("admin");

        if (existing == null) {

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("1234");
            admin.setRole("ADMIN");

            userRepository.save(admin);

            System.out.println("✅ Default Admin Created");
        } else {
            System.out.println("Admin already exists");
        }
    }
}
