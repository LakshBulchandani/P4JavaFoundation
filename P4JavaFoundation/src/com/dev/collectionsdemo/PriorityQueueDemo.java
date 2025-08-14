package com.dev.collectionsdemo;

import java.util.Iterator;
import java.util.PriorityQueue;

public class PriorityQueueDemo {

	public static void main(String[] args) {

		PriorityQueue<Integer> pq = new PriorityQueue<>();
		pq.add(200);
		pq.add(100);
		pq.add(300);
		System.out.println(pq.size());
		System.out.println(pq);
		
		System.out.println(pq.contains(100));
		
		pq.offer(400);
		System.out.println(pq);
		pq.remove();
		System.out.println(pq);
		System.out.println(pq.isEmpty());
		System.out.println(pq.peek());
		
		PriorityQueue<Integer> pq1 = new PriorityQueue<>();
		pq1.offer(200);
		pq1.offer(100);
		pq1.offer(300);
		
		pq.addAll(pq1);
		
		Iterator<Integer> iterator = pq.iterator();
		while(iterator.hasNext()) {
			int next = iterator.next();
			System.out.println(next);
		}
		
		System.out.println(pq.equals(pq1));
		System.out.println(pq.containsAll(pq1));
		pq.remove(2);
		System.out.println(pq);
		pq.removeAll(pq1);
		System.out.println(pq);
		
	}

}
