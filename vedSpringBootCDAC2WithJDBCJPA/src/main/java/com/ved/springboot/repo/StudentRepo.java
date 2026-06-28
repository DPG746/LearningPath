package com.ved.springboot.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ved.springboot.model.Student;

public interface StudentRepo extends JpaRepository<Student, String> {

}