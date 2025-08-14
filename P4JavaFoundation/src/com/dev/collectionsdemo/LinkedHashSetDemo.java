package com.dev.collectionsdemo;

import java.util.LinkedHashSet;
import java.util.Iterator;

public class LinkedHashSetDemo {
	
	//contains only unique values
	//order maintained

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashSet<Integer> lhsInt = new LinkedHashSet<>();
		lhsInt.add(100);
		lhsInt.add(200);
		lhsInt.add(300);
		lhsInt.add(100);
		
		System.out.println(lhsInt);
		
		lhsInt.add(1030);
		lhsInt.add(2010);
		lhsInt.add(12300);
		lhsInt.add(30067);
		
		System.out.println(lhsInt);
		
		Iterator<Integer> iterator = lhsInt.iterator();
		while(iterator.hasNext()) {
			int next = iterator.next();
			System.out.println(next);
		}
		
		LinkedHashSet<Employee> lhsEmp = new LinkedHashSet<>();
		
		Employee emp1 = new Employee(111, "Kim Smith", 45, 4500000.0);
		Employee emp2 = new Employee(222, "Stancy", 24, 6500000.0);
		Employee emp3 = new Employee(333, "Jones", 48, 4200000.0);
		
		lhsEmp.add(emp3);
		lhsEmp.add(emp2);
		lhsEmp.add(emp1);
		lhsEmp.add(emp2);
		
		System.out.println();
		
		Iterator<Employee> iterator1 = lhsEmp.iterator();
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
