package com.dev.abstraction;

public class PartTimeEmployee extends Employee {

	public PartTimeEmployee(String empName, String department, int noOfHours) {
		super(empName, department, noOfHours);
		
	}

	@Override
	public void calculateSalary() {
		super.salary = super.noOfHours * 750;
	}
}