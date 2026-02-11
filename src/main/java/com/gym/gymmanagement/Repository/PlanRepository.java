package com.gym.gymmanagement.Repository;

import com.gym.gymmanagement.dto.responceDTO.PlanResponseDTO;
import com.gym.gymmanagement.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PlanRepository extends JpaRepository <Plan, Long>{


}
