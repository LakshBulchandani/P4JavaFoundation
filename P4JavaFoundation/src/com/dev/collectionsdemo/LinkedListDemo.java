package com.dev.collectionsdemo;

import java.util.Iterator;
import java.util.LinkedList;

public class LinkedListDemo {

	//Dynamic Array, stores the collection of data
	//Accessing the data is slow but manipulation is faster
	//Doubly linked data structure
	//Insertion and removal can be done before and after
	//Insertion and removal at specific index positions
	//Order of Insertion is maintained
	//Allows Duplicates
	
	public static void main(String[] args) {

		LinkedList<Integer> lInt = new LinkedList<>();
		lInt.add(12);
		lInt.add(22);
		lInt.add(19);
		lInt.add(10);
		lInt.add(23);
		System.out.println(lInt);
		System.out.println(lInt.size());
		
		lInt.add(3, 100);
		System.out.println(lInt);
		System.out.println(lInt.size());
		
		lInt.addFirst(100);
		lInt.addLast(1000);
		System.out.println(lInt);
		System.out.println(lInt.size());
		
		lInt.removeFirst();
		lInt.removeLast();
		System.out.println(lInt);
		System.out.println(lInt.size());
		
		Iterator<Integer> iterator = lInt.iterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
		
		System.out.println();
		System.out.println(lInt.getFirst());
		System.out.println(lInt.getLast());
		
		System.out.println(lInt.contains(100));
		
		LinkedList<Employee> empList = new LinkedList<>();
		
		Employee emp1 = new Employee(111, "Jim Smith", 45, 450000.0);
		Employee emp2 = new Employee(222, "Stacy", 24, 650000.0);
		Employee emp3 = new Employee(333, "Jim Jones", 48, 420000.0);
		
		empList.add(emp1);
		empList.add(emp2);
		empList.add(emp3);
		
		System.out.println(empList);
		
		Iterator<Employee> iterator1 = empList.iterator();
		while(iterator1.hasNext()) {
			Employee next = iterator1.next();
			System.out.println(next.getEmpName());
			System.out.println(next.getEmpId());
			System.out.println(next.getAge());
			System.out.println(next.getSalary());
			System.out.println();
		}
		
		Employee emp4 = new Employee(444, "Jason", 38, 520000.0);
		empList.addFirst(emp4);
		
		System.out.println(empList.getFirst().getEmpName());
		
	}

}
