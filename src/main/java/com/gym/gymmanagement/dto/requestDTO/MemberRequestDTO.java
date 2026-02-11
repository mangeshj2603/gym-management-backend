package com.gym.gymmanagement.dto.requestDTO;



import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MemberRequestDTO {

    @NotBlank
    @Pattern(regexp = "^[A-Za-z ]+$",
            message = "Name must contain only alphabets")
    private String name;

    @Email
    private String email;

    @Size(min = 10, max = 10)
    private String phone;

    private LocalDate joinDate;

    @NotNull
    private Long planId;



}
