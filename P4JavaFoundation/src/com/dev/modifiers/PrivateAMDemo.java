package com.dev.modifiers;

public class PrivateAMDemo {
	
	private int var;
	
	private PrivateAMDemo() {
		
	}
	
	private void method1() {
		System.out.println("Private Method");
	}
	
	public static void main(String[] args) {
		PrivateAMDemo privateObj = new PrivateAMDemo();
		privateObj.var = 10;
		privateObj.method1();
	}
}
