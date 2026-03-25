package org.example.springtd2td3.validator;

import org.example.springtd2td3.Student;
import org.example.springtd2td3.exception.BadRequestException;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class StudentValidator {
    public void validate(List<Student> students) {
        for (Student s : students) {
            if (s.getReference() == null || s.getReference().isBlank()) {
                throw new BadRequestException("NewStudent.reference cannot be null");
            }
            if (s.getFirstName() == null || s.getFirstName().isBlank()) {
                throw new BadRequestException("NewStudent.firstName cannot be null");
            }
            if (s.getLastName() == null || s.getLastName().isBlank()) {
                throw new BadRequestException("NewStudent.lastName cannot be null");
            }
        }
    }
}