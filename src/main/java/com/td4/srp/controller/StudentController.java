package com.td4.srp.controller;

import com.td4.srp.ModelStudent.Student;
import com.td4.srp.service.StudentService;
import com.td4.srp.validator.StudentValidator;
import com.td4.srp.exception.BadRequestException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final StudentValidator studentValidator;

    public StudentController(StudentService studentService, StudentValidator studentValidator) {
        this.studentService = studentService;
        this.studentValidator = studentValidator;
    }

    @PostMapping
    public ResponseEntity<List<Student>> createStudents(@RequestBody List<Student> students) {

        studentValidator.validate(students); // laisse l’exception remonter

        List<Student> savedStudents = studentService.saveAll(students);

        return ResponseEntity.ok(savedStudents);
    }
}