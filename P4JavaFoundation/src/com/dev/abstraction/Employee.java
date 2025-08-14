package com.dev.abstraction;

public abstract class Employee {
	
	protected String empName;
	protected String department;
	protected int noOfHours;
	protected double salary;
	
	
	public Employee(String empName, String department, int noOfHours) {
		super();
		this.empName = empName;
		this.department = department;
		this.noOfHours = noOfHours;
	}
	
	public abstract void calculateSalary();
	
	public void downloadPayslip() {
		System.out.println("Name: "+empName+"\tDepartment: "+department+"\tHours: "+noOfHours+"\tSalary: "+salary);
	}
}