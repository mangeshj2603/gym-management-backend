package com.gym.gymmanagement.dto.requestDTO;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TrainerRequestDTO {

    @NotBlank(message = "name is required")
    @Pattern(regexp = "^[A-Za-z ]+$",
            message = "Name must contain only alphabets")
    private  String name;
    @NotBlank(message = "atleast one specialization ")
    @Pattern(regexp = "^[A-Za-z ]+$",
            message = "Name must contain only alphabets")
    private  String specialization;
    @Size(min = 10, max = 10,message = "add 10 digit phone no")
    private String phone;


}
