package com.dev.polymorphism;

import java.time.LocalDate;

public class TestConstructorOverloading {

	public static void main(String[] args) {
		
		Employee emp = new Employee(); 
		emp.viewDetails();
		
		Employee emp1 = new Employee("Smith"); 
		emp1.viewDetails();
		
		Employee emp2 = new Employee("Admin", 400000); 
		emp2.viewDetails();
		
		Employee emp3 = new Employee(111,"Kim Smith", "Developer", 300000, 45, LocalDate.of(2025, 2, 13)); 
		emp3.viewDetails();
		
		Employee emp4 = new Employee("Jones", "Admin", 400000); 
		emp4.viewDetails();
	}
}
