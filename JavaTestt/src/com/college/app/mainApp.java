package com.college.app;
import java.util.*;

import com.college.model.*;
import com.college.service.StudentService;



public class mainApp {

	
	public static void main(String[] args)
	{
		
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Student Name : ");
		String name=sc.nextLine();
		
		System.out.println("Enter Student Age : ");
		int age=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Contact Number : ");
		String contactNumber=sc.nextLine();
		
		Person p=new Person(name,age,contactNumber);
		
		System.out.println("Enter Student ID : ");
		int studentId=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Department : ");
		String department=sc.nextLine();
		
		System.out.println("Enter Course Name : ");
		String courseName=sc.nextLine();
		
		Student s=new Student(studentId,department,courseName);
		
		System.out.println("Enter Course Fee : ");
		double courseFee=sc.nextDouble();
		Course c=new Course();
		c.setCourseFee(courseFee);
		sc.close();
		
		System.out.println("==========================");
		System.out.println("....Student details..");
		
		System.out.println("Name :"+p.getName());
		System.out.println("Age :"+p.getAge());
		System.out.println("ContactNumber :"+p.getContactNumber());
		s.Display();
		double fee=c.getCourseFee();
		System.out.println("Original Fee :"+fee);
		
		StudentService ss=new StudentService();
		double dis=ss.calculateDiscountedFee(courseFee,department);
		
		
		System.out.println("Discount :"+dis);
		System.out.println("Total Payable Amount :"+(fee-dis));
		
		System.out.println("**************   THANK YOU   **********");
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
