package com.gym.gymmanagement.dto.requestDTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class PlanRequestDTO {

    @NotBlank(message = "name is required")
    @Pattern(regexp = "^[A-Za-z ]+$",
            message = "Name must contain only alphabets")
    private String planName;
    @Min(1)
    private int durationMonths;
   @Min(value = 1, message = "minimum one month")
    private Double price;

}
