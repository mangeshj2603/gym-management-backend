package com.gym.gymmanagement.service;

import com.gym.gymmanagement.Repository.MemberRepository;
import com.gym.gymmanagement.Repository.PaymentRepository;
import com.gym.gymmanagement.dto.requestDTO.PaymentRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.PaymentResponseDTO;
import com.gym.gymmanagement.entity.Member;
import com.gym.gymmanagement.entity.Payment;
import com.gym.gymmanagement.exception.ResourceNotFound;
import com.gym.gymmanagement.mapper.PaymentMapper;
import com.gym.gymmanagement.mapper.PlanMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.security.PublicKey;
import java.util.List;

@Service
public class PaymentService {
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private MemberRepository memberRepository;


    public PaymentResponseDTO create(PaymentRequestDTO dto ){
        Member m= memberRepository.findById(dto.getMemberId()).orElseThrow(()-> new ResourceNotFound("memeber is not present"));
         Payment payment= new Payment();
         payment.setPaymentDate(dto.getPaymentDate());
         payment.setAmount(dto.getAmount());
         payment.setMember(m);
         return PaymentMapper.toDTO(paymentRepository.save(payment));


    }
    public List<PaymentResponseDTO> getAll(){
        return paymentRepository.findAll().stream().map(PaymentMapper::toDTO).toList();
    }
    public PaymentResponseDTO findById(Long id){
        Payment payment=paymentRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFound("payment not found"));
        return PaymentMapper.toDTO(paymentRepository.save(payment));

    }
    public PaymentResponseDTO update(long id ,PaymentRequestDTO dto){
        Payment p =paymentRepository.findById(id).orElseThrow(()-> new ResourceNotFound("payment not found "));

        p.setPaymentDate(dto.getPaymentDate());
        p.setAmount(dto.getAmount());
        return PaymentMapper.toDTO(paymentRepository.save(p));
    }


    public String delete(long id ){
        paymentRepository.deleteById(id);
        return " delete";

    }

}
