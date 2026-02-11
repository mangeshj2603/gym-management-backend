package com.gym.gymmanagement.controller;

import com.gym.gymmanagement.dto.requestDTO.PaymentRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.PaymentResponseDTO;
import com.gym.gymmanagement.entity.Payment;
import com.gym.gymmanagement.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("payment")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public PaymentResponseDTO create(@RequestBody @Valid PaymentRequestDTO dto) {
        return paymentService.create(dto);
    }

    @GetMapping
    public List<PaymentResponseDTO> getAll() {
        return paymentService.getAll();
    }

    @GetMapping("/{id}")
    public PaymentResponseDTO getPaymentDetailById(@PathVariable Long id) {
        return paymentService.findById(id);

    }

    @PutMapping("/{id}")
    public PaymentResponseDTO updateBYId(@PathVariable Long id, @RequestBody @Valid PaymentRequestDTO dto) {
        return paymentService.update(id, dto);

    }

    @DeleteMapping("/{id}")
    public String  deleteById(@PathVariable Long id){
        return paymentService.delete(id);
    }


}
