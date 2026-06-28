package com.ved.springboot.model;

public class Student {

	String name;
	String course;
	String rn;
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
	public String getRn() {
		return rn;
	}
	public void setRn(String rn) {
		this.rn = rn;
	}
	public Student(String name, String course, String rn) {
		super();
		this.name = name;
		this.course = course;
		this.rn = rn;
	}
	
}
