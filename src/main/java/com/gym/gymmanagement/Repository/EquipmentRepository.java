package com.gym.gymmanagement.Repository;

import com.gym.gymmanagement.entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    public List<Equipment> findByNameContainingIgnoreCase(String name);
    public String  deleteByName(String name);
}
