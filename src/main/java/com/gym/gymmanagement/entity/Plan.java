package com.gym.gymmanagement.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "plans")
@Data
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String planName;
    private int durationMonths;
    private double price;
}
