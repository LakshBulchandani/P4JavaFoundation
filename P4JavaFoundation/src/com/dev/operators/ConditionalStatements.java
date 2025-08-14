package com.dev.operators;

public class ConditionalStatements {

	public static void main(String[] args) {
		
		int a = 100;
		int b = 200;
		int c = 30;
		
		if(a==b) {
			System.out.println("a is equal to b");
		}
		
		if(a==b) {
			System.out.println("a is equal to b");
		}
		else {
			System.out.println("a is not equal to b");
		}
		
		if(a==b) {
			System.out.println("a is equal to b");
		}
		else {
			if(a > b) {
				System.out.println("a is greater than b");
			}
			else {
				System.out.println("a is less than b");
			}
		}
		
		String res = a>=100 ? "Pass" : "Fail";
		System.out.println(res);
		
		int result = (a>b) ? (a>c ? a : c) : (b > c ? b : c) ;
		System.out.println(result);
		
		String results = (a>b) ? (a>c ? "a is largest" : "c is largest") : (b>c) ? "b is largest" : "c is largest";
		System.out.println(results);
	}

}
