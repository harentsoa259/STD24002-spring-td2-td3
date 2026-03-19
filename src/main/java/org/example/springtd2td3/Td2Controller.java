package org.example.springtd2td3;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

//@RestController
public class Td2Controller {

    private final List<Student> studentStore = new ArrayList<>();

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(@RequestParam String name) {
        return ResponseEntity.ok("Welcome " + name);
    }

    @PostMapping("/students")
    public ResponseEntity<String> addStudents(@RequestBody List<Student> students) {
        studentStore.addAll(students);

        String names = studentStore.stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .collect(Collectors.joining(", "));

        return ResponseEntity.ok(names);
    }

    @GetMapping(value = "/students", produces = "text/plain;charset=UTF-8")
    public ResponseEntity<String> getStudents(
            @RequestHeader(value = "Accept", defaultValue = "text/plain") String acceptHeader) {

        if (!acceptHeader.equals("text/plain")) {
            return ResponseEntity
                    .status(415)
                    .body("Format non supporté");
        }

        String names = studentStore.stream()
                .map(s -> s.getFirstName() + " " + s.getLastName())
                .collect(Collectors.joining(", "));

        return ResponseEntity.ok(names);
    }
}