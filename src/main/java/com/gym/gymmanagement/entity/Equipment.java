package com.gym.gymmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.jpa.repository.Query;

@Entity
@Data
@Table(name = "equipment")

public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String category; // Cardio / Strength / Machine

    private int quantity;

    private String status; // Working / Maintenance
}
