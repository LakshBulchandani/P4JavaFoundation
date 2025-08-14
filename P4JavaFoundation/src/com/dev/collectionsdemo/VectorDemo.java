package com.dev.collectionsdemo;

import java.util.Vector;

public class VectorDemo {
	
	//thread-safe environment - low performance

	public static void main(String[] args) {

		Vector<String> vector = new Vector<>();
		vector.add("Jame");
		vector.add("Jamie");
		vector.add("Smith");
		vector.add("Kim");
		vector.add("Jim");
		
		System.out.println(vector.size());
		System.out.println(vector);
		
		for(String v:vector) {
			System.out.print(v + " ");
		}
		System.out.println();
		
		vector.remove(2);
		System.out.println(vector);
		
		System.out.println(vector.indexOf("Kim"));
		
		Vector<String> vector1 = new Vector<>();
		vector1.add("Jame J");
		vector1.add("Jamie K");
		vector1.add("Smith");
		vector1.add("Kim B");
		vector1.add("Jim L");
		
		vector.addAll(vector1);
		System.out.println(vector.size());
		System.out.println(vector);
		System.out.println(vector.get(4));
		System.out.println(vector.size());
		vector.trimToSize();
		System.out.println(vector.size());
		
	}

}
