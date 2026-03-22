package com.panha.panha_sr_homework02.service;

import com.panha.panha_sr_homework02.model.entity.Instructor;
import com.panha.panha_sr_homework02.model.request.InstructorRequest;
import com.panha.panha_sr_homework02.model.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


public interface InstructorService {
    List<Instructor> getAllInstructor(Integer page, Integer size);

    Instructor getInstructorById(Long id);


    Instructor saveInstructor(InstructorRequest instructorRequest);

    Instructor updateInstructorById(Long id, InstructorRequest instructorRequest);

//    ResponseEntity<ApiResponse<Instructor>> deleteInstructorById(Long id);
    void deleteInstructorById(Long id);
}
