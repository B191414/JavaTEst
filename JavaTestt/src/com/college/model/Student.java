package com.college.model;

public class Student extends Person {
	
	int studentId;
	String department;
	String courseName;

	public Student() {
		
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public Student(int studentId, String department, String courseName) {
		super();
		this.studentId = studentId;
		this.department = department;
		this.courseName = courseName;
	}
	
	public void Display()
	{
		System.out.println("Student Id : "+studentId);
		System.out.println("Student Department : "+department);
		System.out.println("Student course : "+courseName);
	}
	

}
