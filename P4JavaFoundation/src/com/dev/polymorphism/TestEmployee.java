package com.dev.polymorphism;

import java.time.LocalDate;

//import com.dev.encapsulation.Employee1;

public class TestEmployee {

	public static void main(String[] args) {
		
		Employee emp11 = null;
		
		Employee emp3 = new Employee();
		
		Employee emp = new Employee(111, "Jamie", "Manager", 40000, 23, LocalDate.of(2025, 1, 13));
		emp.viewDetails(); //user-defined non-static method
		
		Employee emp1 = new Employee(222, "Jamie", "Manager", 40000, 23, LocalDate.of(2025, 1, 13));
		Employee emp2 = new Employee(222, "Jamie", "Manager", 40000, 23, LocalDate.of(2025, 1, 13));
		
		System.out.println(emp.equals(emp1));
		System.out.println(emp1.equals(emp2));
		//System.out.println(emp3.equals(emp11));
		
		System.out.println(emp.getClass());
		System.out.println(emp1.toString());
		System.out.println(emp3.toString());
		
		System.out.println(emp1.hashCode()); //returns numerical representation of object in integer format
	}
	
}
