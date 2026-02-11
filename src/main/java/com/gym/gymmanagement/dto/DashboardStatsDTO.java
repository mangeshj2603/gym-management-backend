package com.gym.gymmanagement.dto;

import lombok.Data;

@Data
public class DashboardStatsDTO {
    private long totalMembers;
    private long totalTrainers;
    private long totalPlans;
    private long totalPayments;
    private long totalEquipment;
    private long todayAttendance;
}
