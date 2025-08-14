package com.dev.modifiers;

public class TestAMDemo {

	public static void main(String[] args) {
		
		Demo demoObj = new Demo();
		demoObj.var = 10;
		demoObj.method1();
		Demo.method2();
		Demo.var1 = 15;
		
		//PrivateAMDemo privateObj = new PrivateAMDemo();
		//privateObj.var = 20;
		
		ProtectedAMDemo protectedObj = new ProtectedAMDemo();
		protectedObj.var = 200;
		protectedObj.method1();
	}

}
