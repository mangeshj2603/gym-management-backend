package com.gym.gymmanagement.mapper;

import com.gym.gymmanagement.dto.responceDTO.TrainerResponseDTO;
import com.gym.gymmanagement.entity.Trainer;
import lombok.Data;

@Data
public class TrainerMapper {
    public  static TrainerResponseDTO toDTO(Trainer trainer){
        TrainerResponseDTO dto = new TrainerResponseDTO();
        dto.setId(trainer.getId());
        dto.setName(trainer.getName());
        dto.setSpecialization(trainer.getSpecialization());
        dto.setPhone(trainer.getPhone());

        return dto;

    }

}
