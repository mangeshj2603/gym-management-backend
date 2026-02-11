package com.gym.gymmanagement.dto.responceDTO;

import lombok.Data;

@Data
public class EquipmentResponseDTO
{

    private  Long id;

    private String name;
    private String category;
    private int quantity;
    private String status;


}
