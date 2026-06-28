package com.ved.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class loginController {
	
	
	@GetMapping("/login")
    public String loginpage() {
    	return "login";
    }
	
	@PostMapping("/logindata")
	public String studentlogin(@RequestParam("username") String u,@RequestParam("password") String p) {
		if(u.equals("ved") && p.equals("123")) {
			return "studentReg";
		}else {
		    return "error";
		}
	}
}
