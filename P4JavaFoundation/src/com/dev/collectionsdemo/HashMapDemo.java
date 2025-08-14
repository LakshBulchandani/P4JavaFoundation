package com.dev.collectionsdemo;

import java.util.HashMap;
import java.util.Map.Entry;

public class HashMapDemo {
	
	//Unordered and unsorted

	public static void main(String[] args) {
		
		HashMap<String, Integer> marks = new HashMap<>();
		marks.put("Maths", 78);
		marks.put("Computer", 98);
		marks.put("English", 98);
		marks.put("Science", 58);
		marks.put("Social", 68);
		System.out.println(marks); 
		System.out.println(marks.get("Social"));
		
		for(Entry<String, Integer> m: marks.entrySet()) {
			System.out.println(m.getKey() + " " + m.getValue());
		}
	}

}
