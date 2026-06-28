package com.durga.springboot.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.durga.springboot.model.StudentModel;

public interface StudentRepository extends JpaRepository<StudentModel, Integer>{

	List<StudentModel> findByCourse(String course);

}
