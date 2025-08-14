package com.dev.stringreferencedatatype;

public class Employee {
	//Instance Variables
	private int empId;
	private String empName;
	private final String companyName = "Deloitte";
	private int age;
	private double yearsOfExp;
	
	//Static Variable
	private static double baseSalary = 5.5;
	
	//Non-static method
	public double getSalary() {
		double mulConst = 1.5; //Local Variable
		return (baseSalary + mulConst * yearsOfExp);
	}
	
	public void displayDetails() {
		System.out.println(empId);
		System.out.println(empName);
	}
	
	public static void main(String[] args) {
		
		//Local Variables
		int num1 = 10;
		int num2 = 20;
		//Reference Variable
		Employee emp;
		
		//Object Creation
		Employee emp1 = new Employee();
		emp1.empId = 111;
		emp1.empName = "Smith";
		emp1.displayDetails();
		
		Employee emp2 = new Employee();
		emp2.empName = "Smith";
		emp2.getSalary();
		
		
	}

}
