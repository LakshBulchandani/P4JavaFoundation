package com.dev.collectionsdemo;

public class Employee implements Comparable<Employee>{

	private int empId;
	private String empName;
	private int age;
	private double salary;
	
	public Employee(int empId, String empName, int age, double salary) {
		this.empId = empId;
		this.empName = empName;
		this.age = age;
		this.salary = salary;
	}

	public int getEmpId() {
		return empId;
	}

	public String getEmpName() {
		return empName;
	}

	public int getAge() {
		return age;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public int compareTo(Employee o) {
		if(this.empId > o.empId)
			return 1;
		else if(this.empId < o.empId)
			return -1;
		else 
			return 0;
	}
	
}
