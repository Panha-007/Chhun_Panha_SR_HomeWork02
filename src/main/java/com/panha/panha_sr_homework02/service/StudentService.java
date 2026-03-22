package com.panha.panha_sr_homework02.service;

import com.panha.panha_sr_homework02.model.entity.Student;
import com.panha.panha_sr_homework02.model.request.StudentRequest;

import java.util.List;

public interface StudentService {

    List<Student> getAllStudent(Integer page, Integer size);

    Student saveStudent(StudentRequest studentRequest);

    Student getStudentById(Long id);

    Student updateById(Long id, StudentRequest studentRequest);

    void deleteStudentById(Long id);
}
