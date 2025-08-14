package com.dev.operators;

public class BitwiseOperators {

	public static void main(String[] args) {
		
		int a = 10; //1010
		int b = 15;	//1111
		
		System.out.println(a&b);
		System.out.println(a|b);
		System.out.println(a^b);
		System.out.println(~a);
		System.out.println(a << 2);
		System.out.println(a >> 2);
		System.out.println(a >> 1);
		
		int z = 10;
		System.out.println(z >>> 1);
	}

}
