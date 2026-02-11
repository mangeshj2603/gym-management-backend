package com.gym.gymmanagement.dto.requestDTO;

import com.gym.gymmanagement.entity.Member;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class AttendanceRequestDTO {

    private LocalDate date;
    @NotNull(message = "checkIn  is required")
    private LocalTime checkInTime;
    @NotNull(message = "check out time required")
    private LocalTime checkOutTime;
    @NotNull
    private Long memberId;

}
