package com.dev.exceptiondemo;

import java.util.ArrayList;
import java.util.List;

public class ForEachDemo {

	public static void main(String[] args) {
		
		List<String> l = new ArrayList<>();
		l.add("java");
		l.add("python");
		l.add("android");
		l.add("react");
		l.forEach((n) -> System.out.println(n));
		
	}

}
