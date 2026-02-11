package com.gym.gymmanagement.dto.responceDTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MemberGrowthDTO {
    private String month;
    private Long count;
}
