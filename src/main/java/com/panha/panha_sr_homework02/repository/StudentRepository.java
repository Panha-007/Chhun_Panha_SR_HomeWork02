package com.panha.panha_sr_homework02.repository;

import com.panha.panha_sr_homework02.model.entity.Student;
import com.panha.panha_sr_homework02.model.request.StudentRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentRepository {

    @Results(id = "studentMapper",value = {
            @Result(property = "studentId", column = "student_id"),
            @Result(property = "studentName", column = "student_name"),
            @Result(property = "phoneNumber", column = "phone_number"),
            @Result(property = "courses", column = "student_id",many = @Many(select = "com.panha.panha_sr_homework02.repository.StudentCourseRepository.getCourses"))
    })
    @Select("""
    SELECT * FROM students LIMIT #{size} OFFSET #{offSet}
    """)
    List<Student> getAllStudent(int offSet, Integer size);
    @ResultMap("studentMapper")
    @Select("""
    INSERT INTO students VALUES (default,#{studentName},#{email},#{phoneNumber}) RETURNING *
    """)
    Student saveStudent(StudentRequest studentRequest);

    @ResultMap("studentMapper")
    @Select("""
    SELECT * FROM students WHERE student_id = #{id}
    """)
    Student getStudentById(Long id);
    @ResultMap("studentMapper")
    @Select("""
    UPDATE students 
    SET student_name = #{sreq.studentName}, email = #{sreq.email},phone_number = #{sreq.phoneNumber}
    WHERE student_id = #{id} RETURNING *
    """)
    Student updateStudentById(Long id,@Param("sreq") StudentRequest studentRequest);

    @ResultMap("studentMapper")
    @Delete("""
    DELETE FROM students WHERE student_id = #{id}
    """)
    void deleteStudentById(Long id);
}
