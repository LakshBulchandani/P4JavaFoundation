package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class ArrayListEmp {

	public static void main(String[] args) {

		/*ArrayList arrList = new ArrayList();
		arrList.add(10);
		arrList.add("Smith");
		arrList.add(true);
		arrList.add(23.45);
		arrList.add('L');
		
		System.out.println(arrList);*/
		
		ArrayList<Employee> arrEmp = new ArrayList<>();
		
		Employee emp1 = new Employee(111, "Kim Smith", 45, 4500000.0);
		Employee emp2 = new Employee(222, "Stancy", 24, 6500000.0);
		Employee emp3 = new Employee(333, "Jones", 48, 4200000.0);
		Employee emp4 = new Employee(123, "James", 48, 4200000.0);
		Employee emp5 = new Employee(213, "Jim", 48, 4200000.0);
		Employee emp6 = new Employee(312, "Stacy", 48, 4200000.0);
		
		arrEmp.add(emp1);
		arrEmp.add(emp2);
		arrEmp.add(emp3);
		arrEmp.add(emp4);
		arrEmp.add(emp5);
		arrEmp.add(emp6);
		
		System.out.println(arrEmp);
		
		Iterator<Employee> iterator = arrEmp.iterator();
		while(iterator.hasNext()) {
			Employee next = iterator.next();
			System.out.println(next.getEmpName());
			System.out.println(next.getEmpId());
			System.out.println(next.getAge());
			System.out.println(next.getSalary());
			System.out.println();
		}
		
		Comparator<Employee> comp = new Comparator<Employee>() {

			@Override
			public int compare(Employee o1, Employee o2) {
				return o1.getEmpName().compareTo(o2.getEmpName());
				
			}
		};
		
		Collections.sort(arrEmp, comp);
		for(Employee emp: arrEmp) {
			System.out.print(emp.getEmpId()+ " ");
			System.out.print(emp.getEmpName()+ " ");
			System.out.print(emp.getAge()+ " ");
			System.out.print(emp.getSalary());
			System.out.println();
		}
		
		System.out.println();
		
		arrEmp.sort(new SortByEmpID());
		for(Employee emp: arrEmp) {
			System.out.print(emp.getEmpId()+ " ");
			System.out.print(emp.getEmpName()+ " ");
			System.out.print(emp.getAge()+ " ");
			System.out.print(emp.getSalary());
			System.out.println();
		}
	}
}
