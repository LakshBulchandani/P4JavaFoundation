package com.dev.classandobjects;

public class Employee {
	
	//Default Constructor
	
	public Employee() {
		System.out.println("I am a Default Constructor");
	}
	
	//Attributes
	int empId;
	String empName;
	
	public Employee(int empId) {
		this.empId = empId;
	}
	
	public Employee(String empName) {
		this.empName = empName;
	}
	
	
	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}

	//Methods
	public void viewEmpDetails() {
		System.out.println(empId + ":" + empName);
	}
	
}
