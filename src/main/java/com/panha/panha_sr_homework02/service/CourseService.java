package com.panha.panha_sr_homework02.service;

import com.panha.panha_sr_homework02.model.entity.Course;
import com.panha.panha_sr_homework02.model.request.CourseRequest;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourse(Integer page, Integer size);

    Course getCourseById(Long id);

    Course saveCourse(CourseRequest courseRequest);

    Course updateCourseById(Long id, CourseRequest courseRequest);

    void deleteCourseById(Long id);
}
