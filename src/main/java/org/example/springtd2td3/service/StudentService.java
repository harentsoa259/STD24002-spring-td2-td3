package org.example.springtd2td3.service;

import org.example.springtd2td3.Student;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private final List<Student> studentsInMemory = new ArrayList<>();

    public List<Student> saveAll(List<Student> newStudents) {
        studentsInMemory.addAll(newStudents);
        return new ArrayList<>(studentsInMemory);
    }
}