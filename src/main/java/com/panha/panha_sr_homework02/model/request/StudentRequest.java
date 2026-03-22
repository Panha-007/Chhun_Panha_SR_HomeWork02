package com.panha.panha_sr_homework02.model.request;

import com.panha.panha_sr_homework02.model.entity.Course;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequest {
    private String studentName;
    private String email;
    private String phoneNumber;
//    private List<Course> courses;
    private List<Integer> courseId;
}
