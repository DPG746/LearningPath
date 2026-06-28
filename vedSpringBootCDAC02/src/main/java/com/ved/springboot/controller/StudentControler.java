package com.ved.springboot.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ved.springboot.model.Student;

@Controller
public class StudentControler {
	
	List<Student> l=new ArrayList<>();
	@PostMapping("/studentdata")
	public String studentdataa(@RequestParam("srn") String rn,@RequestParam("sname") String name,@RequestParam("scourse") String course,Model model) {
		if(rn!=null && name!=null && course!=null) {
			Student s=new Student(rn,name,course);
			
			l.add(s);
			
			model.addAttribute("slist", l);
		
		return "regSuccess";
		}
	
	return "failreg";
	}
	
	@GetMapping("/studentRegAgain")
	public String jj() {
		return "studentReg";
	}
}
