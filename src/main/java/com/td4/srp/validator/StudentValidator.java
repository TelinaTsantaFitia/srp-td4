package com.td4.srp.validator;

import com.td4.srp.exception.BadRequestException;
import com.td4.srp.ModelStudent.Student;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class StudentValidator {

    public void validate(List<Student> students) {
        for (Student s : students) {

            if (s.getReference() == null || s.getReference().isBlank()) {
                throw new BadRequestException("reference is required");
            }

            if (s.getFirstName() == null || s.getFirstName().isBlank()) {
                throw new BadRequestException("firstName is required");
            }

            if (s.getLastName() == null || s.getLastName().isBlank()) {
                throw new BadRequestException("lastName is required");
            }
        }
    }
}