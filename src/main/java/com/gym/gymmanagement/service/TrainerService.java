package com.gym.gymmanagement.service;

import com.gym.gymmanagement.Repository.TrainerRepository;
import com.gym.gymmanagement.dto.requestDTO.TrainerRequestDTO;
import com.gym.gymmanagement.dto.responceDTO.TrainerResponseDTO;
import com.gym.gymmanagement.entity.Trainer;
import com.gym.gymmanagement.exception.ResourceNotFound;
import com.gym.gymmanagement.mapper.TrainerMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrainerService {

    @Autowired
    private TrainerRepository trainerRepository;

    public TrainerResponseDTO create( TrainerRequestDTO trRequest) {

        Trainer t = new Trainer();
        t.setName(trRequest.getName());
        t.setPhone(trRequest.getPhone());
        t.setSpecialization(trRequest.getSpecialization());
//        TrainerMapper t1= new TrainerMapper();  create toDTO static for cll without creating the object

        return TrainerMapper.toDTO(trainerRepository.save(t));
    }


    public List<TrainerResponseDTO> getAll() {
        return trainerRepository.findAll().
                stream().map(TrainerMapper::toDTO)
                .toList();
    }

    public  TrainerResponseDTO getByIdTrainer(Long id ){
        Trainer tr= trainerRepository.findById(id).orElseThrow(()->
                new ResourceNotFound("id of "+ id+"trainer not present "));

        return
                TrainerMapper.toDTO(trainerRepository.save(tr));
    }

    public TrainerResponseDTO update(Long id, TrainerRequestDTO tr) {
        Trainer trainer = trainerRepository.findById(id).
                orElseThrow(() -> new ResourceNotFound("Trainer not fount od id " + id));
        trainer.setName(tr.getName());
        trainer.setPhone(tr.getPhone());
        trainer.setSpecialization(tr.getSpecialization());

        return TrainerMapper.toDTO(trainerRepository.save(trainer));
    }

    public String deleteById(Long id ){

                trainerRepository.deleteById(id);
                return "trainer delete successfully od id NO "+id;
    }
}

