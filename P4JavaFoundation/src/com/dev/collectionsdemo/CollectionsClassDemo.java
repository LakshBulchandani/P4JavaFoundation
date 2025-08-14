package com.dev.collectionsdemo;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionsClassDemo {

	public static void main(String[] args) {

		ArrayList<Integer> al = new ArrayList<>();
		al.add(12);
		al.add(122);
		al.add(123);
		al.add(124);
		al.add(125);
		al.add(112);
		al.add(1232);
		al.add(1273);
		al.add(1224);
		al.add(1295);
		
		System.out.println(al);
		Collections.sort(al);
		
		Collections.reverse(al);
		System.out.println(al);
		
		Collections.shuffle(al);
		System.out.println(al);
		
		System.out.println(Collections.max(al));
		System.out.println(Collections.min(al));
		
		Collections.fill(al,1000);
		System.out.println(al);
		
		
	}

}
