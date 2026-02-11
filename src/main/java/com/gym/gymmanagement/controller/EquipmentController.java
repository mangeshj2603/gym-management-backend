package com.gym.gymmanagement.controller;

import com.gym.gymmanagement.dto.requestDTO.EquipmentRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.EquipmentResponseDTO;
import com.gym.gymmanagement.entity.Equipment;
import com.gym.gymmanagement.service.EquipmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipment")
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    @PostMapping
    public EquipmentResponseDTO create(@RequestBody @Valid EquipmentRequestDTO er) {
        return equipmentService.create(er);
    }

    @GetMapping
    public List<EquipmentResponseDTO> getAll() {
        return equipmentService.getAllEquipments();
    }

    @GetMapping("/search")
    public List<EquipmentResponseDTO> getByName(@RequestParam String name) {
        return equipmentService.findEquipmentByName(name);
    }

    @PutMapping("/{id}")
    public EquipmentResponseDTO update(@PathVariable Long id,
                                       @RequestBody @Valid EquipmentRequestDTO er) {
        return equipmentService.update(id, er);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long  id) {
        return equipmentService.deleteById(id);
    }
}
