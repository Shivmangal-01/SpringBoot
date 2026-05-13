package com.example.springbootcurd.repository;

import com.example.springbootcurd.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {
}
