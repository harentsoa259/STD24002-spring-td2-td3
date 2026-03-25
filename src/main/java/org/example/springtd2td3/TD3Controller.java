package org.example.springtd2td3;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

//@RestController
public class TD3Controller {

    private final List<Student> studentStore = new ArrayList<>();

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(
            @RequestParam(required = false) String name) {

        if (name == null || name.isBlank()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Erreur 400 : le paramètre 'name' est obligatoire");
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Welcome " + name);
    }

    @PostMapping("/students")
    public ResponseEntity<List<Student>> addStudents(
            @RequestBody List<Student> students) {

        try {
            studentStore.addAll(students);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(studentStore);

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getStudents(
            @RequestHeader(value = "Accept", required = false) String acceptHeader) {

        try {
            if (acceptHeader == null || acceptHeader.isBlank()) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .build();
            }

            if (!acceptHeader.equals("text/plain") &&
                    !acceptHeader.equals("application/json")) {
                return ResponseEntity
                        .status(HttpStatus.NOT_IMPLEMENTED)
                        .build();
            }

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(studentStore);

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .build();
        }
    }
}