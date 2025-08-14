package com.dev.stringreferencedatatype;

public class WrapperClassDemo {

	//primitive data types: byte, char, short, int, long, float, double, boolean
	//wrapper classes: Byte, Character, Short, Integer, Long, Float, Double, Boolean
	
	//boxing: convert primitive to wrapper
	//unboxing: convert object reference to primitive
	
	public static void main(String[] args) {

		int i = 10;
		Integer i2 = new Integer(i); //i1 is an object - Auto boxing
		System.out.println(i2);
		
		String string = i2.toString(); //convert an integer to string
		System.out.println(i2);
		
		int intValue = i2.intValue(); //unboxing
		System.out.println(intValue);
		
		int i3 = i2; //unboxing
		System.out.println(i3);
		
		int int1 = Integer.parseInt("1235");
		System.out.println(int1);
		
		int int2 = Integer.parseInt("a235"); //NumberFormatException
		System.out.println(int2);
		
	}

}
