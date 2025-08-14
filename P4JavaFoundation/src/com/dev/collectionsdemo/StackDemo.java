package com.dev.collectionsdemo;

import java.util.Iterator;
import java.util.Stack;

public class StackDemo {

	//Extends the Vector class
	//Synchronized approach - thread-safe, poor in performance
	//Linear data structure LIFO
	
	
	public static void main(String[] args) {

		Stack<Integer> sInt = new Stack<>();
		sInt.add(10);
		sInt.add(20);
		sInt.add(30);
		
		System.out.println(sInt);
		sInt.push(100);
		System.out.println(sInt);
		
		sInt.pop();
		System.out.println(sInt);
		
		System.out.println(sInt.peek());
		System.out.println(sInt.empty());
		
		int search = sInt.search(20);
		System.out.println(search);
		sInt.clear();
		System.out.println(sInt);
		System.out.println();
		
		Stack<Employee> empStack = new Stack<>();
		Employee emp1 = new Employee(111, "Kim Smith", 45, 4500000.0);
		Employee emp2 = new Employee(222, "Stancy", 24, 6500000.0);
		Employee emp3 = new Employee(333, "Jones", 48, 4200000.0);
		
		empStack.push(emp3);
		empStack.push(emp2);
		empStack.push(emp1);
		
		Iterator<Employee> iterator = empStack.iterator();
		while(iterator.hasNext()) {
			Employee next = iterator.next();
			System.out.println(next.getEmpName());
			System.out.println(next.getEmpId());
			System.out.println(next.getAge());
			System.out.println(next.getSalary());
			System.out.println();
		}
	}

}
