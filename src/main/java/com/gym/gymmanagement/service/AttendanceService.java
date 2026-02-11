package com.gym.gymmanagement.service;

import com.gym.gymmanagement.Repository.AttendanceRepository;
import com.gym.gymmanagement.Repository.MemberRepository;
import com.gym.gymmanagement.dto.requestDTO.AttendanceRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.AttendanceResponseDTO;
import com.gym.gymmanagement.entity.Attendance;
import com.gym.gymmanagement.entity.Member;
import com.gym.gymmanagement.exception.ResourceNotFound;
import com.gym.gymmanagement.mapper.AttendanceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceService {
    @Autowired
    private AttendanceRepository attendanceRepository;


    @Autowired
    private MemberRepository memberRepository;


    public AttendanceResponseDTO save(AttendanceRequestDTO attendencedto) {

        Member member = memberRepository.findById(attendencedto.getMemberId()).
                orElseThrow(() -> new ResourceNotFound("member not found"));
        Attendance attendance = new Attendance();
        attendance.setDate(attendencedto.getDate());
        attendance.setCheckOutTime(attendencedto.getCheckOutTime());
        attendance.setCheckInTime(attendencedto.getCheckInTime());

        attendance.setMember(member);
        Attendance saved = attendanceRepository.save(attendance);
        return AttendanceMapper.toDTO(saved);
    }

    public List<AttendanceResponseDTO> getAll() {

        return attendanceRepository.findAll()
                .stream().map(AttendanceMapper::toDTO).toList();

    }

    public AttendanceResponseDTO findById(Long id) {
        Attendance a = attendanceRepository.findById(id).orElseThrow(() ->
                new ResourceNotFound("Member not found for TRacking theire Attendance "));
        return AttendanceMapper.toDTO(a);

    }

    public AttendanceResponseDTO updateById(Long id, AttendanceRequestDTO arr) {
        Attendance a = attendanceRepository.findById(id).orElseThrow(() ->
                new ResourceNotFound("Member not found for TRacking theire Attendance "));

        Member m =memberRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFound("membee not found"));

        a.setDate(arr.getDate());
        a.setCheckInTime(arr.getCheckInTime());
        a.setCheckOutTime(arr.getCheckOutTime());
        return AttendanceMapper.toDTO(attendanceRepository.save(a));
    }
    public String  deleteById(Long id){
        Attendance a = attendanceRepository.findById(id).
                orElseThrow(()-> new ResourceNotFound("member not found "));
         attendanceRepository.deleteById(id);
         return "Attendance delete Successfully";
    }
}
