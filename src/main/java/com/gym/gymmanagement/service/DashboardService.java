package com.gym.gymmanagement.service;

import com.gym.gymmanagement.Repository.*;
import com.gym.gymmanagement.dto.DashboardStatsDTO;
import com.gym.gymmanagement.dto.responceDTO.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.time.Month;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private TrainerRepository trainerRepository;
    @Autowired
    private PlanRepository planRepository;
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private EquipmentRepository equipmentRepository;
    @Autowired
    private  AttendanceRepository attendanceRepository;

    public DashboardStatsDTO getStats() {
        DashboardStatsDTO dto = new DashboardStatsDTO();
        dto.setTotalMembers(memberRepository.count());
        dto.setTotalTrainers(trainerRepository.count());
        dto.setTotalPlans(planRepository.count());
        dto.setTotalPayments(paymentRepository.count());
        dto.setTotalEquipment(equipmentRepository.count());
        // Today's Attendance Count
        LocalDate today = LocalDate.now();
        long todayCount = attendanceRepository.countByDate(today);
        dto.setTodayAttendance(todayCount);
        return dto;
    }
}
