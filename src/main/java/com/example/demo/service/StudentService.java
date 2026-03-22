package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.model.Student;

@Service
public class StudentService {

    public Student getStudentById(int id) {
        if (id == 1) {
            return new Student(1, "Shruthi");
        } else {
            return null;
        }
    }
}