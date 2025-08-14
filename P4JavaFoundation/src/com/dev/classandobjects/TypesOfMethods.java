package com.dev.classandobjects;

public class TypesOfMethods {

	//Static Methods
	
	public static int method1(int x, int y) {
		return x+y;
	}
	
	public static void method2() {
		int x = 10;
		int y = 20;
		System.out.println("The output of method 2 is "+(x+y));
	}
	
	public static void method3(int x, int y) {
		System.out.println("The output of method 3 is " + (x+y));
	}
	
	public static int method4() {
		int x = 10;
		int y = 20;
		return x+y;
	}
	
	//Non static Methods
	
	public int method5(int x, int y) {
		return x+y;
	}
	
	public void method6() {
		int x = 30;
		int y = 40;
		System.out.println("The output of method 6 is "+(x+y));
	}
	
	public void method7(int x, int y) {
		System.out.println("The output of method 7 is " + (x+y));
	}
	
	public int method8() {
		int x = 30;
		int y = 40;
		return x+y;
	}
	
	
	
	public static void main(String[] args) {
		
		System.out.println("The output of method1 is "+method1(10,20));
			
		method2();
			
		method3(10,20);
			
		int z = method4();
		System.out.println("The output of method4 is "+z);
			
		System.out.println();
			
		TypesOfMethods tom = new TypesOfMethods();
			
		int a = tom.method5(30, 40);
		System.out.println("The output of method5 is "+a);
			
		tom.method6();
			
		tom.method7(30, 40);
			
		int b = tom.method8();
		System.out.println("The output of method8 is "+b);
			
	}
	
}
