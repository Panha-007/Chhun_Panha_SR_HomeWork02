package com.panha.panha_sr_homework02.repository;

import com.panha.panha_sr_homework02.model.entity.Instructor;
import com.panha.panha_sr_homework02.model.request.InstructorRequest;
import com.panha.panha_sr_homework02.model.response.ApiResponse;
import org.apache.ibatis.annotations.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Mapper
public interface InstructorRepository {

    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId", column = "instructor_id"),
            @Result(property = "instructorName", column = "instructor_name")
    })
    @Select("""
    SELECT * FROM instructors LIMIT #{size} OFFSET #{offSet}
    """)
    List<Instructor> getAllInstructor(Integer offSet, Integer size);
    @Select("""
    SELECT * FROM instructors WHERE instructor_id = #{id}
    """)
    @ResultMap("instructorMapper")
    Instructor getInstructorById( Long id);

    @Select("""
    INSERT INTO instructors VALUES (default,#{req.instructorName},#{req.email}) RETURNING *
    """)
    @ResultMap("instructorMapper")
    Instructor saveInstructor(@Param("req") InstructorRequest instructorRequest);

    @Select("""
           UPDATE instructors
           SET instructor_name = #{req.instructorName}, email = #{req.email} WHERE instructor_id = #{id} RETURNING *
            """)
    @ResultMap("instructorMapper")
    Instructor updateInstructorById(@Param("id") Long id,@Param("req") InstructorRequest instructorRequest);

    @Delete("""
    DELETE FROM instructors WHERE instructor_id = #{id}
    """)
    void deleteInstructorById(Long id);
}
