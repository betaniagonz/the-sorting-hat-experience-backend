package com.hogwarts.sorting.controller;

import com.hogwarts.sorting.dto.AssignWandRequest;
import com.hogwarts.sorting.dto.CreateStudentRequest;
import com.hogwarts.sorting.dto.StudentResponse;
import com.hogwarts.sorting.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/students")
    public ResponseEntity<StudentResponse> createStudent(@Valid @RequestBody CreateStudentRequest request) {
        StudentResponse response = studentService.createStudent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<StudentResponse> getStudent(@PathVariable Long id) {
        StudentResponse response = studentService.getStudent(id);
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/students/{id}/wand")
    public ResponseEntity<StudentResponse> assignWand(
            @PathVariable Long id,
            @Valid @RequestBody AssignWandRequest request) {
        StudentResponse response = studentService.assignWand(id, request.getWandId());
        return ResponseEntity.ok(response);
    }
}
