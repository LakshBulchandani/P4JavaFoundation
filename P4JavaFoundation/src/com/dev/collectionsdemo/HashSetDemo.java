package com.dev.collectionsdemo;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	//contains only unique values
	//order may or may not be maintained
	
	public static void main(String[] args) {

		HashSet<Integer> hsInt = new HashSet<>();
		hsInt.add(100);
		hsInt.add(200);
		hsInt.add(300);
		hsInt.add(100);
		
		System.out.println(hsInt);
		
		hsInt.add(1030);
		hsInt.add(2010);
		hsInt.add(12300);
		hsInt.add(30067);
		
		System.out.println(hsInt);
		
		Iterator<Integer> iterator = hsInt.iterator();
		while(iterator.hasNext()) {
			int next = iterator.next();
			System.out.println(next);
		}
		
		HashSet<Employee> hsEmp = new HashSet<>();
		
		Employee emp1 = new Employee(111, "Kim Smith", 45, 4500000.0);
		Employee emp2 = new Employee(222, "Stancy", 24, 6500000.0);
		Employee emp3 = new Employee(333, "Jones", 48, 4200000.0);
		
		hsEmp.add(emp3);
		hsEmp.add(emp2);
		hsEmp.add(emp1);
		hsEmp.add(emp2);
		
		System.out.println();
		
		Iterator<Employee> iterator1 = hsEmp.iterator();
		while(iterator1.hasNext()) {
			Employee next = iterator1.next();
			System.out.println(next.getEmpName());
			System.out.println(next.getEmpId());
			System.out.println(next.getAge());
			System.out.println(next.getSalary());
			System.out.println();
		}
		
	}

}
