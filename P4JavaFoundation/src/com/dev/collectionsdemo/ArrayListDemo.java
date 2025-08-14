package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	//ArrayList has Array data structure
	//Accessing the data is much faster
	//data aggregations or manipulation is slower compared to LinkedList
	
	//ArrayList : Resize-able
	//Insertion and removal at specific index positions
	//Order of Insertion is maintained
	//Allows Duplicates
	
	public static void main(String[] args) {
		
		//List<Integer> al = new ArrayList<>();
		//type safety
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(50);
		System.out.println(al.size());
		
		al.add(100);
		al.add(200);
		al.add(300);
		al.add(400);
		al.add(500);
		System.out.println(al.size());
		
		System.out.println(al.indexOf(100));
		System.out.println(al.isEmpty());
		
		ArrayList<Integer> al1 = new ArrayList<>();
		System.out.println(al1.isEmpty());
		
		al.add(3, 1000);
		System.out.println(al.size());
		System.out.println(al);
		al1.add(12);
		al1.add(122);
		al1.add(123);
		al1.add(124);
		al1.add(125);
		
		al1.add(12);
		al1.add(122);
		al1.add(123);
		al1.add(124);
		al1.add(125);
		
		al.addAll(al1);
		//al.addAll(2, al1);
		//al1.stream();
		System.out.println(al1);
		System.out.println(al.size());
		System.out.println(al);
		
		al.remove(3);
		System.out.println(al.size());
		System.out.println(al);
		
		System.out.println();
		
		for(int i = 0; i < al.size(); i++) {
			System.out.print(al.get(i) + " ");
		}
			
		System.out.println();
		
		int j = 0;
		while(j < al.size()) {
			System.out.print(al.get(j) + " ");
			j++;
		}
		System.out.println();
		
		for(int a:al) {
			System.out.print(a + " ");
		}
		
		System.out.println();
		
		//Using Iterator from Iterable Interface
		Iterator<Integer> iterator = al.iterator();
		while(iterator.hasNext()) {
			System.out.print(iterator.next() + " ");
		}
		
		System.out.println("\n");
		
		ArrayList<String> stringArr = new ArrayList<>();
		stringArr.add("Jame");
		stringArr.add("Kim");
		stringArr.add("Jim");
		stringArr.add("Smith");
		stringArr.add("Alfie");
		
		System.out.println(stringArr.size());
		System.out.println(stringArr);
		
		ArrayList<String> stringArr1 = new ArrayList<>();
		stringArr1.add("Jamie");
		stringArr1.add("Kimmy");
		stringArr1.add("Jimmy");
		stringArr1.add("Smithings");
		stringArr1.add("Alfier");
		
		stringArr.addAll(stringArr1);
		System.out.println(stringArr1);
		System.out.println(stringArr.size());
		System.out.println(stringArr);
		
		stringArr.remove(4);
		System.out.println(stringArr);
		
		System.out.println(stringArr.contains("Jamie"));
		System.out.println(stringArr.get(5));
		
		stringArr1.trimToSize();
		System.out.println(stringArr1);
		
	}

}
