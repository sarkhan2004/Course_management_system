package com.example.course_management_system.impl;

import com.example.course_management_system.dto.request.StudentRequest;
import com.example.course_management_system.dto.response.StudentResponse;
import com.example.course_management_system.entity.Student;
import com.example.course_management_system.mapper.StudentMapper;
import com.example.course_management_system.repository.StudentRepository;
import com.example.course_management_system.service.StudentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public StudentResponse getStudentById(Long id) {
        return studentRepository.findById(id)
                .map(student -> StudentMapper.toDto(student))
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + id));

    }

    @Override
    public StudentResponse createStudent(StudentRequest studentRequest) {
        Student student = studentRepository.save(StudentMapper.toEntity(studentRequest));
        return StudentMapper.toDto(student);
    }

    @Override
    public StudentResponse updateStudent(Long id, StudentRequest studentRequest) {
        Student student = studentRepository.findById(id).orElseThrow();
        student.setFirstName(studentRequest.getFirstName());
        student.setLastName(studentRequest.getLastName());
        studentRepository.save(student);
        return StudentMapper.toDto(student);
    }

    @Override
    public StudentResponse deleteStudent(Long id) {
        Student student = studentRepository.findById(id).orElseThrow();
        studentRepository.delete(student);
        return StudentMapper.toDto(student);
    }

    @Override
    public StudentResponse enrollCourse(Long studentId, Long courseId) {
        return null;
    }


}
