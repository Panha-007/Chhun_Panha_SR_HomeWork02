package com.panha.panha_sr_homework02.repository;

import com.panha.panha_sr_homework02.model.entity.Course;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentCourseRepository {
    @Results(id = "studentCourseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "instructor", column = "instructor_id",one = @One(select = "com.panha.panha_sr_homework02.repository.InstructorRepository.getInstructorById"))

    })
    @Select("""
            SELECT * FROM student_course as sc 
                JOIN students as s ON s.student_id = sc.student_id 
                JOIN courses as c ON c.course_id = sc.course_id
            WHERE s.student_id = #{student_id}
            """)
    List<Course> getCourses(@Param("student_id") int id);
}
