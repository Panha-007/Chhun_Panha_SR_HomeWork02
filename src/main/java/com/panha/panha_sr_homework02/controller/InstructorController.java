package com.panha.panha_sr_homework02.controller;

import com.panha.panha_sr_homework02.model.entity.Instructor;
import com.panha.panha_sr_homework02.model.request.InstructorRequest;
import com.panha.panha_sr_homework02.model.response.ApiResponse;
import com.panha.panha_sr_homework02.service.InstructorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/instructor")
@RequiredArgsConstructor
public class InstructorController {
    private final InstructorService instructorService;

    @GetMapping()
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructor(@RequestParam(defaultValue = "1" )Integer page, @RequestParam(defaultValue = "10") Integer size){
        List<Instructor> instructors = instructorService.getAllInstructor(page,size);
        ApiResponse<List<Instructor>> response = ApiResponse.<List<Instructor>>builder()
                .success(true).status(HttpStatus.OK)
                .message("Instructors fetched successfully")
                .payLoad(instructors)
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable("instructor-id") Long id){
        Instructor instructor = instructorService.getInstructorById(id);

        if (instructor == null){
           ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                   .status(HttpStatus.NOT_FOUND)
                   .success(false)
                   .message("No instructor found in id given")
                   .payLoad(null)
                   .timeStamp(Instant.now())
                   .build();
           return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);

        }
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .status(HttpStatus.OK)
                .success(true)
                .message("Find by id successfully")
                .payLoad(instructor)
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PostMapping()
  public   ResponseEntity<ApiResponse<Instructor>> saveInstructor(@RequestBody InstructorRequest instructorRequest){
        Instructor instructor =  instructorService.saveInstructor(instructorRequest);
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .success(true)
                .status(HttpStatus.CREATED)
                .message("Created Successfully")
                .payLoad(instructor)
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{instructor-id}")
   public ResponseEntity<ApiResponse<Instructor>> updateInstructorById(@PathVariable("instructor-id") Long id, @RequestBody InstructorRequest instructorRequest){
        Instructor instructorId = instructorService.getInstructorById(id);
        if (instructorId == null){
            ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("Instructor id didn't exist")
                    .payLoad(null)
                    .timeStamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        Instructor instructor = instructorService.updateInstructorById(id,instructorRequest);
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .status(HttpStatus.OK)
                .success(true)
                .message("Updated successfully")
                .payLoad(instructor)
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> deleteInstructorById(@PathVariable("instructor-id")Long id){
        Instructor instructorId = instructorService.getInstructorById(id);
        if(instructorId == null){
          // ResponseEntity<ApiResponse<Instructor>> response =
            ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                    .success(false)
                    .status(HttpStatus.NOT_FOUND)
                    .message("Instructor id that given doesn't exist")
                    .timeStamp(Instant.now())
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        instructorService.deleteInstructorById(id);
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder()
                .success(true)
                .status(HttpStatus.OK)
                .message("Deleted successfully")
                .timeStamp(Instant.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
