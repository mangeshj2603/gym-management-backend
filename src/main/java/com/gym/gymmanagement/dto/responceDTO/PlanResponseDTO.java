package com.gym.gymmanagement.dto.responceDTO;

import lombok.Data;

@Data
 public class PlanResponseDTO {
    private Long id;
    private String planName;
    private int durationMonths;
    private double price;

}
