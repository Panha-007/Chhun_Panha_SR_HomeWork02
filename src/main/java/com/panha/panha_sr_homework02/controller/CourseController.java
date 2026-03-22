package com.panha.panha_sr_homework02.controller;

import com.panha.panha_sr_homework02.model.entity.Course;
import com.panha.panha_sr_homework02.model.entity.Instructor;
import com.panha.panha_sr_homework02.model.request.CourseRequest;
import com.panha.panha_sr_homework02.model.response.ApiResponse;
import com.panha.panha_sr_homework02.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping()
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourse(@RequestParam(defaultValue = "1") Integer page,
                                                                  @RequestParam(defaultValue = "10") Integer size) {
        List<Course> courses = courseService.getAllCourse(page, size);
        ApiResponse<List<Course>> response = ApiResponse.<List<Course>>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("GET ALL COURSE SUCCESSFULLY")
                .payLoad(courses)
                .timeStamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable("course-id") Long id){
        Course courseId = courseService.getCourseById(id);
        if(courseId == null){
            ApiResponse<Course> response = ApiResponse.<Course>builder()
                    .success(false).status(HttpStatus.NOT_FOUND)
                    .message("Not found course with the given id")
                    .timeStamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true).status(HttpStatus.OK)
                .message("Course fetched successfully")
                .payLoad(courseId)
                .timeStamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<Course>> saveCourse(@RequestBody CourseRequest courseRequest){
        Course course = courseService.saveCourse(courseRequest);
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true).status(HttpStatus.CREATED)
                .message("Course created successfully")
                .payLoad(course).timeStamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> updateCourseById(@PathVariable("course-id") Long id,@RequestBody CourseRequest courseRequest){
        Course courseId = courseService.getCourseById(id);
        if (courseId == null){
            ApiResponse<Course> response = ApiResponse.<Course>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("Instructor id didn't exist")
                    .payLoad(null)
                    .timeStamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        Course course = courseService.updateCourseById(id,courseRequest);
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .status(HttpStatus.OK)
                .success(true)
                .message("Updated successfully")
                .payLoad(course)
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourseById(@PathVariable("course-id") Long id){
        Course courseId = courseService.getCourseById(id);
        if(courseId == null){
            ApiResponse<Course> response = ApiResponse.<Course>builder()
                    .success(false).status(HttpStatus.NOT_FOUND)
                    .message("Not found course with the given id")
                    .timeStamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
         courseService.deleteCourseById(id);
        ApiResponse<Course> response = ApiResponse.<Course>builder()
                .success(true).status(HttpStatus.OK)
                .message("Course Deleted successfully")
                .timeStamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}


