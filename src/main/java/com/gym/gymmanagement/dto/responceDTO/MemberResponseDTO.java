package com.gym.gymmanagement.dto.responceDTO;

import lombok.Data;

import java.time.LocalDate;
@Data
public class MemberResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private LocalDate joinDate;

    private PlanResponseDTO plan;
    // DTO inside DTO
}
