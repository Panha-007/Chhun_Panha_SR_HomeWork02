package com.panha.panha_sr_homework02.service.impl;

import com.panha.panha_sr_homework02.model.entity.Instructor;
import com.panha.panha_sr_homework02.model.request.InstructorRequest;
import com.panha.panha_sr_homework02.repository.InstructorRepository;
import com.panha.panha_sr_homework02.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class InstructorServiceImpl implements InstructorService {
    private final InstructorRepository instructorRepository;
    @Override
    public List<Instructor> getAllInstructor(Integer page, Integer size) {
        Integer offSet = (page - 1) * size;
        return instructorRepository.getAllInstructor(offSet,size);
    }

    @Override
    public Instructor getInstructorById(Long id) {
        return instructorRepository.getInstructorById(id);
    }

    @Override
    public Instructor saveInstructor(InstructorRequest instructorRequest) {
        return instructorRepository.saveInstructor(instructorRequest);
    }

    @Override
    public Instructor updateInstructorById(Long id, InstructorRequest instructorRequest) {
       return instructorRepository.updateInstructorById(id,instructorRequest);
    }

    @Override
    public void deleteInstructorById(Long id) {
        instructorRepository.deleteInstructorById(id);
    }


}
