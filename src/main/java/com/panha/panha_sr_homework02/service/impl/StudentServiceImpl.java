package com.panha.panha_sr_homework02.service.impl;

import com.panha.panha_sr_homework02.model.entity.Student;
import com.panha.panha_sr_homework02.model.request.StudentRequest;
import com.panha.panha_sr_homework02.repository.CourseRepository;
import com.panha.panha_sr_homework02.repository.StudentRepository;
import com.panha.panha_sr_homework02.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;


    @Override
    public List<Student> getAllStudent(Integer page, Integer size) {
        int offSet = (page-1)*size;
        return studentRepository.getAllStudent(offSet,size);
    }

    @Override
    public Student saveStudent(StudentRequest studentRequest) {
        return studentRepository.saveStudent(studentRequest);
    }

    @Override
    public Student getStudentById(Long id) {
        return studentRepository.getStudentById(id);
    }

    @Override
    public Student updateById(Long id, StudentRequest studentRequest) {
        return studentRepository.updateStudentById(id,studentRequest);
    }

    @Override
    public void deleteStudentById(Long id) {
         studentRepository.deleteStudentById(id);
    }
}
