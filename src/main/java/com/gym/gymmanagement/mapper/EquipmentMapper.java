package com.gym.gymmanagement.mapper;

import com.gym.gymmanagement.dto.responceDTO.EquipmentResponseDTO;
import com.gym.gymmanagement.entity.Equipment;
import lombok.Data;
import org.springframework.data.jpa.repository.Query;

@Data

public class EquipmentMapper {
    public static EquipmentResponseDTO toDTO(Equipment e) {
        EquipmentResponseDTO equipment = new EquipmentResponseDTO();
        equipment.setId(e.getId());
        equipment.setName(e.getName());
        equipment.setCategory(e.getCategory());
        equipment.setStatus(e.getStatus());
        equipment.setQuantity(e.getQuantity());

        return equipment;
    }


}
