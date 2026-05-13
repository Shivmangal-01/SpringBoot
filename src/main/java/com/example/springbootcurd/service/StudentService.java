package com.example.springbootcurd.service;

import com.example.springbootcurd.dto.StudentDTO;

import java.util.List;

public interface StudentService {
    List<StudentDTO> getAllStudents();
    StudentDTO getStudentById(int id);
    StudentDTO createStudent(StudentDTO dto);
    StudentDTO updateStudent(int id,StudentDTO dto);
    void deleteStudent(int id);
    long NoOfStudents();
}
