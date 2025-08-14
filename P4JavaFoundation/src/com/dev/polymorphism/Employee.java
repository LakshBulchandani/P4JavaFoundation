package com.dev.polymorphism;

import java.time.LocalDate;
import java.util.Objects;

public class Employee {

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
	
	public Employee(int empId, String empName, String designation, double salary, int age, LocalDate doj) {
		this.empId = empId;
		this.empName = empName;
		this.designation = designation;
		this.salary = salary;
		this.age = age;
		this.doj = doj;
	}
	public Employee() {
		empId = 111;
	}
	public Employee(String empName) {
		this();
		this.empName = empName;
	}
	public Employee(String designation, double salary) {
		this();
		this.designation = designation;
		this.salary = salary;
	}
	
	public Employee(String empName, String designation, double salary) {
		this(empName);
		this.designation = designation;
		this.salary = salary;
	}
	
	public void viewDetails() {
		System.out.println("Emp ID: " + empId + "\tEmp Name: " + empName +"\tAge: "+age+ "\t\tDesignation: " + designation 
		+ "\tSalary: " + salary + "\tCompany Name: " +companyName + "\tDate of Joining: "+doj);  
	}
	@Override
	public boolean equals(Object obj) {
		if(this==obj)
			return true;
		else if(obj == null)
			return false;
		else if(getClass() != obj.getClass())
			return false;
		Employee otherObj = (Employee)obj;
		return Objects.equals(empId, otherObj.empId)&& 
				Objects.equals(empName, otherObj.empName) &&
				Objects.equals(salary, otherObj.salary)&&
				Objects.equals(age, otherObj.age) &&
				Objects.equals(designation, otherObj.designation)&&
				Objects.equals(doj, otherObj.doj);
	}
	@Override
	public String toString() {
		
		return empId + " " + empName +" "+age+ " " + designation 
				+ " " + salary + " " +companyName + " "+doj; 
		
	}
	@Override
	public int hashCode() {
		//return Objects.hash(empId);
		//return empId;
		//return Objects.hash(empId, empName, doj, designation);
		return empId*20 + empName.hashCode();
		}
	
	

}