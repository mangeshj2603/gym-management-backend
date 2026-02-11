package com.gym.gymmanagement.controller;

import com.gym.gymmanagement.dto.requestDTO.TrainerRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.TrainerResponseDTO;
import com.gym.gymmanagement.service.TrainerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("trainers")

public class TrainerController {
    @Autowired
    private TrainerService trainerService;


    @PostMapping
    public TrainerResponseDTO create(@RequestBody @Valid TrainerRequestDTO dto) {
        return trainerService.create(dto);

    }

    @GetMapping
    public List<TrainerResponseDTO> getAll() {
        return trainerService.getAll();
    }

    @GetMapping("/{id}")
    public  TrainerResponseDTO findById(@PathVariable Long id){
        return trainerService.getByIdTrainer(id);
    }

    @PutMapping("/{id}")
    public TrainerResponseDTO updateById(@PathVariable Long id, @RequestBody @Valid TrainerRequestDTO dto) {
        return trainerService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id){
        trainerService.deleteById(id);
        return "trainer of id NO  "+ id+"is deleted successfully....";


    }
}
