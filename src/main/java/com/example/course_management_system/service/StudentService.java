package com.example.course_management_system.service;


import com.example.course_management_system.dto.request.StudentRequest;
import com.example.course_management_system.dto.response.StudentResponse;

public interface StudentService {

    StudentResponse getStudentById(Long id);

    StudentResponse createStudent(StudentRequest studentRequest);

    StudentResponse updateStudent(Long id, StudentRequest studentRequest);

    StudentResponse deleteStudent(Long id);

    StudentResponse enrollCourse(Long studentId, Long courseId);
}
