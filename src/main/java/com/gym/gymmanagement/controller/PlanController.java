package com.gym.gymmanagement.controller;

import com.gym.gymmanagement.Repository.PlanRepository;
import com.gym.gymmanagement.dto.requestDTO.PlanRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.PlanResponseDTO;
import com.gym.gymmanagement.entity.Plan;
import com.gym.gymmanagement.service.PlanService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/plans")
public class PlanController {

    @Autowired
    private PlanService planService;

    @PostMapping
    public PlanResponseDTO createPlan(@RequestBody @Valid
                                      PlanRequestDTO planRequestDTO) {
        return planService.createPlan(planRequestDTO);

    }

    @GetMapping
    public List<PlanResponseDTO> getAll() {
        return planService.getAllPlans();
    }

    @GetMapping("/{id}")
    public PlanResponseDTO getById(@PathVariable Long id) {
        return planService.getById(id);
    }

    @PutMapping("/{id}")
    public PlanResponseDTO updateById(@PathVariable Long id, @RequestBody  @Valid PlanRequestDTO planRequestDTO) {
        return planService.UpdatePlanById(id, planRequestDTO);


    }
    @DeleteMapping("/{id}")
    public String deleteBYId (@PathVariable Long id){
        planService.deleteById(id);
        return "plan id "+id+"is deleted successfully";


    }
}
