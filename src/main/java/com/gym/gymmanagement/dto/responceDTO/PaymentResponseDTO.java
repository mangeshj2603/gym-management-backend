package com.gym.gymmanagement.dto.responceDTO;

import lombok.Data;

import java.time.LocalDate;
@Data
public class PaymentResponseDTO {

    private Long id;
    private double amount;
    private LocalDate paymentDate;
    private MemberResponseDTO member;

}
