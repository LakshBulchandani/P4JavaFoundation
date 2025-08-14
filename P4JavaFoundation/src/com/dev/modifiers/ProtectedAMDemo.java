package com.dev.modifiers;

public class ProtectedAMDemo {
	
	protected int var;
	
	protected ProtectedAMDemo() {
		
	}
	
	protected void method1() {
		System.out.println("Protected Method");
	}
	
	public static void main(String[] args) {
		
		ProtectedAMDemo protectedObj = new ProtectedAMDemo();
		protectedObj.var = 200;
		protectedObj.method1();
		
	}
}
