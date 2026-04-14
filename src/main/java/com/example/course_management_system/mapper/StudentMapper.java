package com.example.course_management_system.mapper;

import com.example.course_management_system.dto.request.StudentRequest;
import com.example.course_management_system.dto.response.StudentResponse;
import com.example.course_management_system.entity.Student;

public class StudentMapper {

    public static Student toEntity(StudentRequest studentRequest) {
        Student student = new Student();
        student.setFirstName(studentRequest.getFirstName());
        student.setLastName(studentRequest.getLastName());
        student.setEmail(studentRequest.getEmail());
        return student;
    }

    public static StudentResponse toDto(Student student) {
        StudentResponse studentResponse = new StudentResponse();
        studentResponse.setId(student.getId());
        studentResponse.setFirstName(student.getFirstName());
        studentResponse.setLastName(student.getLastName());
        return studentResponse;
    }
}
