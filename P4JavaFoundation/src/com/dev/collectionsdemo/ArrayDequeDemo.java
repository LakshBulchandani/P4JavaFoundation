package com.dev.collectionsdemo;

import java.util.ArrayDeque;
import java.util.Iterator;

public class ArrayDequeDemo {

	//Implementation of Deque: Double Ended Queue
	//Queue follows FIFO
	//Deque extends Queue interface
	//Faster compared to Stack, LinkedList
	//Not thread-safe
	
	public static void main(String[] args) {

		ArrayDeque<Integer> arrDeque = new ArrayDeque<>();
		arrDeque.add(100);
		arrDeque.add(200);
		arrDeque.add(300);
		
		System.out.println(arrDeque);
		
		arrDeque.remove();
		System.out.println(arrDeque);
		
		arrDeque.addFirst(1000);
		arrDeque.addLast(2000);
		System.out.println(arrDeque);
		System.out.println(arrDeque.size());
		
		System.out.println(arrDeque.getFirst());
		System.out.println(arrDeque.getLast());
		System.out.println();
		
		Iterator<Integer> iterator = arrDeque.iterator();
		while(iterator.hasNext()) {
			int next = iterator.next();
			System.out.println(next);
		}
		
		System.out.println(arrDeque.contains(500));
		
		ArrayDeque<Integer> arrDeque1 = new ArrayDeque<>();
		arrDeque1.add(400);
		arrDeque1.add(500);
		arrDeque1.add(600);
		
		arrDeque.addAll(arrDeque1);
		System.out.println(arrDeque);
		System.out.println(arrDeque.containsAll(arrDeque1));
		System.out.println(arrDeque.contains(500));
		System.out.println(arrDeque.equals(arrDeque1));
		
	}

}
