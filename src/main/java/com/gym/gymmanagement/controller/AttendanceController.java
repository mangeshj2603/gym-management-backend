package com.gym.gymmanagement.controller;


import com.gym.gymmanagement.dto.requestDTO.AttendanceRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.AttendanceResponseDTO;

import com.gym.gymmanagement.service.AttendanceService;
import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("attendance")
public class AttendanceController {


    @Autowired
    private AttendanceService attendanceService;


    @PostMapping
    public AttendanceResponseDTO create (@RequestBody @Valid AttendanceRequestDTO attendance){
        return attendanceService.save(attendance);
    }
    @GetMapping
    public List<AttendanceResponseDTO> getAll(){
        return attendanceService.getAll();
    }
    @GetMapping("/{id}")
    public  AttendanceResponseDTO findById(@PathVariable Long id){
        return attendanceService.findById(id);

    }
    @DeleteMapping("/{id}")
    public String deletanceAttendanceById(@PathVariable Long id)
    {
      return   attendanceService.deleteById(id);

    }
    @PutMapping("/{id}")
    public AttendanceResponseDTO updateAttendById(@PathVariable Long id,@RequestBody AttendanceRequestDTO ar){
        return attendanceService.updateById(id,ar);

    }


}
