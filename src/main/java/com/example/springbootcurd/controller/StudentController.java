package com.example.springbootcurd.controller;

import com.example.springbootcurd.dto.StudentDTO;
import com.example.springbootcurd.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAll(){
        return ResponseEntity.ok(service.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getbyId(@PathVariable int id){
        return ResponseEntity.ok(service.getStudentById(id));
    }

    @PostMapping
    public  ResponseEntity<StudentDTO> create(@Valid @RequestBody StudentDTO dto){
        return ResponseEntity.ok(service.createStudent(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> update(@PathVariable int id,@Valid @RequestBody StudentDTO dto){
        return ResponseEntity.ok(service.updateStudent(id,dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable int id){
        service.deleteStudent(id);
        return ResponseEntity.ok("Deleted Successfully.");
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getStudentCount(){
        long count=service.NoOfStudents();
        return ResponseEntity.ok(count);
    }
}
