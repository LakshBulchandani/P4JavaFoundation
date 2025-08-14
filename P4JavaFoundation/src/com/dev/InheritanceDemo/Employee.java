package com.dev.InheritanceDemo;

public class Employee {
	private String name;
	private double salary;
	
	public Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}
	
	public void displayInfo() {
		System.out.println("Name: " + name + "\tSalary: " +salary);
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
