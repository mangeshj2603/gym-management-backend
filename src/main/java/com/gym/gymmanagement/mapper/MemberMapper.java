package com.gym.gymmanagement.mapper;


import com.gym.gymmanagement.dto.responceDTO.MemberResponseDTO;
import com.gym.gymmanagement.dto.responceDTO.PlanResponseDTO;


import com.gym.gymmanagement.entity.*;

public class MemberMapper {

    public static MemberResponseDTO  toDTO(Member m) {

        Plan p = m.getPlan();

        PlanResponseDTO planDTO = new PlanResponseDTO();
        planDTO.setId(p.getId());
        planDTO.setPlanName(p.getPlanName());
        planDTO.setDurationMonths(p.getDurationMonths());
        planDTO.setPrice(p.getPrice());

        MemberResponseDTO dto = new MemberResponseDTO();
        dto.setId(m.getId());
        dto.setName(m.getName());
        dto.setEmail(m.getEmail());
        dto.setPhone(m.getPhone());
        dto.setJoinDate(m.getJoinDate());

        dto.setPlan(planDTO);

        return dto;
    }
}
