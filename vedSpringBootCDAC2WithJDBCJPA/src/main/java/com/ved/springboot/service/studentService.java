package com.ved.springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ved.springboot.model.Student;
import com.ved.springboot.repo.StudentRepo;

@Service
public class studentService {

    private final StudentRepo studentRepo;

    public studentService(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    public void saveStudent(Student student) {
        studentRepo.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }
}