package com.durga.springboot.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.durga.springboot.Repository.StudentRepository;
import com.durga.springboot.model.StudentModel;

@Service
public class StudentService {
	private StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}
	
	
	//add
	public void saveStudent(StudentModel studentModel) {
		studentRepository.save(studentModel);
	}
	
	//View
	public List<StudentModel> viewStudentsList(){
		return studentRepository.findAll();
	}
	
	public List<StudentModel> searchByCourse(String course){
		return studentRepository.findByCourse(course);
		
	}
	
	public void deleteStudents(int id) {
		studentRepository.deleteById(id);
		
	}
	 
	
	
}
