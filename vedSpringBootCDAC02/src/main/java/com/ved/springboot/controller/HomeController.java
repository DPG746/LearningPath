package com.ved.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	@GetMapping({"/","/home"})
	public String HomePageOpner() {
		return "Home";
	}
}
