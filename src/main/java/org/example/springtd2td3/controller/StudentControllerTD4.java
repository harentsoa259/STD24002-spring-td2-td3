package org.example.springtd2td3.controller;

import org.example.springtd2td3.Student;
import org.example.springtd2td3.service.StudentService;
import org.example.springtd2td3.validator.StudentValidator;
import org.example.springtd2td3.exception.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/td4")
public class StudentControllerTD4 {

    private final StudentService studentService;
    private final StudentValidator studentValidator;

    public StudentControllerTD4(StudentService studentService, StudentValidator studentValidator) {
        this.studentService = studentService;
        this.studentValidator = studentValidator;
    }

    @PostMapping("/students")
    public ResponseEntity<?> createStudents(@RequestBody List<Student> newStudents) {
        try {
            studentValidator.validate(newStudents);
            List<Student> result = studentService.saveAll(newStudents);

            return ResponseEntity.ok(result);

        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .header("Content-Type", "text/plain")
                    .body(e.getMessage());
        }
    }
}