package com.dev.abstraction;

public class FullTimeEmployee extends Employee {

	public FullTimeEmployee(String empName, String department, int noOfHours) {
		super(empName, department, noOfHours);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void calculateSalary() {
		super.salary = super.noOfHours * 1000 > 40000 ? super.noOfHours * 1000 : 40000;
	}
}