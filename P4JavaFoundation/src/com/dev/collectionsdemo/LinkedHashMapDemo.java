package com.dev.collectionsdemo;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class LinkedHashMapDemo {
	
	//Order of key insertion maintained
	//insertion and deletion is slow
	//extraction is faster
	
	public static void main(String[] args) {
		
		LinkedHashMap<String, Integer> marks = new LinkedHashMap<>();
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
