package com.durga.springboot.service;

import javax.swing.ListModel;

import org.springframework.stereotype.Service;

import com.durga.springboot.Repository.LoginRepository;
import com.durga.springboot.model.LoginModel;

@Service
public class LoginService {
	
	private LoginRepository loginRepository;

	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}
	
	
	public LoginModel findByUsernameAndPassword(String username, String password) {
		
		return loginRepository.findByUsernameAndPassword(username, password);
		
	}
	
	
}
