package com.durga.springboot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Students")
public class StudentModel {
	
	@Id
	private int rollno;
	private String name;
	private String course;
	private double fees;
	
	public StudentModel() {

	}

	public StudentModel(int rollno, String name, String course, double fees) {
		this.rollno = rollno;
		this.name = name;
		this.course = course;
		this.fees = fees;
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public double getFees() {
		return fees;
	}

	public void setFees(double fees) {
		this.fees = fees;
	}
}
