package com.dev.encapsulation;

import java.time.LocalDate;

public class Employee1 {

	private int empId;
	private String empName;
	private String designation;
	private double salary;
	private final String companyName = "Deloitte";
	private int age;
	private LocalDate doj;
	
	public LocalDate getDoj() {
		return doj;
	}
	public void setDoj(LocalDate doj) {
		this.doj = doj;
	}
	public Employee1(int empId, String empName, String designation, double salary, int age) {
		//super();
		this.empId = empId;
		this.empName = empName;
		this.designation = designation;
		this.salary = salary;
		if(age >=20 && age <=60)
			this.age = age;
	}
	public Employee1() {
		super();
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public void setAge(int age) {
		if(age >= 20 && age <= 60) {
			this.age = age;
		}
		else {
			System.out.println("Incorrect Age Entered");
		}
	}
	public int getAge() {
		return age;
	}
	public void viewDetails() {
		System.out.println("Emp ID: " + empId + "\tEmp Name: " + empName +"\tAge: "+age+ "\t\tDesignation: " + designation 
		+ "\tSalary: " + salary + "\tCompany Name: " +companyName + "\tDate of Joining: "+doj);  
	}
	public String getCompanyName() {
		return companyName;
	}
	public double getBonus() {
		return this.salary * 0.02;
	}
	public double calculateBonus() {
		if(this.salary <= 500000)
			return (this.salary * 0.02);
		else if(this.salary > 500000 && this.salary <=800000)
			return (this.salary * 0.05);
		else
			return (this.salary * 0.06);
	}
}
