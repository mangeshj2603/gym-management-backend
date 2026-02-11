package com.gym.gymmanagement.mapper;

import com.gym.gymmanagement.dto.responceDTO.PaymentResponseDTO;
import com.gym.gymmanagement.entity.Member;
import com.gym.gymmanagement.entity.Payment;
import lombok.Data;

@Data
public class PaymentMapper {
    public static PaymentResponseDTO toDTO(Payment p) {
        PaymentResponseDTO pay = new PaymentResponseDTO();
        pay.setId(p.getId());
        pay.setAmount(p.getAmount());
        pay.setPaymentDate(p.getPaymentDate());
        pay.setMember(MemberMapper.toDTO(p.getMember()));


        return pay;

    }


}
