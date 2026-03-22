package com.panha.panha_sr_homework02.repository;

import com.panha.panha_sr_homework02.model.entity.Course;
import com.panha.panha_sr_homework02.model.entity.Student;
import com.panha.panha_sr_homework02.model.request.CourseRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CourseRepository {

    @Results(id = "courseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "instructor", column = "instructor_id",one = @One(select = "com.panha.panha_sr_homework02.repository.InstructorRepository.getInstructorById"))

    })
    @Select("""
    SELECT * FROM courses LIMIT #{size} OFFSET #{offSet}
    """)
    List<Course> getAllCourse(int offSet, Integer size);


    @Select("""
    SELECT * FROM courses WHERE course_id = #{id}
    """)
    @ResultMap("courseMapper")
    Course getCourseById(Long id);


    @ResultMap("courseMapper")
    @Select("""
    INSERT INTO courses (course_id,course_name,description,instructor_id) VALUES (default, #{courseName}, #{description},#{instructorId})RETURNING *
    """)
    Course saveCourse(CourseRequest courseRequest);

    @ResultMap("courseMapper")
    @Select("""
    UPDATE courses SET course_name = #{req.courseName}, description = #{req.description}, instructor_id = #{req.instructorId}
    WHERE course_id = #{id}
    """)
    Course updateCourseById( Long id, @Param("req") CourseRequest courseRequest);

    @ResultMap("courseMapper")
    @Select("""
    DELETE FROM courses WHERE course_id = #{id}
    """)
    void deleteCourseById(Long id);


}
