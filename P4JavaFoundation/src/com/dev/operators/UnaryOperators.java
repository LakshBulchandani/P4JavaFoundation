package com.dev.operators;

public class UnaryOperators {

	public static void main(String[] args) {
		
		int a = 10;
		
		System.out.println(-a);
		a = a++;
		System.out.println(a);
		a = ++a;
		System.out.println(a);
		
		a = a--;
		System.out.println(a);
		a = --a;
		System.out.println(a);
		
		int x = 10;
		int res = --x+x---x+--x;
		System.out.println(x + " " + res);
		
		int res1 = x+++-x++-x--;
				 //7   -8  -9
		System.out.println(x + " " + res1);
	}
}
