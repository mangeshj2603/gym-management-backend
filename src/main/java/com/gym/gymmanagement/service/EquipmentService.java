package com.gym.gymmanagement.service;

import com.gym.gymmanagement.Repository.EquipmentRepository;
import com.gym.gymmanagement.dto.requestDTO.EquipmentRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.EquipmentResponseDTO;
import com.gym.gymmanagement.entity.Equipment;
import com.gym.gymmanagement.exception.ResourceNotFound;
import com.gym.gymmanagement.mapper.EquipmentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipmentService {


    @Autowired
    private EquipmentRepository equipmentRepository;

    public EquipmentResponseDTO create(EquipmentRequestDTO er) {
        Equipment equipment = new Equipment();
        equipment.setCategory(er.getCategory());
        equipment.setName(er.getName());
        equipment.setStatus(er.getStatus());
        equipment.setQuantity(er.getQuantity());


        return EquipmentMapper.toDTO(equipmentRepository.save(equipment));

    }

    public List<EquipmentResponseDTO> getAllEquipments() {
        return equipmentRepository.findAll().stream().map(EquipmentMapper::toDTO).toList();


    }

    public EquipmentResponseDTO update(Long id, EquipmentRequestDTO er) {


        Equipment e = equipmentRepository.findById(id).orElseThrow(() -> new ResourceNotFound("equipment is  not present "));

        e.setName(er.getName());
        e.setCategory(er.getCategory());
        e.setQuantity(er.getQuantity());
        e.setStatus(er.getStatus());
        return EquipmentMapper.toDTO(equipmentRepository.save(e));
    }

    public String deleteById(Long id) {

        Equipment e = equipmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Equipment not found"));

        equipmentRepository.delete(e);

        return "Deleted successfully";
    }



    public List <EquipmentResponseDTO >findEquipmentByName(String name) {
        List<Equipment> e = equipmentRepository.findByNameContainingIgnoreCase(name);

        return e.stream().map(EquipmentMapper::toDTO).toList();
}}