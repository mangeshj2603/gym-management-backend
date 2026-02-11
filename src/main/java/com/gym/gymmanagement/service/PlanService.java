package com.gym.gymmanagement.service;

import com.gym.gymmanagement.Repository.PlanRepository;
import com.gym.gymmanagement.dto.requestDTO.PlanRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.PlanResponseDTO;
import com.gym.gymmanagement.entity.Plan;
import com.gym.gymmanagement.exception.ResourceNotFound;
import com.gym.gymmanagement.mapper.PlanMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlanService {
    @Autowired
    private PlanRepository planRepository;

    public PlanResponseDTO createPlan(PlanRequestDTO planRequestDTO) {

        Plan plan = new Plan();

        plan.setPlanName(planRequestDTO.getPlanName(                                                                                           ));
        plan.setDurationMonths(planRequestDTO.getDurationMonths());
        plan.setPrice(planRequestDTO.getPrice());
        return PlanMapper.toDTO(planRepository.save(plan));
    }

    public List<PlanResponseDTO> getAllPlans() {
        return planRepository.findAll()
                .stream().
                map(PlanMapper::toDTO).toList();

    }


    public PlanResponseDTO getById(Long id){
        Plan plan= planRepository.findById(id).orElseThrow(()-> new ResourceNotFound("plan not found"));

        return PlanMapper.toDTO(planRepository.save(plan));

    }
    public  PlanResponseDTO UpdatePlanById(Long id,PlanRequestDTO planRequestDTO){
        Plan plan= planRepository.findById(id).orElseThrow(()-> new ResourceNotFound("Plan not found"));

        plan.setPlanName(planRequestDTO.getPlanName());
        plan.setPrice(planRequestDTO.getPrice());
        plan.setDurationMonths(planRequestDTO.getDurationMonths());

        return PlanMapper.toDTO(plan);

    }
    public String deleteById(Long id){
              planRepository.deleteById(id);
              return "Plan delete Successfully "+ id;
    }



}
