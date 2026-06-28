package com.durga.springboot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.durga.springboot.model.LoginModel;

public interface LoginRepository extends JpaRepository<LoginModel, String> {

	
	 LoginModel findByUsernameAndPassword(String username, String password);
}
