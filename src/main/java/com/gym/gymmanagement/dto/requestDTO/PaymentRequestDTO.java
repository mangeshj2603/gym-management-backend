package com.gym.gymmanagement.dto.requestDTO;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;
@Data
public class PaymentRequestDTO {


        @NotNull
        @Positive
        private double amount;

        private LocalDate paymentDate;

        private Long memberId;
    }

