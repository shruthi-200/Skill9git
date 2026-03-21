package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import com.example.demo.exception.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        // Invalid input (non-number)
        if (!id.matches("\\d+")) {
            throw new InvalidInputException("Student ID must be a number");
        }

        int studentId = Integer.parseInt(id);

        Student student = service.getStudentById(studentId);

        if (student == null) {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }

        return student;
    }
}