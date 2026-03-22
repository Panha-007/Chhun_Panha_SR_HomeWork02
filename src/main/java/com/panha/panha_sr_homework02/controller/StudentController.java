package com.panha.panha_sr_homework02.controller;

import com.panha.panha_sr_homework02.model.entity.Instructor;
import com.panha.panha_sr_homework02.model.entity.Student;
import com.panha.panha_sr_homework02.model.request.StudentRequest;
import com.panha.panha_sr_homework02.model.response.ApiResponse;
import com.panha.panha_sr_homework02.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.apache.ibatis.annotations.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudent(@RequestParam(defaultValue = "1")Integer page, @RequestParam(defaultValue = "10") Integer size) {
        List<Student> students = studentService.getAllStudent(page, size);
        ApiResponse<List<Student>> response = ApiResponse.<List<Student>>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Get all student successfully")
                .payLoad(students)
                .timeStamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> saveStudent(@RequestBody StudentRequest studentRequest){
        Student student = studentService.saveStudent(studentRequest);
        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .success(true)
                .status(HttpStatus.CREATED)
                .message("Created Successfully")
                .payLoad(student)
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("{student-id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable("student-id")Long id){
        Student studentId = studentService.getStudentById(id);
        if (studentId == null){
            ApiResponse<Student> response = ApiResponse.<Student>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("Student id didn't exist")
                    .timeStamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .status(HttpStatus.OK)
                .success(true)
                .message("Get student by id successfully")
                .payLoad(studentId)
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> updateById(@PathVariable("student-id") Long id, @RequestBody StudentRequest studentRequest){
        Student studentId = studentService.getStudentById(id);
        if (studentId == null){
            ApiResponse<Student> response = ApiResponse.<Student>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("Student id didn't exist")
                    .timeStamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        Student student = studentService.updateById(id,studentRequest);
        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .status(HttpStatus.OK)
                .success(true)
                .message("Updated student id successfully")
                .payLoad(student)
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @DeleteMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> deleteStudentById(@Param("student-id") Long id){
        Student studentId = studentService.getStudentById(id);
        if (studentId == null){
            ApiResponse<Student> response = ApiResponse.<Student>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("Student id didn't exist")
                    .timeStamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
      studentService.deleteStudentById(id);
        ApiResponse<Student> response = ApiResponse.<Student>builder()
                .status(HttpStatus.OK)
                .success(true)
                .message("Delete Student By id successfully")
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
