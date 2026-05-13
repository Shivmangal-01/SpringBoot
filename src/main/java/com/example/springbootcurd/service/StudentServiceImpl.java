package com.example.springbootcurd.service;


import com.example.springbootcurd.dto.StudentDTO;
import com.example.springbootcurd.entity.Student;
import com.example.springbootcurd.exception.ResourceNotFoundException;
import com.example.springbootcurd.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Service
public class StudentServiceImpl implements StudentService{
    private static final Logger  logger= LoggerFactory.getLogger(StudentServiceImpl.class);

    private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) {
        this.repo = repo;
    }

    //convert entity to DTO
    private StudentDTO mapToDto(Student student){
        return new StudentDTO(student.getId(), student.getName(), student.getEmail());
    }

    //convert DTO to Entity
    private Student mapToEntity(StudentDTO dto){
        Student student=new Student();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        return student;
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        logger.info("Fetching all students");
        return  repo.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    @Override
    public StudentDTO getStudentById(int id) {
        logger.info("Fetching student {}",id);
        Student student=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Student with id "+id+" is not present"));
        return mapToDto(student);
    }

    @Override
    public StudentDTO createStudent(StudentDTO dto) {
        logger.info("Creating student {} ",dto.getName());
        Student saved=repo.save(mapToEntity(dto));
        return mapToDto(saved);
    }

    @Override
    public StudentDTO updateStudent(int id, StudentDTO dto) {
        logger.info("Updating student {} ",id);
        Student student=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Student not found"));
        student.setName((dto.getName()));
        student.setEmail(dto.getEmail());
        return  mapToDto(repo.save(student));
    }

    @Override
    public void deleteStudent(int id) {
        logger.info("Deleting student {} ",id);
        Student student=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Student not found"));
        repo.delete(student);
    }

    @Override
    public long NoOfStudents() {
        return  repo.count();
    }
}
