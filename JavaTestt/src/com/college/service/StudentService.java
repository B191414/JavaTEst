package com.college.service;

public class StudentService {

	public StudentService() {
		
	}

	public double calculateDiscountedFee(double courseFee, String department)
	{
		
		if(department.equalsIgnoreCase("IT"))
		{
			return courseFee*0.1;
			
		}
		else
		{
			System.out.println("No Discount");
			return 0;
		}
	}
}
