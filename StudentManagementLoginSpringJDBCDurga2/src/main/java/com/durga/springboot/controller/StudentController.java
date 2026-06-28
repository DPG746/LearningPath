package com.durga.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.durga.springboot.model.StudentModel;
import com.durga.springboot.service.StudentService;

import jakarta.validation.Valid;

@Controller
public class StudentController {
	
	private StudentService studentService;

	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}
	
	
	@GetMapping("/addstudents")
	public String addStudents(Model model) {

	    model.addAttribute("studentModel", new StudentModel());

	    return "addStudents";
	}
	
	@PostMapping("/savestudents")
	public String saveStudents( @Valid @ModelAttribute StudentModel studentModel,BindingResult result ) {
		
		if (result.hasErrors()) {
		    return "addStudents";
		}
		studentService.saveStudent(studentModel);
		return "addStudents";
	}
	
	@GetMapping("/viewstudents")
	public String viewStudents(Model model) {
		model.addAttribute("students",studentService.viewStudentsList());
		return "viewStudents";
		
	}
	
	@GetMapping("/search")
	public String searchPages() {
		return "searchStudents";
		
	}
		
	@GetMapping("/searchstudents")
	public String searchStudent(@RequestParam String course, Model model) {
		model.addAttribute("students", studentService.searchByCourse(course));
		return "searchStudents";
		
	}
	
	@GetMapping("/delete")
	public String deletePage() {
		return "deleteStudents";
		
	}
	
	@GetMapping("/deletestudents")
	public String deleteStudents(@RequestParam int id) {
		studentService.deleteStudents(id);
		return "redirect:/viewstudents";
		
	}
	
	
	
	

}
