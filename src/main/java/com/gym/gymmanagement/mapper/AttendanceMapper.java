package com.gym.gymmanagement.mapper;

import com.gym.gymmanagement.dto.responceDTO.AttendanceResponseDTO;
import com.gym.gymmanagement.entity.Attendance;
import lombok.Data;

@Data
public class AttendanceMapper {
    public static AttendanceResponseDTO toDTO(Attendance attendance) {

        AttendanceResponseDTO attendanceResponseDTO = new AttendanceResponseDTO();
        attendanceResponseDTO.setId(attendance.getId());
        attendanceResponseDTO.setDate(attendance.getDate());
        attendanceResponseDTO.setCheckInTime(attendance.getCheckInTime());
        attendanceResponseDTO.setCheckOutTime(attendance.getCheckOutTime());
        attendanceResponseDTO.setMember(MemberMapper.toDTO(attendance.getMember()));
        return attendanceResponseDTO;

    }
}
