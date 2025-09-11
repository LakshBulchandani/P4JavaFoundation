package com.dev.collectionsdemo;

import java.util.TreeSet;
import java.util.Iterator;

public class TreeSetDemo {
	
	
	public static void main(String[] args) {
		TreeSet<Integer> tsInt = new TreeSet<>();
		System.out.println(tsInt.add(100));
		tsInt.add(200);
		tsInt.add(300);
		tsInt.add(100);
		
		System.out.println(tsInt);
		
		tsInt.add(1030);
		tsInt.add(2010);
		tsInt.add(12300);
		tsInt.add(30067);
		
		System.out.println(tsInt);
		
		Iterator<Integer> iterator = tsInt.iterator();
		while(iterator.hasNext()) {
			int next = iterator.next();
			System.out.println(next);
		}
		
		/*TreeSet<Employee> tsEmp = new TreeSet<>();
		
		Employee emp1 = new Employee(111, "Kim Smith", 45, 4500000.0);
		Employee emp2 = new Employee(222, "Stancy", 24, 6500000.0);
		Employee emp3 = new Employee(333, "Jones", 48, 4200000.0);
		
		tsEmp.add(emp3);
		tsEmp.add(emp2);
		tsEmp.add(emp1);
		tsEmp.add(emp2);
		
		System.out.println();
		
		Iterator<Employee> iterator1 = tsEmp.iterator();
		while(iterator1.hasNext()) {
			Employee next = iterator1.next();
			System.out.println(next.getEmpName());
			System.out.println(next.getEmpId());
			System.out.println(next.getAge());
			System.out.println(next.getSalary());
			System.out.println();
		}*/
	}
}
