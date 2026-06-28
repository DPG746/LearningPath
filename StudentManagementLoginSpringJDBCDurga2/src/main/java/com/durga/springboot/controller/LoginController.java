package com.durga.springboot.controller;

import java.lang.invoke.StringConcatFactory;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.durga.springboot.model.LoginModel;
import com.durga.springboot.service.LoginService;

@Controller
public class LoginController {
	
	private LoginService loginService;

	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}
	
	
	
	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}
	
	@PostMapping("/loginstudents")
	public String loginStudent(@RequestParam String username, @RequestParam String password) {
		LoginModel usr= loginService.findByUsernameAndPassword(username, password);
		if(usr!=null) {
			return "redirect:/studenthome";
		}else {
			return "loginStudents";
		}
	
	}
	
	@GetMapping("/studenthome")
	public String studentHome() {
	    return "studentHome";
	}
	
	
}
