package com.ved.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;

import com.ved.springboot.model.Student;
import com.ved.springboot.service.studentService;

@Controller
public class StudentController {

    private final studentService sv;

    public StudentController(studentService sv) {
        this.sv = sv;
    }

    @PostMapping("/studentdata")
    public String studentdata(@RequestParam("srn") String rn,
                              @RequestParam("sname") String name,
                              @RequestParam("scourse") String course,
                              Model model) {

        Student student = new Student(rn, name, course);

        sv.saveStudent(student);

        model.addAttribute("slist", sv.getAllStudents());

        return "regSuccess";
    }

    @GetMapping("/studentRegAgain")
    public String studentRegAgain() {
        return "studentReg";
    }
}