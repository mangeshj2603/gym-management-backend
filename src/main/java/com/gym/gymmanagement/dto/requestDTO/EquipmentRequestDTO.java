package com.gym.gymmanagement.dto.requestDTO;



import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EquipmentRequestDTO {

    @NotBlank
    private String name;

    @NotBlank
    private String category;

    @Min(1)
    private int quantity;

    @NotBlank
    private String status;
}
