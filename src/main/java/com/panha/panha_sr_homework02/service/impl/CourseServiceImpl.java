package com.panha.panha_sr_homework02.service.impl;

import com.panha.panha_sr_homework02.model.entity.Course;
import com.panha.panha_sr_homework02.model.request.CourseRequest;
import com.panha.panha_sr_homework02.repository.CourseRepository;
import com.panha.panha_sr_homework02.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    @Override
    public List<Course> getAllCourse(Integer page, Integer size) {
        int offSet = (page-1)*size;
        return courseRepository.getAllCourse(offSet,size);
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.getCourseById(id);
    }

    @Override
    public Course saveCourse(CourseRequest courseRequest) {
        return courseRepository.saveCourse(courseRequest);
    }

    @Override
    public Course updateCourseById(Long id, CourseRequest courseRequest) {
        return courseRepository.updateCourseById(id,courseRequest);
    }

    @Override
    public void deleteCourseById(Long id) {
        courseRepository.deleteCourseById(id);
    }
}
