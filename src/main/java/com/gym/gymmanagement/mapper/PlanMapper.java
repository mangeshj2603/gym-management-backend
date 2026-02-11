package com.gym.gymmanagement.mapper;

import com.gym.gymmanagement.dto.responceDTO.PlanResponseDTO;
import com.gym.gymmanagement.entity.Plan;
import lombok.Data;

@Data
public class PlanMapper {
    public static PlanResponseDTO toDTO(Plan plan) {
        PlanResponseDTO plandto = new PlanResponseDTO();

        plandto.setId(plan.getId());
        plandto.setPlanName(plan.getPlanName());
        plandto.setPrice(plan.getPrice());
        plandto.setDurationMonths(plan.getDurationMonths());
return plandto;
    }
}
