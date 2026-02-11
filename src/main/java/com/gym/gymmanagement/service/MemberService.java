package com.gym.gymmanagement.service;

import com.gym.gymmanagement.Repository.MemberRepository;
import com.gym.gymmanagement.Repository.PlanRepository;
import com.gym.gymmanagement.dto.requestDTO.MemberRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.MemberResponseDTO;
import com.gym.gymmanagement.entity.Member;
import com.gym.gymmanagement.entity.Plan;
import com.gym.gymmanagement.exception.ResourceNotFound;
import com.gym.gymmanagement.mapper.MemberMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {
    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private PlanRepository planRepository;




    public MemberResponseDTO create(MemberRequestDTO dto) {

        Plan plan = planRepository.findById(dto.getPlanId())
                .orElseThrow(() -> new ResourceNotFound("Plan not found"));

        Member member = new Member();
        member.setName(dto.getName());
        member.setEmail(dto.getEmail());
        member.setPhone(dto.getPhone());
        member.setJoinDate(dto.getJoinDate());
        member.setPlan(plan);

        Member saved = memberRepository.save(member);
        return MemberMapper.toDTO(saved);
    }

    // ✅ Get All
    public List<MemberResponseDTO> getAll() {
        return memberRepository.findAll()
                .stream()
                .map(MemberMapper::toDTO)
                .toList();
    }

    // ✅ Update
    public MemberResponseDTO update(Long id, MemberRequestDTO dto) {

        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("Member not found"));

        Plan plan = planRepository.findById(dto.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        member.setName(dto.getName());
        member.setEmail(dto.getEmail());
        member.setPhone(dto.getPhone());
        member.setJoinDate(dto.getJoinDate());
        member.setPlan(plan);

        Member updated = memberRepository.save(member);
        return MemberMapper.toDTO(updated);
    }

    // ✅ Delete
    public String delete(Long id) {
        Member member= memberRepository.findById(id).orElseThrow(()-> new ResourceNotFound("member not found"));
        memberRepository.deleteById(id);
        return "Member deleted successfully";
    }
// get by name
public List<MemberResponseDTO> searchByName(String name) {
    List<Member> members = memberRepository.findByNameContainingIgnoreCase(name);

    return members.stream().map(MemberMapper::toDTO).toList();
}


}
