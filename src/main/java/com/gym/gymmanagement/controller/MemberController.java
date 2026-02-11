package com.gym.gymmanagement.controller;

import com.gym.gymmanagement.dto.requestDTO.MemberRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.MemberResponseDTO;
import com.gym.gymmanagement.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberService memberservice;

    @PostMapping
    public MemberResponseDTO create(@Valid @RequestBody MemberRequestDTO dto) {
        return memberservice.create(dto);
    }

    @GetMapping
    public List<MemberResponseDTO> getAll() {
        return memberservice.getAll();
    }

    @PutMapping("/{id}")
    public MemberResponseDTO update(@PathVariable Long id,
                                    @Valid @RequestBody MemberRequestDTO dto) {
        return memberservice.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return memberservice.delete(id);
    }

    @GetMapping("{search}")
    public List< MemberResponseDTO> getById(@RequestParam String name){
        return memberservice.searchByName(name);
    }

}
