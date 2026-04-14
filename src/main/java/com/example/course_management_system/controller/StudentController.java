package com.example.course_management_system.controller;

import com.example.course_management_system.dto.request.StudentRequest;
import com.example.course_management_system.dto.response.StudentResponse;
import com.example.course_management_system.entity.Student;
import com.example.course_management_system.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(@Valid @RequestBody StudentRequest student) {
        return ResponseEntity.ok(studentService.createStudent(student));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(@PathVariable Long id,@Valid @RequestBody StudentRequest student) {
        return ResponseEntity.ok(studentService.updateStudent(id, student));
    }

    @DeleteMapping
    public ResponseEntity<StudentResponse> deleteStudent(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.deleteStudent(id));
    }

    @PutMapping("{studentId}/courses/{courseId}")
    public ResponseEntity<StudentResponse> enrollCourse(@PathVariable Long studentId, @PathVariable Long courseId) {
        return ResponseEntity.ok(studentService.enrollCourse(studentId, courseId ));
    }

}
